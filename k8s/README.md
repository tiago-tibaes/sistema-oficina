# Manifestos Kubernetes

Manifestos YAML para deploy manual da aplicacao em um cluster Kubernetes existente.

## Estrutura

```
k8s/
├── namespace.yaml
├── deploy.sh
├── postgres/
│   ├── secret.yaml
│   ├── configmap.yaml
│   ├── deployment.yaml
│   └── service.yaml
├── keycloak/
│   ├── secret.yaml
│   ├── configmap.yaml
│   ├── deployment.yaml
│   └── service.yaml
└── app/
    ├── secret.yaml
    ├── configmap.yaml
    ├── deployment.yaml
    ├── service.yaml
    └── hpa.yaml
```

## Pre-requisitos

- Cluster Kubernetes em execucao (Minikube, kind, etc.)
- `kubectl` configurado e apontando para o cluster
- Imagem `sistema-oficina:latest` disponivel no registry do cluster

## Deploy automatizado

```bash
chmod +x deploy.sh
./deploy.sh
```

O script aplica os manifests na ordem correta e aguarda cada componente ficar pronto antes de seguir.

## Deploy manual

Se preferir aplicar passo a passo:

```bash
# 1. Namespace
kubectl apply -f namespace.yaml

# 2. PostgreSQL
kubectl apply -f postgres/

# 3. Aguardar PostgreSQL ficar pronto
kubectl wait --for=condition=ready pod -l app=postgres -n sistema-oficina --timeout=120s

# 4. Keycloak
kubectl apply -f keycloak/

# 5. Aguardar Keycloak ficar pronto
kubectl wait --for=condition=ready pod -l app=keycloak -n sistema-oficina --timeout=300s

# 6. Aplicacao
kubectl apply -f app/
```

## Acessando os servicos

```bash
# URL da aplicacao (NodePort 30080)
minikube service sistema-oficina-app -n sistema-oficina --url

# URL do Keycloak (NodePort 30180)
minikube service keycloak -n sistema-oficina --url
```

## Comandos uteis

```bash
# Status de todos os recursos
kubectl get all -n sistema-oficina

# Logs da aplicacao
kubectl logs -f -l app=sistema-oficina-app -n sistema-oficina

# Reiniciar a aplicacao
kubectl rollout restart deployment sistema-oficina-app -n sistema-oficina

# Remover tudo
kubectl delete namespace sistema-oficina
```
