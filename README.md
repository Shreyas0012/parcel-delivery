# Parcel Delivery API

Spring Boot REST API for managing customers and parcel deliveries backed by PostgreSQL.

## Prerequisites
- Java 21
- PostgreSQL running locally (default database: `VENDORVERSE`)

## Setup & Run Locally
1. Copy `.env.example` to `.env` and fill in your PostgreSQL credentials:
   ```bash
   cp .env.example .env
   ```
2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
   (On Windows: `.\mvnw.cmd spring-boot:run`)

## Build & Test
```bash
./mvnw test
./mvnw clean package
```

## Docker
```bash
docker build -t parcel-delivery .
docker run -p 8080:8080 --env-file .env parcel-delivery
```
