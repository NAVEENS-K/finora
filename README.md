# Finora — Personal Finance Management API

\<p align="center">
&#x20; \<strong>A secure, user-scoped personal finance management backend built with Java and Spring Boot.\</strong>
\</p>

\<p align="center">
&#x20; \<img src="[https://img.shields.io/badge/Java-21-orange?logo=openjdk](https://img.shields.io/badge/Java-21-orange?logo=openjdk)" alt="Java 21">
&#x20; \<img src="[https://img.shields.io/badge/Spring%20Boot-3.5.15-6DB33F?logo=springboot](https://img.shields.io/badge/Spring%20Boot-3.5.15-6DB33F?logo=springboot)" alt="Spring Boot">
&#x20; \<img src="[https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql](https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql)" alt="MySQL">
&#x20; \<img src="[https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven)" alt="Maven">
&#x20; \<img src="[https://img.shields.io/badge/API-REST-blue](https://img.shields.io/badge/API-REST-blue)" alt="REST API">
&#x20; \<img src="[https://img.shields.io/badge/Authentication-JWT-black](https://img.shields.io/badge/Authentication-JWT-black)" alt="JWT">
\</p>

---

## Overview

Finora is a backend application designed to help users manage their personal finances through a structured REST API.

It provides functionality for tracking income and expenses, organizing financial categories, managing monthly budgets, and retrieving financial summaries through a dashboard.

The application follows a layered architecture using Spring Boot, Spring Data JPA, Spring Security, and MySQL. It uses JWT-based authentication and user-scoped data access to ensure that authenticated users can access only their own financial records.

Finora is being developed with an emphasis on backend engineering fundamentals, database integrity, secure API design, and maintainable application architecture.

## Features

### Authentication and Security

- User registration and login.
- JWT-based authentication.
- Stateless authentication using Spring Security.
- Protected API endpoints.
- Authenticated user resolution.
- User-scoped data access.

### Income Management

- Create income records.
- Retrieve income records.
- Retrieve individual income records.
- Update income records.
- Delete income records.
- Associate income records with income sources.
- Filter income by date range and income source.
- Paginated and sortable income retrieval.

### Expense Management

- Create expense records.
- Retrieve expense records.
- Retrieve individual expense records.
- Update expense records.
- Delete expense records.
- Associate expenses with categories.
- Filter expenses by date range and category.
- Paginated and sortable expense retrieval.

### Category Management

- Organize financial transactions using categories.
- Associate categories with user-owned financial records.
- Prevent deletion of categories that are still referenced by dependent records.

### Income Source Management

- Organize income using income sources.
- Associate income records with their corresponding sources.
- Prevent deletion of income sources that are still referenced by income records.

### Budget Management

- Create monthly budgets for categories.
- Retrieve budget records.
- Update and delete budgets.
- Filter budgets by year, month, and category.
- Paginated and sortable budget retrieval.
- Calculate budget utilization and remaining amounts.

### Financial Dashboard

- Calculate total income.
- Calculate total expenses.
- Calculate savings.
- Calculate savings rate.
- Calculate total monthly budget.
- Calculate spending against budgeted categories.
- Calculate remaining budget.
- Display category-wise budget and expense summaries.
- Include budgeted categories with zero recorded spending.

### API and Data Management

- Consistent API response structure.
- Centralized exception handling.
- Request validation.
- Database migrations using Flyway.
- Database-level relational integrity.
- Pagination, filtering, and sorting.
- Transaction management for data modifications.

---

## Technology Stack

| Technology         | Purpose                          |
| ------------------ | -------------------------------- |
| Java 21            | Primary programming language     |
| Spring Boot 3.5.15 | Backend application framework    |
| Spring Web         | REST API development             |
| Spring Security    | Authentication and authorization |
| Spring Data JPA    | Database access and persistence  |
| Hibernate          | ORM                              |
| MySQL              | Relational database              |
| Flyway             | Database schema migrations       |
| JJWT 0.12.6        | JWT generation and validation    |
| Jakarta Validation | Request validation               |
| Lombok             | Boilerplate reduction            |
| Maven              | Dependency and build management  |
| JUnit 5            | Automated testing                |
| Mockito            | Mocking dependencies in tests    |

## Architecture

Finora follows a layered backend architecture that separates HTTP handling, business logic, persistence, and security responsibilities.

### Request Flow

```text
                  Client
                    |
                    v
              REST Controller
                    |
                    v
            Spring Security Filter
                    |
              JWT Validation
                    |
                    v
                Service
                    |
             Business Logic
                    |
                    v
              Repository
                    |
                    v
                  MySQL
                    |
                    v
              Response DTO
                    |
                    v
                Client
```

### Application Layers

**Controller Layer**

Responsible for:

- Handling HTTP requests.
- Validating incoming request data.
- Calling service methods.
- Returning standardized API responses.

**Service Layer**

Responsible for:

- Implementing business rules.
- Managing application workflows.
- Enforcing user ownership.
- Managing transactional operations.
- Mapping application data to response DTOs.

**Repository Layer**

Responsible for:

