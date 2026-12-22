# Day 2 - Spring Data JPA with MySQL

## Run
1. Create the database: CREATE DATABASE studentdb;
2. Set your MySQL password in application.properties
3. mvn spring-boot:run, then open http://localhost:8081

## Endpoints
- GET, POST /students
- GET, PUT, DELETE /students/{id}
- GET /students/department/{department}
- GET /students/name/{name}
- GET /students/marks/{marks}
