# Security Policy

## Supported Versions

Security updates are provided for the latest version of Finora.

| Version | Supported |
|---|---|
| Latest (`master`) | Yes |
| Older versions | No |

## Reporting a Vulnerability

If you discover a security vulnerability in Finora, please report it responsibly.

**Do not disclose security vulnerabilities publicly through GitHub Issues, Pull Requests, or Discussions.**

Use GitHub's Private Vulnerability Reporting feature:

1. Open the [Finora repository](https://github.com/NAVEENS-K/finora).
2. Navigate to the **Security** tab.
3. Select **Report a vulnerability**.
4. Submit your report privately.

Reports submitted through this process are visible only to authorized repository maintainers.

### Information to Include

When reporting a vulnerability, include:

- A clear description of the vulnerability.
- Steps to reproduce the issue.
- Potential security impact.
- Relevant logs or screenshots, if applicable.
- Suggested fixes, if available.

Please do not include real user passwords, JWT secrets, access tokens, or other sensitive personal information in vulnerability reports.

## Response Process

The project maintainer will:

1. Review the submitted vulnerability report.
2. Attempt to reproduce and assess the issue.
3. Determine its severity and potential impact.
4. Develop an appropriate fix.
5. Release an update after the issue is resolved.

The reporter will be kept informed of relevant progress when possible.

## Security Best Practices

Finora incorporates the following security practices:

- JWT-based authentication.
- Password hashing rather than plaintext password storage.
- Environment variables for sensitive configuration.
- User-specific authorization and data access restrictions.
- Input validation.
- Database integrity constraints.

## Responsible Disclosure

Please allow the project maintainer reasonable time to investigate and address reported vulnerabilities before making technical details publicly available.

Thank you for helping keep Finora and its users secure.