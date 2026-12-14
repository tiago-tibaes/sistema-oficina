cluster_name       = "sistema-oficina"
kubernetes_version = "v1.30.0"
cluster_cpus       = 4
cluster_memory     = "8192mb"
driver             = "docker"

namespace    = "sistema-oficina"
postgres_db  = "sistemaoficina"
app_image    = "sistema-oficina:latest"
app_replicas = 2

app_nodeport      = 30080
keycloak_nodeport = 30180
