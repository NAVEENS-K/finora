# Security Policy

## Supported Versions

Security updates are provided for the latest version of Finora.

| Version | Supported |
|---|---|
| Latest (`master`) | Yes |
| Older versions | No |

## Reporting a Vulnerability

If you discover a security vulnerability in Finora, please report it responsibly.

**Do not disclose vulnerabilities publicly through GitHub Issues.**

Instead, contact the project maintainer through GitHub:

- GitHub: https://github.com/NAVEENS-K

When reporting a vulnerability, include:

- A clear description of the vulnerability.
- Steps to reproduce the issue.
- Potential impact.
- Relevant logs or screenshots, if applicable.
- Any suggested fixes, if available.

## Response Process

The maintainer will:

1. Review the vulnerability report.
2. Attempt to reproduce and assess the issue.
3. Determine its severity and potential impact.
4. Work on an appropriate fix.
5. Release an update when the issue is resolved.

## Security Best Practices

Finora follows these security practices:

- JWT-based authentication.
- Password hashing rather than plaintext password storage.
- Environment variables for sensitive configuration.
- User-specific authorization and data access restrictions.
- Input validation.
- Database integrity constraints.

Please do not include passwords, JWT secrets, access tokens, or other sensitive information in public reports.