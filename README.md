# Employee Management System

## Project Overview
A REST API-based Employee Management System developed using Java and Spring Boot. This application manages employee information and provides pagination and sorting capabilities.

## Technology Stack
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman

## Features
- Employee CRUD operations
- Request validation
- Global exception handling
- Custom exception handling
- Standardized API responses
- Pagination and sorting
- REST API testing using Postman

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get employees with pagination and sorting |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## How to Run the Project
1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure your PostgreSQL database connection.
4. Update the database credentials in your application configuration.
5. Run the Spring Boot application.

## API Testing
APIs can be tested using Postman.

## Author
Java Backend Developer

## Sample API Request and Response

### Create Employee

**Endpoint:** `POST /api/employees`

**Sample Request:**

```json
{
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com",
  "department": "Engineering",
  "salary": 55000
}
```

**Sample Response:**

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com",
  "department": "Engineering",
  "salary": 55000
}
```
