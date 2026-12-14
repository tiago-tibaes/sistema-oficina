output "cluster_name" {
  description = "Nome do cluster Minikube provisionado"
  value       = minikube_cluster.this.cluster_name
}

output "cluster_host" {
  description = "Endereco do API Server do Kubernetes"
  value       = minikube_cluster.this.host
}

output "namespace" {
  description = "Namespace utilizado no cluster"
  value       = kubernetes_namespace_v1.this.metadata[0].name
}

output "app_nodeport" {
  description = "NodePort de acesso a aplicacao"
  value       = var.app_nodeport
}

output "keycloak_nodeport" {
  description = "NodePort de acesso ao Keycloak"
  value       = var.keycloak_nodeport
}

output "acesso_app" {
  description = "Comando para obter a URL da aplicacao via Minikube"
  value       = "minikube service sistema-oficina-app -n sistema-oficina --url -p ${var.cluster_name}"
}

output "acesso_keycloak" {
  description = "Comando para obter a URL do Keycloak via Minikube"
  value       = "minikube service keycloak -n sistema-oficina --url -p ${var.cluster_name}"
}
