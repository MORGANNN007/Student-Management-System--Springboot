# Student Management System

A RESTful CRUD API built with **Spring Boot** to manage student records — supporting Create, Read, Update (full & partial), and Delete operations, backed by a MySQL database.


---

## Features

- Get all students / get a student by ID
- Create a new student (with input validation)
- Update a student — full update (PUT) and partial update (PATCH)
- Delete a student
- Clean, centralized error handling (404 for missing resources, 400 for invalid input)
- DTO-based API design (Entities are never exposed directly to the outside world)

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17+ | Core language |
| Spring Boot | Application framework |
| Spring Web | REST API layer |
| Spring Data JPA (Hibernate) | Database ORM |
| MySQL | Relational database |
| ModelMapper | Entity ⇄ DTO conversion |
| Lombok | Boilerplate reduction (getters/setters/constructors) |
| Spring Boot Validation | Request data validation |
| Maven | Dependency & build management |
| Postman | API testing |

---

## Project Structure

```
src/main/java/com/example/studentmanagement/
├── StudentManagementApplication.java   # Application entry point
├── config/
│   └── ModelMapperConfig.java          # ModelMapper bean configuration
├── controller/
│   └── StudentController.java          # REST endpoints
├── dto/
│   └── StudentDto.java                 # Data Transfer Object (API-facing)
├── entity/
│   └── Student.java                    # JPA Entity (database-facing)
├── exception/
│   ├── ErrorResponse.java              # Standard error response shape
│   ├── GlobalExceptionHandler.java     # Centralized exception handling
│   └── ResourceNotFoundException.java  # Custom exception for missing records
├── repository/
│   └── StudentRepository.java          # JPA repository (data access)
└── service/
    ├── StudentService.java             # Service interface (contract)
    └── StudentServiceImpl.java         # Service implementation (business logic)

src/main/resources/
└── application.properties              # App & database configuration
```

---

## Architecture / Request Flow

```
Postman
   ↓
Controller   → handles HTTP requests/responses
   ↓
Service      → business logic, Entity ⇄ DTO conversion
   ↓
Repository   → talks to the database (Spring Data JPA)
   ↓
MySQL Database
```

**Object flow example (Create Student):**

```
JSON (Postman)
   ↓
StudentDto        (via @RequestBody + validation)
   ↓
ModelMapper       (DTO → Entity)
   ↓
Student Entity
   ↓
Repository.save() → MySQL INSERT
   ↓
ModelMapper       (Entity → DTO)
   ↓
JSON response → Postman
```

---

## Prerequisites

- Java 17 or later
- Maven
- MySQL Server running locally (or accessible remotely)
- Postman (or any API testing tool)

---

## Setup & Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/<your-username>/student-management-system.git
   cd student-management-system
   ```

2. **Create the MySQL database**
   ```sql
   CREATE DATABASE student_db;
   ```

3. **Configure database credentials**

   Update `src/main/resources/application.properties` with your own MySQL username/password:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/student_db
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. **Build and run the application**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   The app will start on `http://localhost:8080`, and the `students` table will be created automatically.

---

## API Endpoints

Base URL: `http://localhost:8080/api/students`

| Method | Endpoint | Description | Request Body |
|---|---|---|---|
| GET | `/api/students` | Get all students | – |
| GET | `/api/students/{id}` | Get a student by ID | – |
| POST | `/api/students` | Create a new student | Full student object |
| PUT | `/api/students/{id}` | Fully update a student | Full student object (all fields required) |
| PATCH | `/api/students/{id}` | Partially update a student | Only the fields to change |
| DELETE | `/api/students/{id}` | Delete a student | – |

### Sample Request Body (POST / PUT)

```json
{
    "name": "Rahul Sharma",
    "age": 20,
    "email": "rahul@example.com"
}
```

### Sample Success Response

```json
{
    "id": 1,
    "name": "Rahul Sharma",
    "age": 20,
    "email": "rahul@example.com"
}
```

### Sample Error Response (404 – Not Found)

```json
{
    "status": 404,
    "message": "Student not found with id: 999",
    "timestamp": "2026-07-25T10:15:30.123456"
}
```

### Sample Error Response (400 – Validation Failed)

```json
{
    "name": "Name is required",
    "age": "Age must be greater than 0",
    "email": "Email should be a valid email address"
}
```

---

## Validation Rules

| Field | Rules |
|---|---|
| `name` | Required, cannot be blank |
| `age` | Required, must be greater than 0 |
| `email` | Required, must be a valid email format |

---

## Future Improvements

- Pagination & sorting for `GET /api/students`
- Unit and integration tests
- Spring Security (authentication/authorization)
- API documentation via Swagger/OpenAPI
- Logging with SLF4J

---


