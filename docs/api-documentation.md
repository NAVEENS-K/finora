# Finora – API Documentation

## 1. Overview

Finora provides RESTful APIs for managing personal financial information.

The API supports user authentication, expense management, income management, budget management, and financial dashboard calculations.

**Base URL**

```text
http://localhost:8081/api/v1
```

## 2. Authentication

Finora uses JWT-based authentication.

Authentication endpoints are publicly accessible. Protected endpoints require a valid JWT.

### Register User

**Endpoint:** `POST /auth/register`

Registers a new user account.

### Login User

**Endpoint:** `POST /auth/login`

Authenticates an existing user and provides a JWT.

For protected endpoints, include the token in the request header:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

## 3. Expense APIs

Base path: `/expenses`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/expenses` | Create an expense |
| GET | `/expenses` | Retrieve expenses |
| GET | `/expenses/{id}` | Retrieve an expense by ID |
| PUT | `/expenses/{id}` | Update an expense |
| DELETE | `/expenses/{id}` | Delete an expense |

### Expense Filtering

The expense listing endpoint supports:

| Parameter | Description |
|---|---|
| `startDate` | Filter expenses from a date |
| `endDate` | Filter expenses until a date |
| `categoryId` | Filter by category |
| `page` | Page number |
| `size` | Number of records per page |
| `sort` | Sorting field and direction |

Example:

```http
GET /expenses?startDate=2026-01-01&endDate=2026-01-31&page=0&size=10
```

## 4. Income APIs

Base path: `/incomes`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/incomes` | Create income |
| GET | `/incomes` | Retrieve incomes |
| GET | `/incomes/{id}` | Retrieve income by ID |
| PUT | `/incomes/{id}` | Update income |
| DELETE | `/incomes/{id}` | Delete income |

### Income Filtering

| Parameter | Description |
|---|---|
| `startDate` | Filter income from a date |
| `endDate` | Filter income until a date |
| `incomeSourceId` | Filter by income source |
| `page` | Page number |
| `size` | Number of records per page |
| `sort` | Sorting field and direction |

Example:

```http
GET /incomes?startDate=2026-01-01&endDate=2026-01-31&page=0&size=10
```

## 5. Budget APIs

Base path: `/budgets`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/budgets` | Create a budget |
| GET | `/budgets` | Retrieve budgets |
| GET | `/budgets/{id}` | Retrieve budget by ID |
| PUT | `/budgets/{id}` | Update a budget |
| DELETE | `/budgets/{id}` | Delete a budget |

### Budget Filtering

| Parameter | Description |
|---|---|
| `year` | Filter by year |
| `month` | Filter by month |
| `categoryId` | Filter by category |
| `page` | Page number |
| `size` | Number of records per page |
| `sort` | Sorting field and direction |

Example:

```http
GET /budgets?year=2026&month=12&page=0&size=10
```

## 6. Dashboard API

### Retrieve Monthly Dashboard

**Endpoint:** `GET /dashboard`

Calculates financial summaries for a selected month and year.

Required parameters:

| Parameter | Description |
|---|---|
| `month` | Month number (1–12) |
| `year` | Calendar year |

Example:

```http
GET /dashboard?month=12&year=2026
```

The dashboard provides financial summaries such as:

- Total income.
- Total expenses.
- Savings.
- Savings rate.
- Total budget.
- Total budget spent.
- Remaining budget.
- Category-wise spending summary.

## 7. Pagination and Sorting

List endpoints support pagination and sorting.

Example:

```http
GET /expenses?page=0&size=10&sort=expenseDate,desc
```

The maximum permitted page size is 50.

Available sorting fields depend on the endpoint.

## 8. Standard API Response

Finora uses a common response structure.

### Successful Response

```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {},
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
    "amount": "Amount must be greater than zero"
  }
}
```

Actual messages and data structures depend on the endpoint and error condition.

## 9. Security

- Authentication is required for protected endpoints.
- JWT tokens are sent using the Authorization header.
- Financial records are scoped to the authenticated user.
- Users cannot access financial records belonging to other users.

## 10. API Versioning

All API endpoints use the `/api/v1` prefix.

This provides a versioning boundary for future API changes.

---

**Project:** Finora  
**Repository:** https://github.com/NAVEENS-K/finora