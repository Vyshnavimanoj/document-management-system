# Document Management System using Microservices

## Project Description
A Spring Boot Microservices-based Document Management System with:
- User Authentication (Login/Register)
- User Management (CRUD)
- File Upload & Download
- API Gateway Routing
- MySQL Database

## Microservices
| Service | Port | Description |
|---|---|---|
| Auth Service | 8081 | Register and Login |
| User Service | 8082 | User CRUD operations |
| File Service | 8083 | File Upload/Download |
| API Gateway | 8080 | Routes all requests |

## How to Run

### Prerequisites
- Java 17
- Maven
- MySQL
- Docker (optional)

### Run Manually
1. Start MySQL and create database:
```sql
CREATE DATABASE docdb;
```

2. Run each service: