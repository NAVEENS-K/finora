# Finora — Personal Finance Management API

<p align="center">
  <strong>A secure, user-scoped personal finance management backend built with Java and Spring Boot.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.5.15-6DB33F?logo=springboot" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql" alt="MySQL">
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven" alt="Maven">
  <img src="https://img.shields.io/badge/API-REST-blue" alt="REST API">
  <img src="https://img.shields.io/badge/Authentication-JWT-black" alt="JWT">
</p>

---

## Overview

Finora is a personal finance management backend designed to help users manage their financial activities through a structured REST API.

It provides functionality for tracking income and expenses, organizing financial categories, managing monthly budgets, and retrieving financial summaries through a dashboard.

The application follows a layered architecture using Spring Boot, Spring Data JPA, Spring Security, and MySQL. It uses JWT-based authentication and user-scoped data access to ensure that authenticated users can access only their own financial records.

Finora focuses on backend engineering fundamentals, database integrity, secure API design, and maintainable application architecture.

## Features

### Authentication and Security

- User registration and login.
- JWT-based authentication.
- Stateless authentication using Spring Security.
- Protected API endpoints.
- BCrypt password hashing.
- User-scoped data access.

### Income Management

- Create, retrieve, update, and delete income records.
- Associate income records with income sources.
- Filter income by date range and income source.
- Paginated and sortable income retrieval.

### Expense Management

- Create, retrieve, update, and delete expense records.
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
- Retrieve, update, and delete budget records.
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

| Technology | Purpose |
|---|---|
| Java 21 | Primary programming language |
| Spring Boot 3.5.15 | Backend application framework |
| Spring Web | REST API development |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database access and persistence |
| Hibernate | ORM |
| MySQL | Relational database |
| Flyway | Database schema migrations |
| JJWT 0.12.6 | JWT generation and validation |
| Jakarta Validation | Request validation |
| Lombok | Boilerplate reduction |
| Maven | Dependency and build management |
| Spring Boot Starter Test | Automated testing dependencies |

## Architecture

Finora follows a layered backend architecture that separates HTTP handling, business logic, persistence, and security responsibilities.

### Request Flow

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
              REST Controller
                   |
                   v
                Service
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
finora/
│
├── .github/
│
├── docs/
│   ├── architecture.md
│   ├── database-schema.md
│   ├── api-documentation.md
│   └── setup-and-configuration.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/naveens/finora/
│   │   │       ├── auth/
│   │   │       ├── user/
│   │   │       ├── category/
│   │   │       ├── income/
│   │   │       ├── incomeSource/
│   │   │       ├── expense/
│   │   │       ├── budget/
│   │   │       ├── dashboard/
│   │   │       ├── common/
│   │   │       ├── config/
│   │   │       └── exception/
│   │   │
│   │   └── resources/
│   │       ├── db/
│   │       │   └── migration/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── .env.example
├── .gitignore
├── CHANGELOG.md
├── CODE_OF_CONDUCT.md
├── CONTRIBUTING.md
├── LICENSE
├── README.md
├── SECURITY.md
├── mvnw
├── mvnw.cmd
└── pom.xml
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

Conceptually:

- A user owns their categories, income sources, income records, expenses, and budgets.
- Income records reference income sources.
- Expense records reference categories.
- Budgets reference categories.
- User ownership is enforced through application-level checks and relational database constraints.

For a detailed explanation, see [Database Schema](docs/database-schema.md).

### Database Migrations

Finora uses Flyway to manage database schema changes.

Hibernate is configured with:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

This allows Hibernate to validate the database schema without automatically generating or modifying it.

---

## API Documentation

All application endpoints use the `/api/v1` prefix.

### Authentication

| Method | Endpoint | Description | Authentication |
|---|---|---|---|
| POST | `/api/v1/auth/register` | Register a user | Public |
| POST | `/api/v1/auth/login` | Authenticate a user | Public |

### Categories

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/categories` | Create a category |
| GET | `/api/v1/categories` | Retrieve categories |
| GET | `/api/v1/categories/{id}` | Retrieve a category |
| PUT | `/api/v1/categories/{id}` | Update a category |
| DELETE | `/api/v1/categories/{id}` | Delete a category |

### Income Sources

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/income_sources` | Create an income source |
| GET | `/api/v1/income_sources` | Retrieve income sources |
| GET | `/api/v1/income_sources/{id}` | Retrieve an income source |
| PUT | `/api/v1/income_sources/{id}` | Update an income source |
| DELETE | `/api/v1/income_sources/{id}` | Delete an income source |

### Expenses

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/expenses` | Create an expense |
| GET | `/api/v1/expenses` | Retrieve expenses |
| GET | `/api/v1/expenses/{id}` | Retrieve an expense |
| PUT | `/api/v1/expenses/{id}` | Update an expense |
| DELETE | `/api/v1/expenses/{id}` | Delete an expense |

Supported filters:
- `startDate`
- `endDate`
- `categoryId`

### Income

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/incomes` | Create income |
| GET | `/api/v1/incomes` | Retrieve income records |
| GET | `/api/v1/incomes/{id}` | Retrieve an income record |
| PUT | `/api/v1/incomes/{id}` | Update an income record |
| DELETE | `/api/v1/incomes/{id}` | Delete an income record |

