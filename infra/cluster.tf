resource "minikube_cluster" "this" {
  cluster_name       = var.cluster_name
  driver             = var.driver
  cpus               = var.cluster_cpus
  memory             = var.cluster_memory
  kubernetes_version = var.kubernetes_version

  addons = [
    "default-storageclass",
    "storage-provisioner",
    "metrics-server",
  ]
}
