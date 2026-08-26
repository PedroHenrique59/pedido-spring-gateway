# Observabilidade

## Actuator

Cada serviço expõe:

```text
/actuator/health
/actuator/metrics
/actuator/prometheus
```

## Prometheus

Prometheus coleta métricas dos serviços.

Abra:

http://localhost:9090

Experimente:

```text
http_server_requests_seconds_count
jvm_memory_used_bytes
process_cpu_usage
```

## Grafana

Abra:

http://localhost:3000

Login:

```text
admin / admin
```

A datasource Prometheus já é provisionada.

## Próximo exercício

Adicione:

- dashboards
- alertas
- logs centralizados
- OpenTelemetry
- traceId/correlationId
- Jaeger/Tempo
