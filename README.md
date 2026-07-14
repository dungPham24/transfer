# myapp

Spring Boot 3 / Java 17 sample project built with **Hexagonal Architecture**
(Ports & Adapters), PostgreSQL, Flyway migrations, OpenAPI/Swagger docs, and
a full test suite (JUnit 5 + Mockito + Testcontainers).

The sample domain is a simple **Task** (to-do item) CRUD, meant to be
replaced/extended with your real domain.

## Architecture

```
domain/               <- Core business logic. No framework dependencies.
  model/               Task, TaskStatus
  exception/           TaskNotFoundException

application/          <- Use cases orchestrating the domain.
  port/in/             Inbound ports (TaskUseCase) — what the app can do
  port/out/            Outbound ports (TaskRepositoryPort) — what the app needs
  service/             TaskService implements TaskUseCase

infrastructure/       <- Adapters. Framework-specific code lives here only.
  web/                 REST controller, DTOs, exception handler
  persistence/         JPA entity, Spring Data repo, persistence adapter
  config/              OpenAPI config
```

Dependency rule: `infrastructure` depends on `application`, which depends on
`domain`. Nothing in `domain` or `application` imports Spring/JPA/web classes.

## Requirements

- Java 17+
- Maven 3.9+ (or use `./mvnw` if you add the wrapper)
- Docker + Docker Compose (for running Postgres / the full stack)

## Running locally with Docker Compose

```bash
docker compose up --build
```

This starts Postgres on `5432` and the app on `8080`.

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- Health check: http://localhost:8080/actuator/health

## Running locally without Docker

1. Start a Postgres instance matching `application.yml` (db `myapp`, user/password `myapp`).
2. `mvn spring-boot:run`

## Running tests

```bash
mvn test
```

Unit tests use Mockito and don't need Docker. The integration test
(`TaskControllerIntegrationTest`) uses Testcontainers and needs a running
Docker daemon — it spins up a real Postgres container, runs Flyway
migrations against it, and exercises the REST API end-to-end.

## Sample API usage

```bash
# Create a task
curl -X POST http://localhost:8080/api/v1/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Write docs","description":"Document the API"}'

# List tasks
curl http://localhost:8080/api/v1/tasks

# Change status
curl -X PATCH http://localhost:8080/api/v1/tasks/{id}/status \
  -H "Content-Type: application/json" \
  -d '{"status":"DONE"}'
```

## Extending with your own domain

1. Add a new package under `domain/model` for your entity — keep it framework-free.
2. Define inbound (`port/in`) and outbound (`port/out`) interfaces in `application`.
3. Implement the use case in `application/service`.
4. Add a JPA entity + Spring Data repo + adapter under `infrastructure/persistence`.
5. Add a controller + DTOs under `infrastructure/web`.
6. Add a Flyway migration `V2__...sql` for the new table.
7. Write a Mockito unit test for the service and a Testcontainers integration test for the controller.
