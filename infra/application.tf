# ============================================================
# Aplicacao Spring Boot - Sistema Oficina
# Recursos: ConfigMap, Secret, Deployment (com initContainer),
#            Service (NodePort) e HPA
# ============================================================

resource "kubernetes_config_map_v1" "app" {
  metadata {
    name      = "app-config"
    namespace = kubernetes_namespace_v1.this.metadata[0].name

    labels = {
      app = "sistema-oficina-app"
    }
  }

  data = {
    SPRING_PROFILES_ACTIVE                                = "prod"
    SPRING_DATASOURCE_URL                                 = "jdbc:postgresql://postgres:5432/${var.postgres_db}"
    SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_ISSUER_URI  = "http://keycloak:8080/realms/sistema-oficina"
    SPRING_SECURITY_OAUTH2_RESOURCESERVER_JWT_JWK_SET_URI = "http://keycloak:8080/realms/sistema-oficina/protocol/openid-connect/certs"
    KEYCLOAK_CLIENT_ID                                    = "sistema-oficina-api"
  }
}

resource "kubernetes_secret_v1" "app" {
  metadata {
    name      = "app-secret"
    namespace = kubernetes_namespace_v1.this.metadata[0].name

    labels = {
      app = "sistema-oficina-app"
    }
  }

  data = {
    SPRING_DATASOURCE_USERNAME = var.postgres_user
    SPRING_DATASOURCE_PASSWORD = var.postgres_password
    KEYCLOAK_CLIENT_SECRET     = var.keycloak_client_secret
  }

  type = "Opaque"
}

resource "kubernetes_deployment_v1" "app" {
  metadata {
    name      = "sistema-oficina-app"
    namespace = kubernetes_namespace_v1.this.metadata[0].name

    labels = {
      app = "sistema-oficina-app"
    }
  }

  spec {
    replicas = var.app_replicas

    strategy {
      type = "RollingUpdate"
      rolling_update {
        max_surge       = "1"
        max_unavailable = "0"
      }
    }

    selector {
      match_labels = {
        app = "sistema-oficina-app"
      }
    }

    template {
      metadata {
        labels = {
          app = "sistema-oficina-app"
        }
      }

      spec {
        init_container {
          name  = "wait-for-keycloak"
          image = "curlimages/curl:8.5.0"

          command = [
            "/bin/sh", "-c",
            <<-EOT
            echo "Aguardando Keycloak ficar disponivel..."
            until curl -sf http://keycloak:9000/health/ready > /dev/null 2>&1; do
              echo "Keycloak nao disponivel, tentando em 5s..."
              sleep 5
            done
            echo "Keycloak pronto."
            EOT
          ]
        }

        container {
          name              = "sistema-oficina-app"
          image             = var.app_image
          image_pull_policy = "Never"

          port {
            container_port = 8080
          }

          env_from {
            config_map_ref {
              name = kubernetes_config_map_v1.app.metadata[0].name
            }
          }

          env_from {
            secret_ref {
              name = kubernetes_secret_v1.app.metadata[0].name
            }
          }

          startup_probe {
            http_get {
              path = "/actuator/health"
              port = 8080
            }
            initial_delay_seconds = 30
            period_seconds        = 10
            timeout_seconds       = 5
            failure_threshold     = 21
          }

          liveness_probe {
            http_get {
              path = "/actuator/health/liveness"
              port = 8080
            }
            initial_delay_seconds = 90
            period_seconds        = 15
            timeout_seconds       = 5
            failure_threshold     = 3
          }

          readiness_probe {
            http_get {
              path = "/actuator/health/readiness"
              port = 8080
            }
            initial_delay_seconds = 30
            period_seconds        = 10
            timeout_seconds       = 5
            failure_threshold     = 3
          }

          resources {
            requests = {
              cpu    = "250m"
              memory = "384Mi"
            }
            limits = {
              cpu    = "1000m"
              memory = "768Mi"
            }
          }
        }
      }
    }
  }

  depends_on = [
    kubernetes_deployment_v1.keycloak,
    kubernetes_service_v1.keycloak,
  ]
}

resource "kubernetes_service_v1" "app" {
  metadata {
    name      = "sistema-oficina-app"
    namespace = kubernetes_namespace_v1.this.metadata[0].name

    labels = {
      app = "sistema-oficina-app"
    }
  }

  spec {
    type = "NodePort"

    selector = {
      app = "sistema-oficina-app"
    }

    port {
      port        = 8080
      target_port = 8080
      node_port   = var.app_nodeport
      protocol    = "TCP"
    }
  }
}

resource "kubernetes_horizontal_pod_autoscaler_v2" "app" {
  metadata {
    name      = "sistema-oficina-app-hpa"
    namespace = kubernetes_namespace_v1.this.metadata[0].name

    labels = {
      app = "sistema-oficina-app"
    }
  }

  spec {
    scale_target_ref {
      api_version = "apps/v1"
      kind        = "Deployment"
      name        = kubernetes_deployment_v1.app.metadata[0].name
    }

    min_replicas = var.app_replicas
    max_replicas = 5

    metric {
      type = "Resource"
      resource {
        name = "cpu"
        target {
          type                = "Utilization"
          average_utilization = 70
        }
      }
    }

    metric {
      type = "Resource"
      resource {
        name = "memory"
        target {
          type                = "Utilization"
          average_utilization = 80
        }
      }
    }

    behavior {
      scale_up {
        stabilization_window_seconds = 60
        select_policy                = "Max"
        policy {
          type           = "Pods"
          value          = 1
          period_seconds = 60
        }
      }
      scale_down {
        stabilization_window_seconds = 300
        select_policy                = "Max"
        policy {
          type           = "Pods"
          value          = 1
          period_seconds = 120
        }
      }
    }
  }
}
