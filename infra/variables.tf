variable "cluster_name" {
  description = "Nome do cluster Minikube"
  type        = string
  default     = "sistema-oficina"
}

variable "kubernetes_version" {
  description = "Versao do Kubernetes a ser provisionada"
  type        = string
  default     = "v1.30.0"
}

variable "cluster_cpus" {
  description = "Numero de CPUs alocadas ao cluster"
  type        = number
  default     = 4
}

variable "cluster_memory" {
  description = "Memoria alocada ao cluster (ex: 8192mb)"
  type        = string
  default     = "8192mb"
}

variable "driver" {
  description = "Driver do Minikube (docker, hyperkit, virtualbox)"
  type        = string
  default     = "docker"
}

variable "namespace" {
  description = "Namespace Kubernetes para os recursos da aplicacao"
  type        = string
  default     = "sistema-oficina"
}

variable "postgres_user" {
  description = "Usuario do PostgreSQL"
  type        = string
  default     = "postgres"
}

variable "postgres_password" {
  description = "Senha do PostgreSQL"
  type        = string
  default     = "postgres"
  sensitive   = true
}

variable "postgres_db" {
  description = "Nome do banco de dados principal"
  type        = string
  default     = "sistemaoficina"
}

variable "keycloak_admin_user" {
  description = "Usuario administrador do Keycloak"
  type        = string
  default     = "admin"
}

variable "keycloak_admin_password" {
  description = "Senha do administrador do Keycloak"
  type        = string
  default     = "admin"
  sensitive   = true
}

variable "keycloak_client_secret" {
  description = "Secret do client OAuth2 no Keycloak"
  type        = string
  default     = "oprFBoSgvgfcz4DzvfLkrATwXxh8DeWU"
  sensitive   = true
}

variable "app_image" {
  description = "Imagem Docker da aplicacao"
  type        = string
  default     = "sistema-oficina:latest"
}

variable "app_replicas" {
  description = "Numero inicial de replicas da aplicacao"
  type        = number
  default     = 2
}

variable "app_nodeport" {
  description = "NodePort para acesso externo a aplicacao"
  type        = number
  default     = 30080
}

variable "keycloak_nodeport" {
  description = "NodePort para acesso externo ao Keycloak"
  type        = number
  default     = 30180
}
