# Customer Management System — Microservices Architecture
 
A microservices-based customer management system built to demonstrate distributed systems design, asynchronous messaging, fraudulent customer management and containerized deployment.
 
---
 
## Project Overview
 
This project implements a customer management platform using a microservices architecture, where each service is independently deployable and loosely coupled. The system is designed to handle customer data across isolated services, with asynchronous communication between them and a centralized service discovery mechanism.
 
The goal of this project was to apply and demonstrate core distributed systems concepts including:
- Service decomposition and isolation
- Asynchronous inter-service communication
- Service discovery and load balancing
- Containerized deployment

## Tech Stack
 
| Layer | Technology |
|---|---|
| Backend Services | Spring Boot (Java) |
| Asynchronous Messaging | Apache Kafka, RabbitMQ |
| Service Discovery | Eureka Server (Netflix OSS) |
| Database | PostgreSQL |
| Containerization | Docker |


### Prerequisites
- Docker & Docker Compose
- Java 17+
- Maven
