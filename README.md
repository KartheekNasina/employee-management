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
  
## Project Architecture

The application follows a layered architecture to maintain separation of concerns and improve code maintainability.

```text
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
PostgreSQL Database
```

### Package Structure

- **controller:** Handles incoming REST API requests.
- **service:** Contains business logic.
- **service.impl:** Contains service implementations.
- **repository:** Handles database operations using Spring Data JPA.
- **entity:** Contains JPA entity classes.
- **dto:** Defines request and response objects.
- **mapper:** Converts entities into DTOs and vice versa.
- **exception:** Handles custom exceptions and global exception handling.
- **config:** Contains application configuration classes.
  
## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get employees with pagination and sorting |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## How to Run the Project

### Prerequisites
- Java 17 or later
- Maven
- PostgreSQL
- IntelliJ IDEA (optional)

### Setup Instructions

1. Clone the repository:

   `git clone https://github.com/KartheekNasina/employee-management-system.git`

2. Open the project in IntelliJ IDEA.

3. Create a PostgreSQL database for the application.

4. Navigate to `src/main/resources/` and copy `application-example.properties` as `application.properties`.

5. Update the database URL, username and password in `application.properties` with your local PostgreSQL credentials.

6. Build the project:

   `mvn clean install`

7. Run the Spring Boot application from IntelliJ IDEA or using:

   `mvn spring-boot:run`

8. Access the APIs using Postman.

**Note:** Use your own database credentials. Never commit passwords or other sensitive information to GitHub.

## API Testing
APIs can be tested using Postman.

## Author

Java Backend Developer | Spring Boot | REST API Development

GitHub: https://github.com/KartheekNasina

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
## Pagination and Sorting

The employee API supports pagination and sorting.

**1. Get the first 5 employees**

```http
GET /api/employees?page=0&size=5
```

**2. Get the next 5 employees**

```http
GET /api/employees?page=1&size=5
```

**3. Sort employees by salary in descending order**

```http
GET /api/employees?sort=salary,desc
```

**4. Sort employees by first name in ascending order**

```http
GET /api/employees?sort=firstName,asc
```
## Postman API Collection

The Postman collection is included in this repository.

**How to use it:**
1. Download `Employee-Management-System.postman_collection.json` from this repository.
2. Open Postman.
3. Click Import and select the downloaded JSON file.
4. Start the Spring Boot application.
5. Execute the API requests from the imported collection.

Make sure the PostgreSQL database is configured and the application is running before testing the APIs.

## Sample Paginated Response

**Endpoint:** `GET /api/employees?page=0&size=5`

**Sample Response:**

```json
{
  "content": [
    {
      "id": 1,
      "firstName": "John",
      "lastName": "Smith",
      "email": "john.smith@example.com",
      "department": "Engineering",
      "salary": 55000
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 5,
  "number": 0,
  "first": true,
  "last": true
}
```
## API Screenshots

### Employee API Response
![Employee API Response](screenshots/employee-api-response.png)

### Employee Pagination Response
![Employee Pagination Response](screenshots/employee-pagination-response.png)
