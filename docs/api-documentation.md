# Finora — API Documentation

## 1. Overview

Finora provides REST APIs for managing personal financial information.

The API supports:
- User authentication
- Category management
- Income source management
- Expense management
- Income management
- Budget management
- Financial dashboard calculations

**Base URL**

```text
http://localhost:8081/api/v1
```

All request and response bodies use JSON unless otherwise specified.

## 2. Authentication

Finora uses JWT-based authentication.

Authentication endpoints are publicly accessible. All other application endpoints require authentication.

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/auth/register` | Register a new user | Public |
| POST | `/auth/login` | Authenticate a user | Public |

### Register User

**Request**

```http
POST /auth/register
Content-Type: application/json
```

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "currency": "INR"
}
```

Validation:
- Name is required and cannot exceed 100 characters.
- Email is required and must be valid.
- Email cannot exceed 255 characters.
- Password must contain between 8 and 255 characters.
- Currency is required.

Supported currencies: `INR`, `USD`, `EUR`, `GBP`, `AED`.

### Login User

**Request**

```http
POST /auth/login
Content-Type: application/json
```

```json
{
  "email": "john@example.com",
  "password": "password123"
}
```

### Login Response Data

```json
{
  "userId": 1,
  "email": "john@example.com",
  "name": "John Doe",
  "token": "JWT_TOKEN"
}
```

For protected endpoints, include the JWT in the request header:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

## 3. Category APIs

Base path: `/categories`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/categories` | Create a category |
| GET | `/categories` | Retrieve all categories |
| GET | `/categories/{id}` | Retrieve a category by ID |
| PUT | `/categories/{id}` | Update a category |
| DELETE | `/categories/{id}` | Delete a category |

### Create or Update Category

```json
{
  "name": "Food",
  "description": "Food and grocery expenses"
}
```

Validation:
- Name is required and cannot exceed 100 characters.
- Description cannot exceed 255 characters.

### Category Response Data

```json
{
  "id": 1,
  "name": "Food",
  "description": "Food and grocery expenses"
}
```

Category records belong to the authenticated user. Categories referenced by dependent records cannot be deleted.

## 4. Income Source APIs

Base path: `/income_sources`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/income_sources` | Create an income source |
| GET | `/income_sources` | Retrieve all income sources |
| GET | `/income_sources/{id}` | Retrieve an income source by ID |
| PUT | `/income_sources/{id}` | Update an income source |
| DELETE | `/income_sources/{id}` | Delete an income source |

### Create or Update Income Source

```json
{
  "name": "Salary",
  "description": "Monthly employment income"
}
```

Validation:
- Name is required and cannot exceed 100 characters.
- Description cannot exceed 255 characters.

### Income Source Response Data

```json
{
  "id": 1,
  "name": "Salary",
  "description": "Monthly employment income"
}
```

Income sources belong to the authenticated user. Income sources referenced by income records cannot be deleted.

## 5. Expense APIs

Base path: `/expenses`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/expenses` | Create an expense |
| GET | `/expenses` | Retrieve expenses |
| GET | `/expenses/{id}` | Retrieve an expense by ID |
| PUT | `/expenses/{id}` | Update an expense |
| DELETE | `/expenses/{id}` | Delete an expense |

### Create or Update Expense

```json
{
  "amount": 500.00,
  "description": "Grocery shopping",
  "expenseDate": "2026-12-19",
  "categoryId": 1
}
```

Validation:
- Amount is required and must be greater than zero.
- Description cannot exceed 255 characters.
- Expense date is required.
- Category ID is optional.

### Expense Response Data

```json
{
  "id": 1,
  "amount": 500.00,
  "description": "Grocery shopping",
  "expenseDate": "2026-12-19",
  "categoryId": 1,
  "categoryName": "Food"
}
```

### Expense Filtering

The expense listing endpoint supports:

| Parameter | Description |
|---|---|
| `startDate` | Filter expenses from a date |
| `endDate` | Filter expenses until a date |
| `categoryId` | Filter expenses by category |
| `page` | Zero-based page number |
| `size` | Number of records per page |
| `sort` | Sorting property and direction |

Example:

```http
GET /expenses?startDate=2026-12-01&endDate=2026-12-31&categoryId=1&page=0&size=10
```

Default pagination:
- Page: `0`
- Size: `10`
- Sort: `expenseDate,desc`

## 6. Income APIs

Base path: `/incomes`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/incomes` | Create income |
| GET | `/incomes` | Retrieve income records |
| GET | `/incomes/{id}` | Retrieve income by ID |
| PUT | `/incomes/{id}` | Update income |
| DELETE | `/incomes/{id}` | Delete income |

### Create or Update Income

