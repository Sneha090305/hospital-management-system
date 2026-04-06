# Hospital Management System

## Overview

This is a Spring Boot backend application for managing patient data. It provides REST APIs with JWT-based authentication and uses MySQL for data storage.

## Technologies Used

* Java
* Spring Boot
* Spring Security
* Spring Data JPA
* MySQL
* Maven

## Project Structure

```text
com.example.hms
 ├── config
 ├── controller
 ├── entity
 ├── repository
 ├── service
 └── security
```

## Authentication

Generate token:

```http
GET /auth/login?username=admin&password=admin
```

Use token in headers:

```text
Authorization: Bearer <token>
```

## API Endpoints

Create patient:

```http
POST /api/patients
```

Get all patients:

```http
GET /api/patients
```

Get patient by id:

```http
GET /api/patients/{id}
```

Delete patient:

```http
DELETE /api/patients/{id}
```

## Sample Request Body

```json
{
  "name": "John",
  "age": 25,
  "disease": "Fever"
}
```

## Setup

Clone the repository:

```bash
git clone https://github.com/your-username/hospital-management-system.git
cd hospital-management-system
```

Configure database in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

Run the application:

```bash
mvn spring-boot:run
```

## Notes

* All APIs except login require a JWT token
* Ensure MySQL is running before starting the application

## Author

Sneha
