# 🔐 Zero-Trust API Security Gateway

> Production-grade API gateway — JWT/SAML2 auth, rate limiting, PCI-DSS audit logging, Redis token store.

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud%20Gateway-4.x-brightgreen?style=flat-square)
![Redis](https://img.shields.io/badge/Redis-7.x-red?style=flat-square)
![Security](https://img.shields.io/badge/PCI--DSS-Aligned-gold?style=flat-square)

## Features
- JWT (RS256) + SAML 2.0 authentication via global filter
- Sliding-window rate limiting per IP/user (Redis-backed)
- PCI-DSS aligned structured audit logging (requestId, user, IP, duration)
- Circuit breakers via Resilience4j
- Retry policies + load balancing
- Prometheus metrics + Grafana dashboards

## Quick Start
```bash
git clone https://github.com/satyavarun031/spring-security-gateway
cd spring-security-gateway
docker-compose up -d
./mvnw spring-boot:run
```

## Author
**Satya Varun Bandi** · [LinkedIn](https://www.linkedin.com/in/satya-varun/) · [Portfolio](https://satyavarun031.github.io)