```json
{
  "amount": 45000.00,
  "description": "Monthly salary",
  "receivedDate": "2026-12-01",
  "incomeSourceId": 1
}
```

Validation:
- Amount is required and must be greater than zero.
- Description cannot exceed 255 characters.
- Received date is required.
- Income source ID is required.

### Income Response Data

```json
{
  "id": 1,
  "amount": 45000.00,
  "description": "Monthly salary",
  "receivedDate": "2026-12-01",
  "incomeSourceId": 1,
  "incomeSourceName": "Salary"
}
```

### Income Filtering

| Parameter | Description |
|---|---|
| `startDate` | Filter income from a date |
| `endDate` | Filter income until a date |
| `incomeSourceId` | Filter by income source |
| `page` | Zero-based page number |
| `size` | Number of records per page |
| `sort` | Sorting property and direction |

Example:

```http
GET /incomes?startDate=2026-12-01&endDate=2026-12-31&incomeSourceId=1&page=0&size=10
```

Default pagination:
- Page: `0`
- Size: `10`
- Sort: `receivedDate,desc`

## 7. Budget APIs

Base path: `/budgets`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/budgets` | Create a budget |
| GET | `/budgets` | Retrieve budgets |
| GET | `/budgets/{id}` | Retrieve a budget by ID |
| PUT | `/budgets/{id}` | Update a budget |
| DELETE | `/budgets/{id}` | Delete a budget |

### Create or Update Budget

```json
{
  "amount": 10000.00,
  "month": 12,
  "year": 2026,
  "categoryId": 1
}
```

Validation:
- Amount is required and must be greater than zero.
- Month is required and must be between 1 and 12.
- Year is required and must be greater than zero.
- Category ID is required.

### Budget Response Data

```json
{
  "id": 1,
  "amount": 10000.00,
  "month": 12,
  "year": 2026,
  "categoryId": 1,
  "categoryName": "Food"
}
```

### Budget Filtering

| Parameter | Description |
|---|---|
| `year` | Filter by year |
| `month` | Filter by month |
| `categoryId` | Filter by category |
| `page` | Zero-based page number |
| `size` | Number of records per page |
| `sort` | Sorting property and direction |

Example:

```http
GET /budgets?year=2026&month=12&categoryId=1&page=0&size=10
```

Default pagination:
- Page: `0`
- Size: `10`
- Sort: `year,desc`

## 8. Dashboard API

### Retrieve Monthly Dashboard

**Endpoint:** `GET /dashboard`

Required query parameters:

| Parameter | Description |
|---|---|
| `month` | Month number, from 1 to 12 |
| `year` | Calendar year greater than zero |

Example:

```http
GET /dashboard?month=12&year=2026
```

### Dashboard Response Data

```json
{
  "month": 12,
  "year": 2026,
  "totalIncome": 45000.00,
  "totalExpense": 15000.00,
  "savings": 30000.00,
  "savingsRate": 66.67,
  "totalBudget": 20000.00,
  "totalBudgetSpent": 8000.00,
  "remainingBudget": 12000.00,
  "categoryExpenses": [
    {
      "categoryId": 1,
      "categoryName": "Food",
      "totalSpent": 8000.00,
      "budgetAmount": 10000.00,
      "remainingAmount": 2000.00,
      "budgetUsagePercentage": 80.00
    }
  ]
}
```

The dashboard provides:
- Total income
- Total expenses
- Savings
- Savings rate
- Total budget
- Total budget spent
- Remaining budget
- Category-wise spending summary

The values above are illustrative examples of the response structure.

## 9. Pagination and Sorting

Expense, income, and budget listing endpoints support pagination and sorting.

Example:

```http
GET /expenses?page=0&size=10&sort=expenseDate,desc
```

Pagination parameters:

| Parameter | Description |
|---|---|
| `page` | Zero-based page number |
| `size` | Number of records per page |
| `sort` | Property and sort direction |

The application applies pagination limits and validates permitted sorting fields.

Category and income-source listing endpoints return lists rather than paginated results.

## 10. Standard API Response

Finora uses a consistent response structure.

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

Actual messages and data structures depend on the endpoint and response type.

The request and response examples above show the `data` payload. The common API response wrapper surrounds that payload.

## 11. Security

- Authentication is required for protected endpoints.
- JWT tokens are sent through the Authorization header.
- Financial records are scoped to the authenticated user.
- Users cannot access records belonging to other users.
- Request validation is applied to incoming data.

## 12. API Versioning

All application endpoints use the `/api/v1` prefix.

This provides a versioning boundary for future API changes.

---

**Project:** Finora  
**Repository:** https://github.com/NAVEENS-K/finora