Supported filters:
- `startDate`
- `endDate`
- `incomeSourceId`

### Budgets

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/budgets` | Create a budget |
| GET | `/api/v1/budgets` | Retrieve budgets |
| GET | `/api/v1/budgets/{id}` | Retrieve a budget |
| PUT | `/api/v1/budgets/{id}` | Update a budget |
| DELETE | `/api/v1/budgets/{id}` | Delete a budget |

Supported filters:
- `year`
- `month`
- `categoryId`

### Dashboard

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/dashboard?month={month}&year={year}` | Retrieve monthly financial summary |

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

| Parameter | Description |
|---|---|
| `page` | Zero-based page number |
| `size` | Number of records per page |
| `sort` | Property and sort direction |

The application applies pagination limits and validates permitted sorting fields.

For detailed endpoint documentation, see [API Documentation](docs/api-documentation.md).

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

Implemented security mechanisms include:

- JWT-based authentication.
- Spring Security filter chain.
- Stateless session management.
- BCrypt password hashing.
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

For vulnerability reporting instructions, see [SECURITY.md](SECURITY.md).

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

Create your local `.env` file by copying the example file provided in the repository.

**Windows PowerShell:**

```powershell
Copy-Item .env.example .env
```

**Linux / macOS:**

```bash
cp .env.example .env
```

Open `.env` and configure your database credentials and JWT secret:

```properties
DB_URL=jdbc:mysql://localhost:3306/finora
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
FINORA_JWT_SECRET=your_base64_encoded_jwt_secret
```

Generate a cryptographically secure Base64 secret appropriate for the application's HMAC signing algorithm. Keep the actual secret private.

The `.env` file is excluded from Git. Never commit it or share its contents publicly.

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

For more configuration details, see [Setup and Configuration](docs/setup-and-configuration.md).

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

## Technical Documentation

Detailed project documentation is available in the `docs/` directory.

| Document | Description |
|---|---|
| [Architecture](docs/architecture.md) | Application layers, request flow, and design |
| [Database Schema](docs/database-schema.md) | Entities, relationships, and data integrity |
| [API Documentation](docs/api-documentation.md) | REST endpoints, filtering, and responses |
| [Setup and Configuration](docs/setup-and-configuration.md) | Local installation and environment configuration |

---

## Open-Source Development

Finora is maintained as an open-source backend engineering project.

The repository includes documentation to support project usage, contribution, and responsible security reporting.

### Repository Guidelines

- [CONTRIBUTING.md](CONTRIBUTING.md) — Contribution guidelines.
- [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) — Community expectations.
- [SECURITY.md](SECURITY.md) — Security vulnerability reporting.
- [LICENSE](LICENSE) — Open-source licensing terms.
- [CHANGELOG.md](CHANGELOG.md) — Project change history.

### OpenSSF Best Practices

Finora aims to work toward the OpenSSF Best Practices Badge.

Assessment website:

https://www.bestpractices.dev/

**Badge status:** Not yet claimed.

The project will display a badge only after completing the relevant assessment and earning the corresponding level.

### OpenSSF Scorecard

OpenSSF Scorecard can be used to evaluate repository security practices, including:

- Branch protection.
- Dependency management.
- Code review practices.
- Security policy.
- Automated security checks.
- Repository configuration.

Project:

https://github.com/ossf/scorecard

---

## Development Roadmap

| Area | Status |
|---|---|
| User registration and login | Implemented |
| JWT authentication | Implemented |
| Global exception handling | Implemented |
| Standardized API responses | Implemented |
| Income management | Implemented |
| Expense management | Implemented |
| Category management | Implemented |
| Income source management | Implemented |
| Budget management | Implemented |
| Database integrity and ownership | Implemented |
| Pagination, sorting, and filtering | Implemented |
| Dashboard calculations | Implemented |
| Project documentation | Added |
| Expanded automated testing | Planned |
| API documentation with OpenAPI | Planned |
| GitHub Actions CI workflow | Planned |
| Dependabot configuration | Planned |
| OpenSSF Best Practices assessment | Planned |
| OpenSSF Scorecard integration | Planned |

Status reflects the current development stage and may change as the project evolves.

---

## Contributing

Contributions, suggestions, and bug reports are welcome.

Before contributing:

1. Check existing issues to avoid duplicate work.
2. Open an issue to discuss significant changes.
3. Follow the existing Java and Spring Boot project conventions.
4. Keep changes focused and maintainable.
5. Include relevant tests when contributing new functionality or fixing bugs.
6. Submit a pull request with a clear description of the changes.

Please read [CONTRIBUTING.md](CONTRIBUTING.md) and follow the project's [Code of Conduct](CODE_OF_CONDUCT.md).

---

## License

Copyright 2026 Naveens K

Finora is licensed under the Apache License, Version 2.0.

See the [LICENSE](LICENSE) file for the complete license terms.

---

## Author

**Naveens K**

GitHub: [@NAVEENS-K](https://github.com/NAVEENS-K)

Project Repository: [Finora](https://github.com/NAVEENS-K/finora)

---

<p align="center">
  Built with Java and Spring Boot.
</p>

<p align="center">
  <strong>Finora — Bringing structure to personal finance.</strong>
</p>