- Database operations.
- Entity retrieval and persistence.
- Filtering and aggregation queries.
- Pagination and sorting.

**Security Layer**

Responsible for:

- JWT authentication.
- Authentication context management.
- Stateless request security.
- Protecting authenticated endpoints.

**Exception Layer**

Responsible for:

- Centralized exception handling.
- Consistent error responses.
- Validation error handling.
- Resource-not-found handling.
- Conflict and authorization error handling.

---

## Project Structure

The application is organized by business domain.

```text
src/
├── main/
│   ├── java/
│   │   └── com/naveens/finora/
│   │       ├── auth/
│   │       ├── user/
│   │       ├── category/
│   │       ├── income/
│   │       ├── income_source/
│   │       ├── expense/
│   │       ├── budget/
│   │       ├── dashboard/
│   │       ├── common/
│   │       ├── config/
│   │       └── exception/
│   │
│   └── resources/
│       ├── db/
│       │   └── migration/
│       └── application.properties/
│
└── test/
    └── java/
```

Each business module maintains its relevant components, such as controllers, services, repositories, entities, and DTOs.

---

## Database Design

Finora uses MySQL as its relational database.

The main business entities include:

- User
- Category
- Income Source
- Income
- Expense
- Budget

### Entity Relationships

```text
                  User
                   |
          +--------+--------+
          |        |        |
          v        v        v
       Category  Income   Income Source
          |        ^        ^
          |        |        |
          |        +--------+
          |
       +--+----------------+
       |                   |
       v                   v
    Expense              Budget
```

Conceptually:

- A user owns their categories, income sources, income records, expenses, and budgets.
- Income records reference income sources.
- Expense records reference categories.
- Budgets reference categories.
- User ownership is enforced through application-level checks and relational database constraints.

### Database Migrations

Finora uses Flyway to manage database schema changes.

Hibernate is configured with:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

This allows Hibernate to validate the database schema without automatically generating or modifying the schema.

---

## API Documentation

All application endpoints use the `/api/v1` prefix.

### Authentication

| Method | Endpoint                | Description         | Authentication |
| ------ | ----------------------- | ------------------- | -------------- |
| POST   | `/api/v1/auth/register` | Register a user     | Public         |
| POST   | `/api/v1/auth/login`    | Authenticate a user | Public         |

### Expenses

| Method | Endpoint                | Description         |
| ------ | ----------------------- | ------------------- |
| POST   | `/api/v1/expenses`      | Create an expense   |
| GET    | `/api/v1/expenses`      | Retrieve expenses   |
| GET    | `/api/v1/expenses/{id}` | Retrieve an expense |
| PUT    | `/api/v1/expenses/{id}` | Update an expense   |
| DELETE | `/api/v1/expenses/{id}` | Delete an expense   |

Supported filters:

- `startDate`
- `endDate`
- `categoryId`

### Income

| Method | Endpoint               | Description               |
| ------ | ---------------------- | ------------------------- |
| POST   | `/api/v1/incomes`      | Create income             |
| GET    | `/api/v1/incomes`      | Retrieve income records   |
| GET    | `/api/v1/incomes/{id}` | Retrieve an income record |
| PUT    | `/api/v1/incomes/{id}` | Update an income record   |
| DELETE | `/api/v1/incomes/{id}` | Delete an income record   |

Supported filters:

- `startDate`
- `endDate`
- `incomeSourceId`

### Budgets

| Method | Endpoint               | Description       |
| ------ | ---------------------- | ----------------- |
| POST   | `/api/v1/budgets`      | Create a budget   |
| GET    | `/api/v1/budgets`      | Retrieve budgets  |
| GET    | `/api/v1/budgets/{id}` | Retrieve a budget |
| PUT    | `/api/v1/budgets/{id}` | Update a budget   |
| DELETE | `/api/v1/budgets/{id}` | Delete a budget   |

Supported filters:

- `year`
- `month`
- `categoryId`

### Dashboard

| Method | Endpoint                                      | Description                        |
| ------ | --------------------------------------------- | ---------------------------------- |
| GET    | `/api/v1/dashboard?month={month}&year={year}` | Retrieve monthly financial summary |

### Pagination and Sorting

The expense, income, and budget listing endpoints support pagination and sorting.

Example:

```http
GET /api/v1/expenses?page=0&size=10&sort=expenseDate,desc
```

Example with filters:

```http
GET /api/v1/expenses?startDate=2026-12-01&endDate=2026-12-31&categoryId=1&page=0&size=10
```

Supported pagination parameters:

| Parameter | Description                 |
| --------- | --------------------------- |
| `page`    | Zero-based page number      |
| `size`    | Number of records per page  |
| `sort`    | Property and sort direction |

The application applies pagination limits and validates permitted sorting fields.

---

## API Response Structure

Finora uses a consistent response structure for its REST API.

### Successful Response

```json
{
  "success": true,
  "message": "Expense created successfully.",
  "data": {
    "id": 1
  },
  "errors": null
}
```

### Error Response

```json
{
  "success": false,
  "message": "Validation failed",
  "data": null,
  "errors": {
    "amount": "Amount must be greater than zero."
  }
}
```

