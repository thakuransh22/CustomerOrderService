# Spring Boot Microservices Project

A microservices-based application developed using Spring Boot, demonstrating service-to-service communication, service discovery, centralized monitoring, and distributed tracing.

## Overview

This project demonstrates how multiple independent Spring Boot services communicate and work together to build a distributed application.

The application currently includes Customer Service and Order Service, with service discovery and monitoring infrastructure.

## Architecture

```text
                 Client
                   |
              API Gateway
                   |
          Service Registry
             /         \
    Customer Service   Order Service
             \         /
              OpenFeign

       Monitoring & Observability
       ├── Spring Boot Admin
       └── Zipkin
```

*Note: Update this diagram to reflect your actual implementation.*

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Application framework |
| Spring Cloud | Microservices ecosystem |
| Spring Data JPA | Database operations |
| MySQL | Database |
| OpenFeign | Inter-service communication |
| Eureka | Service discovery |
| Spring Boot Admin | Application monitoring |
| Zipkin | Distributed tracing |
| Maven | Dependency management |
| Git & GitHub | Version control |

## Services

### Customer Service
- Customer registration and management.
- CRUD operations.
- MySQL database integration.

### Order Service
- Order creation and management.
- Communicates with Customer Service using OpenFeign.
- Validates customer information during order placement.

### Infrastructure Services
- Service Registry: Service registration and discovery.
- Spring Boot Admin: Application health and monitoring.
- Zipkin: Distributed tracing.
- API Gateway: Centralized request routing. *(Update when implemented.)*

## Configuration

Database credentials are configured using environment variables instead of hardcoding them in application configuration files.

Required environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/your_database
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

Configure these variables before starting the respective services.

## Getting Started

### Prerequisites

- Java 21
- Maven
- MySQL
- Git

### Setup

1. Clone this repository:

```bash
git clone YOUR_REPOSITORY_URL
```

2. Create the required MySQL databases.

3. Configure database environment variables.

4. Import the individual Maven projects into Eclipse or your preferred IDE.

5. Start the infrastructure services.

6. Start Customer Service and Order Service.

7. Test the APIs using Postman.

## Learning Objectives

- Understanding microservices architecture.
- Implementing service discovery.
- Building inter-service communication using OpenFeign.
- Managing application health and monitoring.
- Implementing distributed tracing.
- Managing independent service configurations.

## Future Enhancements

- Centralized configuration management.
- API Gateway integration.
- Authentication and authorization.
- Improved fault tolerance and resilience.

## Author

Developed as a hands-on Spring Boot Microservices learning project.

## Architectural Diagram 
<img width="1479" height="866" alt="Screenshot (447)" src="https://github.com/user-attachments/assets/906a4a56-6857-4a07-aba3-f395f9500c7a" />
