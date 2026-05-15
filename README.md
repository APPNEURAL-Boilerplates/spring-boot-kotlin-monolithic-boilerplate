# Spring Boot Kotlin Monolithic Boilerplate

A monolithic REST API boilerplate built with Spring Boot and Kotlin.

## Features

- **Spring Boot 3.3** with Kotlin 1.9
- **Modular monolithic** architecture with separate `item` and `user` domains
- In-memory storage with `ConcurrentHashMap`
- Jackson Kotlin module for JSON serialization
- Gradle Kotlin DSL

## Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Root message |
| GET | `/health` | Health check |
| GET | `/api/v1/items` | List items |
| POST | `/api/v1/items` | Create item |
| GET | `/api/v1/items/{id}` | Get item |
| PATCH | `/api/v1/items/{id}` | Update item |
| DELETE | `/api/v1/items/{id}` | Delete item |
| GET | `/api/v1/users` | List users |
| POST | `/api/v1/users` | Create user |
| GET | `/api/v1/users/{id}` | Get user |
| PATCH | `/api/v1/users/{id}` | Update user |
| DELETE | `/api/v1/users/{id}` | Delete user |

## Getting Started

### Prerequisites

- JDK 21
- Gradle 8+

### Run locally

```bash
./gradlew bootRun
```

### Run tests

```bash
./gradlew test
```

### Build Docker image

```bash
make docker-build
```

### Run with Docker Compose

```bash
make docker-run
```
