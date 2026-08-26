# Estudo guiado

## Etapa 1 — entender o fluxo
- Leia o Angular.
- Leia o Gateway.
- Leia Order Service.
- Veja o banco.
- Veja o evento Kafka.
- Leia Notification Service.

## Etapa 2 — Java moderno
Troque DTOs por records.
Adicione enums.
Experimente Stream API.
Compare código imperativo e funcional.
Crie um teste de concorrência.
Experimente virtual threads em uma operação I/O.

## Etapa 3 — Spring
Adicione:
- @ControllerAdvice
- Bean Validation
- profiles
- configuração externa
- cache
- testes com MockMvc
- Testcontainers

## Etapa 4 — arquitetura
Implemente:
- timeout
- retry
- circuit breaker
- idempotência
- Outbox Pattern
- correlation ID

## Etapa 5 — Kafka
Experimente:
- consumer group
- partitions
- retry
- DLQ
- chave da mensagem
- ordem de processamento

## Etapa 6 — Kubernetes
Comece com:
- Pod
- Deployment
- Service
- ConfigMap
- Secret
- probes
- resources
- HPA
- Ingress

## Etapa 7 — observabilidade
Adicione:
- métricas customizadas
- logs estruturados
- traceId
- OpenTelemetry
- tracing distribuído

## Etapa 8 — cloud
Transforme:
Docker Compose -> Kubernetes -> AWS.

## Exercícios obrigatórios

1. Faça o pagamento ser idempotente.
2. Faça o pedido possuir status CREATED/PAYMENT_PENDING/PAID/CANCELLED.
3. Publique `payment.approved`.
4. Faça Order Service consumir esse evento.
5. Implemente Outbox Pattern.
6. Adicione Testcontainers.
7. Adicione retry + DLQ no Kafka.
8. Adicione circuit breaker.
9. Coloque limites de CPU/memória no Kubernetes.
10. Configure HPA.
