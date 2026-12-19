# Finora – System Architecture

## 1. Overview

Finora is a personal finance management backend built using Java and Spring Boot.

The application follows a layered architecture that separates HTTP request handling, business logic, data access, and shared infrastructure.

The main objective is to maintain separation of concerns, improve maintainability, and enforce user-specific access to financial data.

## 2. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 21 |
| Backend Framework | Spring Boot 3.5.15 |
| Build Tool | Maven |
| Database | MySQL |
| ORM | Spring Data JPA / Hibernate |
| Authentication | JWT |
| Security | Spring Security |
| Database Migrations | Flyway |
| API Validation | Jakarta Bean Validation |

## 3. Architectural Layers

Finora uses the following logical layers:

### Controller Layer

Responsible for:
- Exposing REST API endpoints.
- Accepting HTTP requests.
- Validating incoming request data.
- Returning structured API responses.

Controllers should delegate business operations to services rather than implement business logic themselves.

### Service Layer

Responsible for:
- Implementing business rules.
- Managing financial operations.
- Enforcing user-specific data access.
- Coordinating repository operations.
- Defining transaction boundaries.

### Repository Layer

Responsible for:
- Database access.
- Query execution.
- Retrieving user-specific records.
- Pagination, filtering, and sorting.

Spring Data JPA is used for database interaction.

### DTO Layer

Data Transfer Objects separate API request and response structures from persistence entities.

They help control which data enters and leaves the application.

### Common and Exception Layers

Shared components provide consistent API responses and centralized exception handling.

## 4. Package Structure

The application uses feature-based packages:

```text
com.naveens.finora/
│
├── auth/
├── user/
├── category/
├── income_source/
├── income/
├── expense/
├── budget/
├── dashboard/
│
├── common/
├── config/
└── exception/
```

Each feature package contains the components needed for its respective business functionality.

## 5. Request Processing Flow

A typical authenticated API request follows this flow:

```text
Client
  |
  v
Spring Security Filter Chain
  |
  v
JWT Authentication Filter
  |
  v
Controller
  |
  v
Service
  |
  v
Repository
  |
  v
MySQL Database
```

The response travels back through the application and is returned to the client using the common API response structure.

## 6. Authentication and Authorization

Finora uses JSON Web Tokens (JWT) for stateless authentication.

The authentication flow:

1. A user registers or logs in.
2. The application validates the supplied credentials.
3. Passwords are verified using password hashing.
4. A JWT is generated after successful authentication.
5. The client sends the token with subsequent protected requests.
6. The JWT filter validates the token and establishes the authenticated security context.
7. Protected endpoints require authentication.

User-specific authorization is enforced to prevent users from accessing another user's financial records.

## 7. Database Management

Finora uses MySQL as its relational database.

Spring Data JPA and Hibernate handle persistence operations.

Flyway manages database schema migrations.

Hibernate is configured with schema validation rather than automatically modifying the database schema.

Database constraints help maintain referential integrity and enforce ownership relationships.

## 8. Transaction Management

Spring's transaction management is used to maintain consistency during database operations.

Service-layer operations that modify data use transactional boundaries where required.

Read-only operations can use read-only transactions to communicate their intent.

## 9. Error Handling

Finora uses centralized exception handling through a global exception handler.

The application provides consistent error responses for situations such as:

- Request validation failures.
- Resource not found.
- Authentication failures.
- Duplicate records.
- Invalid filters and sorting parameters.
- Business rule violations.

## 10. API Response Structure

API responses follow a common structure:

```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {},
  "errors": null
}
```

The `success`, `message`, `data`, and `errors` fields provide a consistent response format.

## 11. Design Principles

The architecture emphasizes:

- Separation of concerns.
- Feature-based package organization.
- User-specific data isolation.
- Centralized exception handling.
- Database integrity.
- Transaction management.
- Maintainable and testable business logic.

---

**Project:** Finora  
**Repository:** https://github.com/NAVEENS-K/finora