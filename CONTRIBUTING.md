# Contributing to Finora

Thank you for your interest in contributing to Finora!

Contributions, bug reports, feature suggestions, and documentation improvements are welcome.

## Getting Started

1. Fork the repository.
2. Clone your fork:

   ```bash
   git clone https://github.com/YOUR_USERNAME/finora.git
   ```

3. Navigate to the project directory:

   ```bash
   cd finora
   ```

4. Configure the required environment variables using the project's `.env.example` file.
5. Make sure Java 21 and MySQL are installed.
6. Build and run the application using the Maven wrapper:

   ```bash
   ./mvnw clean install
   ```

   On Windows:

   ```bash
   .\mvnw.cmd clean install
   ```

## How to Contribute

1. Check existing GitHub Issues before starting work.
2. Create a branch for your changes:

   ```bash
   git checkout -b feature/your-feature-name
   ```

3. Make focused changes that address one issue at a time.
4. Follow the existing project structure and coding conventions.
5. Run the available tests:

   ```bash
   .\mvnw.cmd test
   ```

6. Commit your changes with a descriptive commit message.
7. Push your branch and open a Pull Request.

## Commit Message Guidelines

Use clear and descriptive commit messages.

Examples:

- `feat: add transaction filtering`
- `fix: resolve budget calculation issue`
- `docs: update API documentation`
- `refactor: improve expense service`
- `test: add authentication tests`

## Pull Request Guidelines

Before submitting a Pull Request:

- Explain what the changes accomplish.
- Describe the problem being addressed.
- Include relevant screenshots or API examples when useful.
- Ensure the application builds successfully.
- Ensure available tests pass.
- Avoid committing secrets, `.env` files, or generated build files.

## Code Guidelines

- Follow Java naming conventions.
- Keep controllers, services, and repositories focused on their responsibilities.
- Prefer meaningful variable and method names.
- Validate incoming request data.
- Handle exceptions consistently.
- Preserve user-specific data access restrictions.
- Avoid introducing unnecessary dependencies.

## Reporting Bugs

Report bugs through GitHub Issues.

Include:
- A clear description of the problem.
- Steps to reproduce it.
- Expected and actual behavior.
- Relevant error messages or logs.

For security vulnerabilities, follow the instructions in [SECURITY.md](SECURITY.md).

## Code of Conduct

By participating in this project, you agree to follow the guidelines in [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md).

Thank you for helping improve Finora!