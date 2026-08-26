# Sistema de Gerenciamento de Pedidos — laboratório Java/Spring/Angular/Kubernetes

Projeto didático, pequeno e funcional, criado para servir como laboratório de estudo.

## Stack

- Java 21
- Spring Boot 3.4.x
- Spring Web / WebFlux
- Spring Data JPA
- Spring Security + JWT
- Spring Cloud Gateway
- PostgreSQL
- Apache Kafka
- Docker / Docker Compose
- Kubernetes
- Helm
- Angular 19 + Signals + RxJS
- Prometheus + Grafana
- Actuator
- OpenTelemetry-ready observability concepts
- GitHub Actions
- Terraform (estrutura de exemplo para AWS)

## Arquitetura

```text
                         ┌──────────────────────┐
                         │       Angular        │
                         │      Frontend        │
                         └──────────┬───────────┘
                                    │ HTTP
                                    ▼
                         ┌──────────────────────┐
                         │     API Gateway      │
                         │   Spring Gateway     │
                         │ JWT + routing        │
                         └──────────┬───────────┘
                                    │
                 ┌──────────────────┼───────────────────┐
                 ▼                  ▼                   ▼
        ┌────────────────┐ ┌────────────────┐ ┌────────────────┐
        │ Auth Service   │ │ Order Service  │ │ Payment Service│
        │ JWT            │ │ JPA            │ │ JPA            │
        └───────┬────────┘ └───────┬────────┘ └───────┬────────┘
                │                  │                   │
             Postgres           Postgres            Postgres
                                   │
                                   │ order.created
                                   ▼
                              ┌───────────┐
                              │   Kafka   │
                              └─────┬─────┘
                                    │
                                    ▼
                           Notification Service
                                    │
                                 Postgres

Observabilidade:
Spring Actuator -> Prometheus -> Grafana
```

## Pré-requisitos

Para executar com Docker:

- Docker Desktop / Docker Engine
- Docker Compose

Para desenvolvimento sem Docker:

- JDK 21
- Maven 3.9+
- Node.js 20+
- npm

## Executar tudo com Docker

Na raiz:

```bash
docker compose up --build
```

Aguarde os serviços subirem.

- Frontend: http://localhost:4200
- Gateway: http://localhost:8080
- Auth: http://localhost:8081
- Order: http://localhost:8082
- Payment: http://localhost:8083
- Notification: http://localhost:8084
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000

Grafana:
- usuário: admin
- senha: admin

## Usuário inicial

A API de autenticação cria usuários na primeira execução.

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Pedro","email":"pedro@example.com","password":"123456"}'
```

Login:

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"pedro@example.com","password":"123456"}'
```

Resposta:

```json
{
  "token": "...",
  "userId": 1,
  "name": "Pedro",
  "email": "pedro@example.com"
}
```

Use o token:

```text
Authorization: Bearer <TOKEN>
```

## Fluxo principal

1. Usuário cria conta.
2. Usuário faz login.
3. Angular armazena o JWT.
4. Angular envia JWT ao Gateway.
5. Gateway valida JWT e encaminha a requisição.
6. Order Service grava o pedido.
7. Order Service publica `order.created` no Kafka.
8. Notification Service consome o evento.
9. Payment Service pode ser acionado para simular pagamento.
10. Prometheus coleta métricas.
11. Grafana apresenta métricas.

## Endpoints

### Auth

```text
POST /auth/register
POST /auth/login
GET  /auth/actuator/health
```

### Orders

```text
POST /orders
GET  /orders
GET  /orders/{id}
```

Exemplo:

```json
{
  "customerName": "Pedro",
  "items": [
    {
      "product": "Notebook",
      "quantity": 1,
      "unitPrice": 4500.00
    },
    {
      "product": "Mouse",
      "quantity": 2,
      "unitPrice": 120.00
    }
  ]
}
```

### Payment

```text
POST /payments/{orderId}
GET  /payments/{orderId}
```

### Notification

```text
GET /notifications
```

## Estrutura

```text
pedido-lab/
├── auth-service/
├── order-service/
├── payment-service/
├── notification-service/
├── api-gateway/
├── frontend/
├── k8s/
├── helm/
├── observability/
├── terraform/
├── .github/workflows/
└── docker-compose.yml
```

## Como estudar

Uma sequência recomendada:

1. Rode tudo.
2. Faça cadastro/login pelo Angular.
3. Crie um pedido.
4. Observe o pedido no PostgreSQL.
5. Observe o evento no Kafka.
6. Veja a notificação sendo criada.
7. Pare o Notification Service e crie outro pedido.
8. Suba novamente e observe o consumidor processar as mensagens.
9. Acesse Prometheus/Grafana.
10. Faça alterações pequenas e observe os efeitos.
11. Suba o ambiente no Kubernetes local.
12. Leia os manifests e transforme-os em Helm.
13. Depois tente substituir a infraestrutura local por AWS.

## Observação importante

Este projeto é propositalmente didático. JWT usa uma chave compartilhada por variável de ambiente; credenciais e configurações simples estão presentes para facilitar o laboratório. Em produção, use secret management, rotação de chaves, TLS, políticas de rede, banco gerenciado, migrations, tracing distribuído completo, testes de contrato e hardening de segurança.
