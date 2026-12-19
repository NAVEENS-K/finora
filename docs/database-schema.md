# Finora – Database Schema

## 1. Overview

Finora uses MySQL as its relational database.

The database stores user accounts and their financial information, including expenses, income, categories, income sources, and monthly budgets.

Spring Data JPA and Hibernate handle persistence operations, while Flyway manages database schema migrations.

## 2. Core Entities

| Entity | Responsibility |
|---|---|
| User | Stores user account information. |
| Category | Stores expense categories belonging to users. |
| IncomeSource | Stores income sources belonging to users. |
| Expense | Stores individual expense records. |
| Income | Stores individual income records. |
| Budget | Stores monthly spending limits for categories. |

## 3. Entity Relationships

The conceptual relationships are:

- One User can have multiple Categories.
- One User can have multiple Income Sources.
- One User can have multiple Expenses.
- One User can have multiple Income records.
- One User can have multiple Budgets.
- One Category can be associated with multiple Expenses.
- One Income Source can be associated with multiple Income records.
- One Category can have multiple Budgets across different months and years.

## 4. Relationship Diagram

```mermaid
erDiagram
    USER ||--o{ CATEGORY : owns
    USER ||--o{ INCOME_SOURCE : owns
    USER ||--o{ EXPENSE : owns
    USER ||--o{ INCOME : owns
    USER ||--o{ BUDGET : owns

    CATEGORY ||--o{ EXPENSE : classifies
    CATEGORY ||--o{ BUDGET : receives
    INCOME_SOURCE ||--o{ INCOME : identifies

    USER {
        bigint id PK
    }

    CATEGORY {
        bigint id PK
        bigint user_id FK
    }

    INCOME_SOURCE {
        bigint id PK
        bigint user_id FK
    }

    EXPENSE {
        bigint id PK
        bigint user_id FK
        bigint category_id FK
    }

    INCOME {
        bigint id PK
        bigint user_id FK
        bigint income_source_id FK
    }

    BUDGET {
        bigint id PK
        bigint user_id FK
        bigint category_id FK
        int month
        int year
    }
```

*Note: This is a conceptual relationship diagram. Verify table and column names against the actual Flyway migration before treating it as the exact physical schema.*

## 5. Data Ownership and Integrity

Finora uses user-specific relationships to protect financial data.

Important database relationships include:

- Expenses reference categories belonging to the same user.
- Incomes reference income sources belonging to the same user.
- Budgets reference categories belonging to the same user.

Composite foreign keys enforce these ownership relationships at the database level.

This provides an additional integrity layer beyond application-level authorization.

## 6. Database Constraints

The database uses relational constraints to maintain consistency.

Examples include:

- Primary keys for entity identification.
- Foreign keys for relationships.
- Composite foreign keys for ownership integrity.
- Unique constraints where required.
- Non-null constraints for mandatory fields.

## 7. Schema Migration Strategy

Finora uses Flyway for database version control.

Migration scripts are stored under:

```text
src/main/resources/db/migration/
```

Hibernate is configured with:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

This allows Hibernate to validate the entity mappings against the database schema without automatically changing the schema.

## 8. Data Access Strategy

Repository methods and service-layer operations use user identifiers when accessing protected financial records.

This helps prevent users from retrieving or modifying records owned by other users.

## 9. Design Goals

The database design emphasizes:

- Referential integrity.
- User data isolation.
- Consistent financial records.
- Clear entity relationships.
- Maintainable schema evolution.
- Reliable persistence operations.

---

**Project:** Finora  
**Repository:** https://github.com/NAVEENS-K/finora