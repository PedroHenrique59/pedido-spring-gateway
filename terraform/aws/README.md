# Terraform / AWS

Esta pasta não cria uma infraestrutura completa por padrão.

Use-a como roteiro para transformar o laboratório local em cloud:

```text
VPC
 ├── EKS
 │    └── Helm
 ├── RDS PostgreSQL
 ├── MSK Kafka
 ├── ALB
 └── Secrets Manager
```

Depois evolua para:
- IAM
- Security Groups
- CloudWatch
- autoscaling
- S3
- Route53
- ACM
