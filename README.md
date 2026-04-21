# TP Micro-Service Deployment Pattern: Docker, Docker-Compose

This project is a practical deployment of a Spring Boot microservices architecture using Docker and Docker Compose.

It implements the following patterns:
- Client-Side Discovery
- Self-Registration
- API Gateway
- Circuit Breaker

## Architecture

### Base version
- `registry`: Eureka Service Registry
- `Gateway`: API Gateway
- `ms-patient`
- `ms-ordonnance`
- `ms-remboursement`

### Extended database version
- `ms-patient-mysql`: patient microservice backed by MySQL
- `ms-ordonnance-mongo`: ordonnance microservice backed by MongoDB
- `mysql-db`
- `mongo-db`

## Project Structure

```text
.
├── registry/
├── Gateway/
├── ms-patient/
├── ms-ordonnance/
├── ms-remboursement/
├── ms-patient-mysql/
├── ms-ordonnance-mongo/
├── docker-compose.yml
├── docker-compose-db.yml
└── .env
```

## Requirements

- Docker
- Docker Compose
- Java 21
- Maven

## Dockerfiles

Each service contains its own `Dockerfile`.

Edge microservices:
- `registry/Dockerfile`
- `Gateway/Dockerfile`

Business microservices:
- `ms-patient/Dockerfile`
- `ms-ordonnance/Dockerfile`
- `ms-remboursement/Dockerfile`
- `ms-patient-mysql/Dockerfile`
- `ms-ordonnance-mongo/Dockerfile`

## Compose Files

### `docker-compose.yml`
Base orchestration for:
- Eureka Registry
- Gateway
- ms-patient
- ms-ordonnance
- ms-remboursement

Only edge services expose ports to the host:
- Eureka: `8888`
- Gateway: `7777`

### `docker-compose-db.yml`
Extended orchestration using dynamic configuration from `.env` for:
- Eureka Registry
- Gateway
- ms-patient-mysql
- ms-ordonnance-mongo
- ms-remboursement
- MySQL
- MongoDB

## Environment Configuration

The file `.env` is used by `docker-compose-db.yml`.

Main variables:
- `EUREKA_IMAGE`
- `GATEWAY_IMAGE`
- `MS_PATIENT_MYSQL_IMAGE`
- `MS_ORDONNANCE_MONGO_IMAGE`
- `MS_REMBOURSEMENT_IMAGE`
- `EUREKA_EXTERNAL_PORT`
- `GATEWAY_EXTERNAL_PORT`
- `SPRING_PROFILE`
- `EUREKA_URL`
- `PATIENT_SERVICE_NAME`
- `ORDONNANCE_SERVICE_NAME`
- `REMBOURSEMENT_SERVICE_NAME`
- `MYSQL_*`
- `MONGO_*`

## Run The Base Version

```bash
docker compose -f docker-compose.yml up -d --build
```

## Run The Database Version

```bash
docker compose -f docker-compose-db.yml up -d --build
```

## Stop The Stack

```bash
docker compose -f docker-compose-db.yml down
```

To also remove named volumes:

```bash
docker compose -f docker-compose-db.yml down -v
```

## Access

### Eureka Dashboard

```text
http://localhost:8888
```

### Gateway Test

```text
http://localhost:7777/service-patient/api/patient/1
```

This request goes through Gateway, then Eureka resolves the target microservices dynamically.

## Database Access

### MySQL

Open MySQL inside the container:

```bash
docker exec -it mysql-db mysql -u patient_user -ppatient_pass patientdb
```

Useful commands:

```sql
show tables;
select * from patient;
select * from antecedent_medical;
```

### MongoDB

Open Mongo shell inside the container:

```bash
docker exec -it mongo-db mongosh ordonnancedb
```

Useful commands:

```javascript
show collections
db.ordonnance.find().pretty()
```

## Gateway Routes

Defined in [Gateway/src/main/resources/application.yaml](/Users/mac/Downloads/TP4_Gateway_2026-master/Gateway/src/main/resources/application.yaml):

- `/service-patient/**`
- `/service-ordonnance/**`
- `/ms-remboursement/**`

The patient route also uses a circuit breaker fallback.

## What This TP Demonstrates

- Containerization of each microservice with Docker
- Orchestration using Docker Compose
- External exposure only for edge services
- Static environment configuration in the base version
- Dynamic configuration via `.env` in the extended version
- Dependency ordering between services
- Integration of MySQL and MongoDB in a microservices architecture

## Author

- Souhaib Belmaksene

