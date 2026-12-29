# Employee Leave Management System API

A Spring Boot REST API internship project with employee registration, HTTP Basic authentication, leave requests, personal leave history, admin review, validation, and PostgreSQL persistence.

## Technology
Java 17, Spring Boot 3.2.4, Spring Web, Spring Data JPA, Spring Security, Bean Validation, PostgreSQL.

## Run locally
1. Install Java 17+ and Maven.
2. Run `mvn spring-boot:run`.
3. By default it uses an in-memory H2 database for local practice.
4. Default local admin: `admin@example.com` / `ChangeThisAdmin123!`. Change this password before any shared deployment.

## API endpoints
- `POST /api/employees/register` (public)
- `POST /api/leaves` (authenticated employee)
- `GET /api/leaves/my` (authenticated employee's own history)
- `GET /api/admin/leaves` (admin only)
- `PUT /api/admin/leaves/{id}/approve?remark=...` (admin only)
- `PUT /api/admin/leaves/{id}/reject?remark=...` (admin only)

Use HTTP Basic authentication with the registered employee email and password. The admin account is created at startup from `ADMIN_EMAIL` and `ADMIN_PASSWORD`. The default admin login works only with the in-memory H2 database; with any other database, no admin is created unless both variables are set. Changing `ADMIN_PASSWORD` later does not change an existing account's password.

## Railway PostgreSQL
In the Railway application service, add variable references to the PostgreSQL service:
- `SPRING_DATASOURCE_URL` = `jdbc:postgresql://${{Postgres.PGHOST}}:${{Postgres.PGPORT}}/${{Postgres.PGDATABASE}}`
- `SPRING_DATASOURCE_USERNAME` = `${{Postgres.PGUSER}}`
- `SPRING_DATASOURCE_PASSWORD` = `${{Postgres.PGPASSWORD}}`
Replace `Postgres` in the references with the exact Railway PostgreSQL service name if it differs.
Also set `ADMIN_EMAIL` and a strong `ADMIN_PASSWORD`.
The application uses `${PORT:8080}` for Railway's assigned port.

## Notes
This is an educational starter API. Before production use, add HTTPS-only deployment, stronger account policies, audit logging, pagination, tests, and a proper token-based login flow. Do not publish credentials in GitHub.
