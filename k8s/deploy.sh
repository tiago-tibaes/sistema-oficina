#!/bin/bash
set -e

NAMESPACE="sistema-oficina"
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

echo "============================================"
echo "  Sistema Oficina - Kubernetes Deploy"
echo "============================================"
echo ""

# 1. Create namespace
echo "[1/7] Creating namespace..."
kubectl apply -f "$SCRIPT_DIR/namespace.yaml"
echo ""

# 2. Deploy PostgreSQL
echo "[2/7] Deploying PostgreSQL..."
kubectl apply -f "$SCRIPT_DIR/postgres/secret.yaml"
kubectl apply -f "$SCRIPT_DIR/postgres/configmap.yaml"
kubectl apply -f "$SCRIPT_DIR/postgres/deployment.yaml"
kubectl apply -f "$SCRIPT_DIR/postgres/service.yaml"
echo ""

# 3. Wait for PostgreSQL to be ready
echo "[3/7] Waiting for PostgreSQL to be ready (timeout 120s)..."
kubectl wait --for=condition=ready pod -l app=postgres -n "$NAMESPACE" --timeout=120s
echo "PostgreSQL is ready."
echo ""

# 4. Deploy Keycloak
echo "[4/7] Deploying Keycloak..."
kubectl apply -f "$SCRIPT_DIR/keycloak/secret.yaml"
kubectl apply -f "$SCRIPT_DIR/keycloak/configmap.yaml"
kubectl apply -f "$SCRIPT_DIR/keycloak/deployment.yaml"
kubectl apply -f "$SCRIPT_DIR/keycloak/service.yaml"
echo ""

# 5. Wait for Keycloak to be ready
echo "[5/7] Waiting for Keycloak to be ready (timeout 600s)..."
kubectl wait --for=condition=ready pod -l app=keycloak -n "$NAMESPACE" --timeout=600s
echo "Keycloak is ready."
echo ""

# 6. Deploy Application
echo "[6/7] Deploying Application..."
kubectl apply -f "$SCRIPT_DIR/app/configmap.yaml"
kubectl apply -f "$SCRIPT_DIR/app/secret.yaml"
kubectl apply -f "$SCRIPT_DIR/app/deployment.yaml"
kubectl apply -f "$SCRIPT_DIR/app/service.yaml"
kubectl apply -f "$SCRIPT_DIR/app/hpa.yaml"
echo ""

# 7. Wait for Application to be ready
echo "[7/7] Waiting for Application to be ready (timeout 300s)..."
kubectl wait --for=condition=ready pod -l app=sistema-oficina-app -n "$NAMESPACE" --timeout=300s
echo "Application is ready."
echo ""

# Print status
echo "============================================"
echo "  Deploy completed successfully!"
echo "============================================"
echo ""
echo "--- Pods ---"
kubectl get pods -n "$NAMESPACE"
echo ""
echo "--- Services ---"
kubectl get svc -n "$NAMESPACE"
echo ""
echo "--- HPA ---"
kubectl get hpa -n "$NAMESPACE"
echo ""
echo "============================================"
echo "  Access URLs (minikube):"
echo "  App:      http://$(minikube ip 2>/dev/null || echo '<MINIKUBE_IP>'):30080"
echo "  Keycloak: http://$(minikube ip 2>/dev/null || echo '<MINIKUBE_IP>'):30180"
echo "  Swagger:  http://$(minikube ip 2>/dev/null || echo '<MINIKUBE_IP>'):30080/swagger-ui.html"
echo "============================================"
