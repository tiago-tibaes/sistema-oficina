# Infraestrutura com Terraform

Provisionamento automatizado do cluster Kubernetes (Minikube) e de todos os recursos da aplicacao via Terraform.

## Recursos provisionados

- Cluster Minikube com metrics-server (necessario para HPA)
- Namespace `sistema-oficina`
- PostgreSQL 16 (Deployment, Service, Secret, ConfigMap com init script)
- Keycloak 26.0 (Deployment, Service)
- Aplicacao Spring Boot (Deployment, Service, ConfigMap, Secret, HPA)

## Pre-requisitos

- [Docker](https://docs.docker.com/get-docker/)
- [Minikube](https://minikube.sigs.k8s.io/docs/start/)
- [Terraform](https://developer.hashicorp.com/terraform/downloads) >= 1.5

## Como executar

```bash
# 1. Inicializar o Terraform (baixa os providers)
terraform init

# 2. Criar o cluster Minikube
terraform apply -target=minikube_cluster.this

# 3. Apontar o Docker para o daemon do Minikube e buildar a imagem
eval $(minikube docker-env -p sistema-oficina)
docker build -t sistema-oficina:latest ..

# 4. Provisionar todos os recursos (namespace, banco, keycloak, app, HPA)
terraform apply
```

## Acessando os servicos

```bash
# URL da aplicacao
minikube service sistema-oficina-app -n sistema-oficina --url -p sistema-oficina

# URL do Keycloak
minikube service keycloak -n sistema-oficina --url -p sistema-oficina
```

> No macOS com driver Docker, o terminal precisa ficar aberto para manter o tunel ativo.

## Comandos uteis

```bash
# Ver todos os recursos no namespace
kubectl get all -n sistema-oficina

# Logs da aplicacao em tempo real
kubectl logs -f -l app=sistema-oficina-app -n sistema-oficina

# Reiniciar pods da aplicacao (ex: apos mudanca de config)
kubectl rollout restart deployment sistema-oficina-app -n sistema-oficina

# Ver status do HPA
kubectl get hpa -n sistema-oficina
```

## Destruir a infraestrutura

```bash
terraform destroy
```

Remove o cluster e todos os recursos. Nada permanece em execucao apos esse comando.

## Variaveis configuraveis

As variaveis estao definidas em `variables.tf` com valores padrao para ambiente local. Para sobrescrever, edite `terraform.tfvars` ou passe via linha de comando:

```bash
terraform apply -var="cluster_cpus=2" -var="cluster_memory=4096mb"
```
