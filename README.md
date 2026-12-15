cat > README.md <<'EOF'
# DevConnect API

A Spring Boot REST API for managing developers, their skills, and projects they own or join.

## Tech Stack

- Java 17
- Spring Boot 4.1.2
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- JUnit 5, MockMvc and H2 for automated tests

## Prerequisites

- Java 17 or later
- PostgreSQL
- Git

## Database Setup

Create a PostgreSQL database and user:

```sql
CREATE ROLE devconnect_b WITH LOGIN PASSWORD 'your_password';
CREATE DATABASE devconnectb OWNER devconnect_b;