# Similar Products Service

This is a **resilient**, **hexagonally-architected** Spring Boot microservice that fetches and returns **similar products** to a given product ID via an external API.

It is designed for **performance**, **fault tolerance**, and **testability**, featuring:
- Circuit Breaker and Retry strategies using **Resilience4j**
- In-memory caching for repeated requests
- Full **integration and unit test coverage**
- OpenAPI documentation for easy client onboarding

---

## 🚀 Features

- Exposes `/product/{productId}/similar` endpoint
- Fetches similar product IDs and details from an external API (Simulado)
- Handles:
    - ✅ Successful product responses
    - ❌ Product not found
    - ⚠️ External API failures
    - 🕒 Slow or delayed responses (with timeout handling)
- Validates input and returns proper HTTP error codes
- E2E tested using Postman + Simulado mock server

---

## 🐳 Running with Docker Compose

### 🔧 Prerequisites

- [Docker](https://www.docker.com/) installed
- [Docker Compose](https://docs.docker.com/compose/) installed

### 🛠️ Start the App

Run the Spring Boot application:

```bash
docker compose up --build
