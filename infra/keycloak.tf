# ============================================================
# Keycloak - Servidor de identidade e autenticacao OAuth2/OIDC
# Recursos: Deployment (com initContainer) e Service (NodePort)
# ============================================================

resource "kubernetes_deployment_v1" "keycloak" {
  metadata {
    name      = "keycloak"
    namespace = kubernetes_namespace_v1.this.metadata[0].name

    labels = {
      app = "keycloak"
    }
  }

  spec {
    replicas = 1

    selector {
      match_labels = {
        app = "keycloak"
      }
    }

    template {
      metadata {
        labels = {
          app = "keycloak"
        }
      }

      spec {
        init_container {
          name  = "wait-for-postgres"
          image = "postgres:16-alpine"

          env {
            name  = "PGPASSWORD"
            value = var.postgres_password
          }

          command = [
            "/bin/sh", "-c",
            <<-EOT
            echo "Aguardando PostgreSQL..."
            until pg_isready -h postgres -U postgres; do
              echo "PostgreSQL nao disponivel, tentando em 3s..."
              sleep 3
            done
            echo "PostgreSQL pronto."
            EOT
          ]
        }

        container {
          name  = "keycloak"
          image = "quay.io/keycloak/keycloak:26.0"
          args  = ["start-dev"]

          port {
            container_port = 8080
            name           = "http"
          }

          port {
            container_port = 9000
            name           = "management"
          }

          env {
            name  = "KC_DB"
            value = "postgres"
          }

          env {
            name  = "KC_DB_URL"
            value = "jdbc:postgresql://postgres:5432/keycloak"
          }

          env {
            name  = "KC_DB_USERNAME"
            value = var.postgres_user
          }

          env {
            name  = "KC_DB_PASSWORD"
            value = var.postgres_password
          }

          env {
            name  = "KEYCLOAK_ADMIN"
            value = var.keycloak_admin_user
          }

          env {
            name  = "KEYCLOAK_ADMIN_PASSWORD"
            value = var.keycloak_admin_password
          }

          env {
            name  = "KC_HEALTH_ENABLED"
            value = "true"
          }

          env {
            name  = "KC_HTTP_ENABLED"
            value = "true"
          }

          env {
            name  = "KC_HOSTNAME_STRICT"
            value = "false"
          }

          startup_probe {
            http_get {
              path = "/health/ready"
              port = 9000
            }
            initial_delay_seconds = 30
            period_seconds        = 10
            timeout_seconds       = 5
            failure_threshold     = 27
          }

          liveness_probe {
            http_get {
              path = "/health/live"
              port = 9000
            }
            initial_delay_seconds = 0
            period_seconds        = 15
            timeout_seconds       = 5
            failure_threshold     = 3
          }

          readiness_probe {
            http_get {
              path = "/health/ready"
              port = 9000
            }
            initial_delay_seconds = 0
            period_seconds        = 10
            timeout_seconds       = 5
            failure_threshold     = 3
          }

          resources {
            requests = {
              cpu    = "500m"
              memory = "512Mi"
            }
            limits = {
              cpu    = "1000m"
              memory = "1Gi"
            }
          }
        }
      }
    }
  }

  depends_on = [
    kubernetes_deployment_v1.postgres,
    kubernetes_service_v1.postgres,
  ]
}

resource "kubernetes_service_v1" "keycloak" {
  metadata {
    name      = "keycloak"
    namespace = kubernetes_namespace_v1.this.metadata[0].name

    labels = {
      app = "keycloak"
    }
  }

  spec {
    type = "NodePort"

    selector = {
      app = "keycloak"
    }

    port {
      name        = "http"
      port        = 8080
      target_port = 8080
      node_port   = var.keycloak_nodeport
      protocol    = "TCP"
    }

    port {
      name        = "management"
      port        = 9000
      target_port = 9000
      protocol    = "TCP"
    }
  }
}