The actual `data` and `errors` fields depend on the endpoint and response type.

---

## Security

Security is an important part of Finora's backend architecture.

Current security mechanisms include:

- JWT-based authentication.
- Spring Security filter chain.
- Stateless session management.
- Protected application endpoints.
- User-scoped database queries.
- Request validation.
- Externalized sensitive configuration.
- Relational constraints for ownership integrity.

### JWT Configuration

JWT signing secrets are supplied through environment variables rather than committed to source control.

The application expects:

```properties
app.jwt.secret=${FINORA_JWT_SECRET}
```

Never commit real credentials, signing secrets, database passwords, or production tokens.

---

## Getting Started

Follow these instructions to run Finora locally.

### Prerequisites

Install the following:

- Java Development Kit 21
- MySQL
- Git
- Maven, or use the included Maven Wrapper

### 1. Clone the Repository

```bash
git clone https://github.com/NAVEENS-K/finora.git
```

Navigate into the project:

```bash
cd finora
```

### 2. Create the MySQL Database

Create a database in MySQL:

```sql
CREATE DATABASE finora;
```

Use a dedicated database user with appropriate permissions rather than a production administrator account.

### 3. Configure Environment Variables

Create a `.env` file in the project root.

```properties
DB_URL=jdbc:mysql://localhost:3306/finora
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
FINORA_JWT_SECRET=your_base64_encoded_jwt_secret
```

Generate a cryptographically secure Base64 secret appropriate for the application's HMAC signing algorithm. Keep the actual secret private.

The `.env` file is excluded from Git.

Refer to `.env.example` if available.

### 4. Run the Application

On Windows:

```bash
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8081
```

Flyway manages database migrations during application startup.

---

## Running Tests

Finora includes automated tests for authentication and uses Spring Boot's testing dependencies.

Run the test suite:

**Windows**

```bash
.\mvnw.cmd test
```

**Linux / macOS**

```bash
./mvnw test
```

The automated test suite is currently limited. Additional service, repository, and integration tests are planned.

---

## Open-Source Development

Finora is intended to evolve as an open-source backend engineering project.

The repository is being prepared to follow established open-source development and security practices.

### OpenSSF Best Practices

Finora aims to work toward the OpenSSF Best Practices Badge.

Assessment:

[https://www.bestpractices.dev/](https://www.bestpractices.dev/)

Badge status: Not yet claimed.

The project will publish a badge only after it has completed the relevant assessment and earned the corresponding level.

### OpenSSF Scorecard

OpenSSF Scorecard can be used to evaluate repository security practices, including:

- Branch protection.
- Dependency management.
- Code review practices.
- Security policy.
- Automated security checks.
- Repository configuration.

Project:

[https://github.com/ossf/scorecard](https://github.com/ossf/scorecard)

### GitHub Community Standards

The repository is intended to adopt the following community documents:

- `CONTRIBUTING.md` — Contribution guidelines.
- `CODE_OF_CONDUCT.md` — Community expectations.
- `SECURITY.md` — Security vulnerability reporting.
- `LICENSE` — Open-source licensing terms.

These documents should be added and maintained as part of the project's open-source readiness work.

---

## Development Roadmap

| Area                               | Status      |
| ---------------------------------- | ----------- |
| User registration and login        | Implemented |
| JWT authentication                 | Implemented |
| Global exception handling          | Implemented |
| Standardized API responses         | Implemented |
| Income management                  | Implemented |
| Expense management                 | Implemented |
| Category management                | Implemented |
| Income source management           | Implemented |
| Budget management                  | Implemented |
| Database integrity and ownership   | Implemented |
| Pagination, sorting, and filtering | Implemented |
| Dashboard calculations             | Implemented |
| Expanded automated testing         | Planned     |
| API documentation with OpenAPI     | Planned     |
| Open-source contribution documents | Planned     |
| OpenSSF Best Practices assessment  | Planned     |

Status reflects the current development stage and may change as the project evolves.

---

## Contributing

Contributions, suggestions, and bug reports are welcome as the repository's contribution guidelines are established.

Before contributing:

1. Check existing issues to avoid duplicate work.
2. Open an issue to discuss significant changes.
3. Follow the existing Java and Spring Boot project conventions.
4. Keep changes focused and maintainable.
5. Include relevant tests when contributing new functionality or fixing bugs.
6. Submit a pull request with a clear description of the changes.

Please review the repository's contribution and security policies when they are published.

---

## Security Vulnerabilities

Do not disclose security vulnerabilities through public issues.

Please use GitHub's private vulnerability reporting mechanism if enabled for this repository. A dedicated `SECURITY.md` will document the supported reporting process.

---

## License

Copyright 2026 Naveens K

Licensed under the Apache License, Version 2.0.
See the [LICENSE](LICENSE) file for details.
---

## Author

**Naveens K**

GitHub: [@NAVEENS-K](https://github.com/NAVEENS-K)

Project Repository: [Finora](https://github.com/NAVEENS-K/finora)

---

\<p align="center">   Built with Java and Spring Boot. \</p>

\<p align="center">   \<strong>Finora — Bringing structure to personal finance.\</strong> \</p>
