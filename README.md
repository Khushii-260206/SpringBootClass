# DevConnect API

A Spring Boot REST API for managing developers, their skills, and the projects they own or join.

## Tech Stack

- Java 17
- Spring Boot 4.1.2
- Spring Data JPA and Hibernate
- PostgreSQL
- Maven
- JUnit 5, MockMvc and H2

## Prerequisites

- Java 17 or later
- PostgreSQL
- Git

## Database Setup

Create a PostgreSQL user and database:

```sql
CREATE ROLE devconnect_b WITH LOGIN PASSWORD 'your_password';
CREATE DATABASE devconnectb OWNER devconnect_b;
```

Configure the database using environment variables:

```bash
export DB_URL="jdbc:postgresql://localhost:5432/devconnectb"
export DB_USERNAME="devconnect_b"
export DB_PASSWORD="your_password"
```

Never commit your actual database password.

## Run the Application

macOS / Linux:

```bash
./mvnw spring-boot:run
```

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

http://localhost:8080

Health check:

```http
GET /health
```

## Run Tests

macOS / Linux:

```bash
./mvnw clean test
```

Windows:

```powershell
.\mvnw.cmd clean test
```

Automated tests use an in-memory H2 database.

## Architecture

```text
Controller -> Service -> Repository -> PostgreSQL
     |           |
  Request     Business logic,
  Response    validation and mapping
    DTOs
```

- Controllers handle HTTP requests and responses using DTOs.
- Services implement business logic and resolve relationships.
- Repositories use Spring Data JPA and custom queries.
- Mappers convert entities into response DTOs.
- IDs and timestamps are managed by the server.

## API Endpoints

### Developer APIs

Base path: `/api/v1/developers`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create developer |
| GET | `/` | List all developers |
| GET | `/{id}` | Get developer by ID |
| PUT | `/{id}` | Fully update developer |
| PATCH | `/{id}` | Partially update developer |
| GET | `/search?skill=Java` | Search developers by skill |
| GET | `/{id}/projects` | Get projects owned by or joined by developer |

Developer request fields:

- `name`
- `email`
- `phoneNumber`
- `bio`
- `city`
- `linkedInURL`
- `githubInURL`
- `yearsOfExperience`
- `skillIds`

### Project APIs

Base path: `/api/v1/projects`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create project |
| GET | `/` | List all projects |
| GET | `/{id}` | Get project by ID |
| PUT | `/{id}` | Fully update project |
| PATCH | `/{id}` | Partially update project |
| GET | `/search?skill=Java` | Search projects by developer skill |

Project creation fields:

- `title`
- `description`
- `status`
- `ownerId`

Project update fields:

- `title`
- `description`
- `status`

The project owner is preserved during updates.

## PUT and PATCH Behaviour

- PUT replaces all supported fields.
- PATCH updates only supplied, non-null fields.
- Missing or explicitly null PATCH fields remain unchanged.
- PATCH cannot clear a nullable field by sending null.
- Send `skillIds: []` in a developer PATCH request to remove all skills.
- IDs and creation timestamps cannot be changed through requests.

## Skills

Skills are associated with developers. There is currently no API endpoint for creating or managing skills.

Insert skills directly into PostgreSQL:

```sql
INSERT INTO skills (name, category)
VALUES
('Java', 'Language'),
('Spring', 'Framework'),
('React', 'Frontend');
```

Use the generated skill IDs in the developer `skillIds` field.

Developer skill search matches developer skills. Project skill search matches projects whose owner or at least one member has the requested skill.

## Error Handling

- `400 Bad Request`: Invalid request data.
- `404 Not Found`: Developer, project, owner or skill not found.
- `409 Conflict`: Duplicate developer email/phone or duplicate project title for the same owner.

## Verification

The following checks were manually performed against PostgreSQL:

- [x] Health endpoint returns HTTP 200.
- [x] List developers and projects.
- [x] Unknown developer and project IDs return HTTP 404.
- [x] Create developer and project.
- [x] Retrieve developer and project by ID.
- [x] Retrieve projects by developer ID.
- [x] Developer PUT and PATCH.
- [x] Project PUT and PATCH.
- [x] PATCH preserves fields not supplied.
- [x] Duplicate developer email returns HTTP 409.
- [x] Data persists after application restart.

Automated tests can be run using `./mvnw clean test`.

## Current Limitations

- No API endpoints currently exist for managing skills.
- No API endpoints currently exist for managing project members.
- Skills must currently be inserted directly into the database.
