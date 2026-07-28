<img width="959" height="468" alt="image" src="https://github.com/user-attachments/assets/62a565bc-8e80-4eac-8cc9-23fd8f36e7cb" />

# 🚨 Incident Management Platform

A production-grade backend application built with **Java** and **Spring Boot** that demonstrates enterprise software development practices. The platform enables organizations to create, manage, search, and monitor incidents while showcasing scalable architecture, security, caching, search, and observability.

---

## ✨ Features

- 🔐 JWT-based Authentication & Authorization
- 🚨 Incident Creation and Management
- 💬 Incident Comments
- ⬆️ Incident Escalation Workflow
- 🏢 Organization Management
- 🔍 Full-Text Search with Elasticsearch
- ⚡ Redis Caching
- 📊 Real-time Monitoring with Prometheus & Grafana
- 📖 Interactive API Documentation (Swagger/OpenAPI)
- 🗄️ Database Versioning with Flyway
- 🐳 Dockerized Development Environment
- ✅ Request Validation
- 🧪 Unit & Integration Testing

---

## 🛠 Tech Stack

| Category | Technologies |
|----------|--------------|
| Language | Java 21 |
| Framework | Spring Boot 3 |
| Security | Spring Security, JWT |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Search | Elasticsearch |
| Cache | Redis |
| Monitoring | Spring Boot Actuator, Micrometer, Prometheus, Grafana |
| API Docs | Swagger / OpenAPI |
| Database Migration | Flyway |
| Containerization | Docker & Docker Compose |
| Build Tool | Maven |
| Testing | JUnit 5, Mockito |
| Code Quality | SonarQube |

---

## 📂 Project Structure

```text
src/main/java/com/company/incident
├── audit
├── comment
├── escalation
├── identity
├── incident
├── organization
├── search
└── shared
```

Each module follows a layered architecture:

```text
Controller
    │
    ▼
 Service
    │
    ▼
Repository
    │
    ▼
PostgreSQL
```

---

## 🏗 Architecture

```text
                Client
                   │
              REST APIs
                   │
        Spring Boot Application
                   │
   ┌─────────┬─────────┬─────────┐
   │         │         │         │
PostgreSQL Redis Elasticsearch Actuator
   │
Flyway
                   │
             Micrometer
                   │
             Prometheus
                   │
               Grafana
```

---

## 📊 Observability

The application exposes production-ready metrics using Spring Boot Actuator and Micrometer.

### Business Metrics

- Total incidents created
- Incident distribution by priority

Example Prometheus query:

```promql
sum by(priority) (incidents_total{priority!=""})
```

### Infrastructure Metrics

- JVM Memory Usage
- CPU Usage
- HTTP Request Metrics
- Application Health
- Database Connection Pool Metrics

---

## 🔐 Security

- JWT Authentication
- BCrypt Password Encryption
- Stateless Session Management
- Protected REST Endpoints
- Role-Based Authorization

---

## 🔍 Search

Powered by Elasticsearch for fast full-text search.

Supports searching incidents by:

- Title
- Description
- Priority
- Status

---

## ⚡ Caching

Redis is used to cache frequently accessed data, reducing database load and improving API response times.

---

## 📖 API Documentation

After starting the application:

| Service | URL |
|---------|-----|
| Swagger UI | `http://localhost:8080/swagger-ui/index.html` |
| OpenAPI Docs | `http://localhost:8080/v3/api-docs` |

---

## 📈 Monitoring

| Service | URL |
|---------|-----|
| Prometheus | `http://localhost:9090` |
| Grafana | `http://localhost:3000` |

---

## 🚀 Getting Started

### Clone the repository

```bash
git clone https://github.com/<your-username>/incident-management-platform.git
cd incident-management-platform
```

### Start dependencies

```bash
docker compose up -d
```

### Run the application

```bash
./mvnw spring-boot:run
```

The application will be available at:

```
http://localhost:8080
```

---

## 📌 Roadmap

- Email Notifications
- Kafka Event Publishing
- Distributed Tracing
- Rate Limiting
- CI/CD Pipeline
- Kubernetes Deployment
- Role-Based Access Control (RBAC)

---

## 📸 Screenshots

> Add screenshots of:

- Swagger UI
- Grafana Dashboard
- Prometheus Metrics
- Elasticsearch Search Results
- SonarQube Report

---

## 🎯 Highlights

- Clean, modular architecture
- RESTful API design
- Secure authentication with JWT
- Redis caching
- Elasticsearch integration
- Dockerized environment
- Database migrations with Flyway
- Production-ready observability
- Metrics dashboard with Grafana
- Enterprise backend development practices

---

## 👨‍💻 Author

**Devi Sireesha Seru**

Backend Developer | Java • Spring Boot • Microservices • PostgreSQL • Redis • Elasticsearch • Docker
