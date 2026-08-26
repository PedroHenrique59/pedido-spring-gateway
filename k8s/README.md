# Kubernetes local

O Docker Compose é o primeiro ambiente recomendado. Depois use Docker Desktop Kubernetes ou Minikube.

## Construir imagens

Na raiz:

```bash
docker build -t auth-service:latest ./auth-service
docker build -t order-service:latest ./order-service
docker build -t payment-service:latest ./payment-service
docker build -t notification-service:latest ./notification-service
docker build -t api-gateway:latest ./api-gateway
docker build -t pedido-lab-frontend:latest ./frontend
```

Com Minikube:

```bash
minikube image load auth-service:latest
minikube image load order-service:latest
minikube image load payment-service:latest
minikube image load notification-service:latest
minikube image load api-gateway:latest
minikube image load pedido-lab-frontend:latest
```

Aplicar:

```bash
kubectl apply -f k8s/
```

Verificar:

```bash
kubectl get pods
kubectl get svc
```

No Minikube:

```bash
minikube service frontend
```

## O que estudar

- Pod
- Deployment
- Service
- ConfigMap / Secret
- readiness / liveness
- resources
- HPA
- Ingress
- Helm

Os manifests são deliberadamente didáticos. Em produção, use StatefulSets/PVCs ou serviços gerenciados para PostgreSQL/Kafka.
