# Finora – Setup and Configuration

## 1. Prerequisites

Make sure the following tools are installed:

| Requirement | Version |
|---|---|
| Java JDK | 21 |
| MySQL | 8.0 or compatible |
| Maven | Maven Wrapper included |
| Git | Latest stable version |

An IDE such as IntelliJ IDEA or Eclipse is recommended.

## 2. Clone the Repository

Clone the Finora repository:

```bash
git clone https://github.com/NAVEENS-K/finora.git
```

Navigate to the project directory:

```bash
cd finora
```

## 3. Database Configuration

Install and start MySQL.

Create a database for Finora:

```sql
CREATE DATABASE finora;
```

Flyway manages the database schema through migration scripts when the application starts.

Ensure the configured MySQL account has the necessary database permissions.

## 4. Environment Variables

Finora uses environment variables to keep sensitive configuration outside the source code.

Create a `.env` file in the project root.

Example:

```properties
DB_URL=jdbc:mysql://localhost:3306/finora
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
FINORA_JWT_SECRET=your_base64_encoded_jwt_secret
```

Replace the example values with your local configuration.

**Important:**

- Never commit `.env` to Git.
- Do not share database credentials.
- Do not expose JWT secrets.
- Use `.env.example` as a template if provided by the repository.

## 5. JWT Secret Configuration

Finora uses a Base64-encoded secret for JWT signing.

Generate a cryptographically secure secret rather than using a predictable string.

The generated secret must satisfy the key-length requirements of the configured JWT signing algorithm.

Set the generated value in `FINORA_JWT_SECRET`.

## 6. Application Configuration

The main configuration file is:

```text
src/main/resources/application.properties
```

It reads the database credentials and JWT secret from environment variables.

Hibernate uses schema validation:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

Flyway is enabled for database migration management.

## 7. Build the Application

On Windows:

```bash
.\mvnw.cmd clean install
```

On Linux or macOS:

```bash
./mvnw clean install
```

## 8. Run the Application

On Windows:

```bash
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application is configured to run on:

```text
http://localhost:8081
```

## 9. Running Tests

Execute the available tests using:

```bash
.\mvnw.cmd test
```

On Linux or macOS:

```bash
./mvnw test
```

## 10. Troubleshooting

### Database Connection Failure

Check:

- MySQL is running.
- The database exists.
- Database credentials are correct.
- The JDBC URL is correct.

### Missing Environment Variables

Ensure all required environment variables are configured and available to the application.

### Flyway Migration Failure

Check:

- Database connectivity.
- Migration file names and locations.
- Migration SQL syntax.
- Database schema compatibility.

### JWT Configuration Failure

Verify that the JWT secret is Base64-encoded and meets the signing algorithm's key requirements.

---

**Project:** Finora  
**Repository:** https://github.com/NAVEENS-K/finora