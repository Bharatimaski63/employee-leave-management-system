Employee Leave Management System API

# Introduction

The Employee Leave Management System is a Java Spring Boot REST API developed to simplify and manage employee leave applications.

It allows employees to register, log in using HTTP Basic authentication, apply for leave, and view their personal leave history. Administrators can review leave requests and approve or reject them.

# Objectives

- Simplify the employee leave application process.
- Provide secure employee authentication.
- Allow employees to view their leave history.
- Allow administrators to manage leave requests.
- Store leave information in a database.

# Technologies Used

- Java 17
- Spring Boot 3.2.4
- Spring Web
- Spring Data JPA
- Spring Security
- Bean Validation
- PostgreSQL
- H2 Database
- Maven
- GitHub

# Features

1. Employee registration.
2. HTTP Basic authentication.
3. Employee and administrator roles.
4. Apply for leave.
5. View personal leave history.
6. Admin can view all leave requests.
7. Admin can approve or reject leave requests.
8. Input validation.
9. Password encryption.
10. Database integration.

# API Endpoints

Method| Endpoint| Description
POST| "/api/employees/register"| Register an employee
POST| "/api/leaves"| Apply for leave
GET| "/api/leaves/my"| View personal leave history
GET| "/api/admin/leaves"| View all leave requests
PUT| "/api/admin/leaves/{id}/approve"| Approve a leave request
PUT| "/api/admin/leaves/{id}/reject"| Reject a leave request

# Database

The project uses PostgreSQL for persistent database storage and an in-memory H2 database for local practice.

# How to Run Locally

1. Install Java 17 or later.
2. Install Maven.
3. Download or clone this repository.
4. Open the project folder in a terminal.
5. Run the command:

"mvn spring-boot:run"

# Project Structure

- "config" – Security configuration.
- "controller" – REST API controllers.
- "dto" – Data transfer objects.
- "entity" – Database entities.
- "repository" – Database operations.
- "service" – Business logic.
- "resources" – Application configuration.

# Security

The application uses Spring Security and HTTP Basic authentication. Employee passwords are encrypted before being stored.

Admin credentials should be configured using environment variables. Never publish passwords or database credentials in GitHub.

# Future Enhancements

- Token-based authentication.
- Improved account security.
- Audit logging.
- Pagination.
- Additional automated tests.
- Improved user interface.

# Conclusion

The Employee Leave Management System API provides a simple and structured solution for managing employee leave requests. This project helped develop practical knowledge of Java, Spring Boot, REST APIs, database integration, and application security.

# Project Status

Educational internship project – development and testing.
