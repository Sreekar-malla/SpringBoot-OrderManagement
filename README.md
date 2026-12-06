# Spring Boot User & Order Management API

A RESTful backend application built using Java and Spring Boot to manage users and their associated orders. The application provides CRUD operations and uses Spring Data JPA and Hibernate for database interaction with PostgreSQL.

## Features

- Create, retrieve, update, and delete users
- Create, retrieve, update, and delete orders
- Entity relationships between users and orders
- DTO-based data transfer
- Layered architecture using Controller, Service, and Repository layers
- Persistent data storage using PostgreSQL
- Database interaction using Spring Data JPA and Hibernate

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **ORM:** Hibernate
- **Persistence:** Spring Data JPA
- **Database:** PostgreSQL
- **Containerization:** Docker
- **Build Tool:** Maven
- **API Testing:** Postman

## Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests and API responses.
- **Service Layer:** Contains business logic and communicates with repositories.
- **Repository Layer:** Interacts with the database using Spring Data JPA.
- **DTO Layer:** Transfers data between the client and application.
- **Entity Layer:** Represents database entities and their relationships.

## Database

PostgreSQL is used for persistent storage. Hibernate manages the object-relational mapping between Java entities and database tables.

## Getting Started

1. Clone the repository.
2. Configure your PostgreSQL database connection in `application.properties`.
3. Ensure PostgreSQL is running.
4. Run the application using IntelliJ IDEA or Maven.

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

## Future Improvements

- Implement authentication and authorization using Spring Security
- Add validation and exception handling
- Add API documentation using Swagger/OpenAPI
