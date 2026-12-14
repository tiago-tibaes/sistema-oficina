resource "kubernetes_namespace_v1" "this" {
  metadata {
    name = var.namespace

    labels = {
      "app.kubernetes.io/part-of" = "sistema-oficina"
    }
  }

  depends_on = [minikube_cluster.this]
}
