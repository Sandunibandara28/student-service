# Student Service API

A Spring Boot REST API for managing student records using PostgreSQL.

## Technologies
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL (Amazon RDS)
- Docker
- AWS EC2
- GitHub Actions
- SonarCloud
- Trivy

## API Endpoints

Method      Endpoint         Description 

GET     `/api/students`      Get all students 
POST    `/api/students`      Add a student 
PUT     `/api/students/{id}` Update a student 
DELETE  `/api/students/{id}` Delete a student 

## Deployment

The application runs in a Docker container on Amazon EC2 and connects to an Amazon RDS PostgreSQL database.

## CI/CD

GitHub Actions automates the build, code analysis, Docker image build, security scanning, and Amazon ECR image push.
