
-- ==========================================
-- FINORA: INITIAL DATABASE SCHEMA
-- Migration: V1
-- ==========================================

CREATE TABLE users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    currency ENUM('AED', 'EUR', 'GBP', 'INR', 'USD') NOT NULL,
    email VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,

    PRIMARY KEY (id),
    UNIQUE KEY uk_users_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


CREATE TABLE categories (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    description VARCHAR(255) DEFAULT NULL,
    name VARCHAR(100) NOT NULL,
    user_id BIGINT NOT NULL,

    PRIMARY KEY (id),

    UNIQUE KEY uk_categories_id_user (id, user_id),
    UNIQUE KEY uk_category_user_name (user_id, name),

    CONSTRAINT fk_categories_user
        FOREIGN KEY (user_id)
        REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


CREATE TABLE income_sources (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    description VARCHAR(255) DEFAULT NULL,
    name VARCHAR(100) NOT NULL,
    user_id BIGINT NOT NULL,

    PRIMARY KEY (id),

    UNIQUE KEY uk_income_sources_id_user (id, user_id),
    UNIQUE KEY uk_income_source_user_name (user_id, name),

    CONSTRAINT fk_income_sources_user
        FOREIGN KEY (user_id)
        REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


CREATE TABLE incomes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    description VARCHAR(255) DEFAULT NULL,
    received_date DATE NOT NULL,
    income_source_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,

    PRIMARY KEY (id),

    CONSTRAINT fk_incomes_user
        FOREIGN KEY (user_id)
        REFERENCES users (id),

    CONSTRAINT fk_income_source_user
        FOREIGN KEY (income_source_id, user_id)
        REFERENCES income_sources (id, user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


CREATE TABLE expenses (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    description VARCHAR(255) DEFAULT NULL,
    expense_date DATE NOT NULL,
    category_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,

    PRIMARY KEY (id),

    CONSTRAINT fk_expenses_user
        FOREIGN KEY (user_id)
        REFERENCES users (id),

    CONSTRAINT fk_expense_category_user
        FOREIGN KEY (category_id, user_id)
        REFERENCES categories (id, user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


CREATE TABLE budgets (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    month INT NOT NULL,
    year INT NOT NULL,
    category_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,

    PRIMARY KEY (id),

    UNIQUE KEY uk_budget_user_category_period
        (user_id, category_id, month, year),

    CONSTRAINT fk_budgets_user
        FOREIGN KEY (user_id)
        REFERENCES users (id),

    CONSTRAINT fk_budget_category_user
        FOREIGN KEY (category_id, user_id)
        REFERENCES categories (id, user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
