# Spring Boot + PostgreSQL: a production-style REST API

The code from the Coder World video **"Spring Boot + PostgreSQL | Build a Production-Style REST API"**.

An employee management API with Spring Boot 4.2.1, Java 21 and PostgreSQL 16:

- Controller, service and repository layers, with constructor injection
- A PostgreSQL table created by a Flyway migration, and `ddl-auto: validate`
- DTOs as Java records, with Jakarta Bean Validation
- Errors as Problem Details (RFC 9457): 400 with field errors, 404, 409
- Unit tests (JUnit 5 + Mockito) and web layer tests (`@WebMvcTest` + MockMvc)

## The endpoints

| Method | Path | What it does | Success |
|---|---|---|---|
| GET | `/api/employees` | List employees, optional `?department=` | 200 |
| GET | `/api/employees/{id}` | Get one employee | 200 |
| POST | `/api/employees` | Create an employee | 201 + `Location` |
| PUT | `/api/employees/{id}` | Update an employee | 200 |
| DELETE | `/api/employees/{id}` | Delete an employee | 204 |

## Run it

You need Java 21 or newer and PostgreSQL. Maven comes with the project (`./mvnw`).

1. Create the database user and database (as the `postgres` admin user):

   ```bash
   psql -h localhost -U postgres -c "CREATE USER employee_app WITH PASSWORD 'dev-password';"
   psql -h localhost -U postgres -c "CREATE DATABASE employees OWNER employee_app;"
   ```

2. Start the app. Flyway creates the table on the first run.

   ```bash
   export DB_PASSWORD=dev-password
   ./mvnw spring-boot:run
   ```

3. Send requests (the JSON files are in `requests/`):

   ```bash
   curl -si -X POST localhost:8080/api/employees -H "Content-Type: application/json" -d @requests/asha.json
   curl -s localhost:8080/api/employees
   curl -s 'localhost:8080/api/employees?department=engineering'
   curl -si localhost:8080/api/employees/99                      # 404
   curl -si -X POST localhost:8080/api/employees -H "Content-Type: application/json" -d @requests/invalid.json    # 400
   curl -si -X POST localhost:8080/api/employees -H "Content-Type: application/json" -d @requests/duplicate.json  # 409
   ```

4. Run the tests (no database needed):

   ```bash
   ./mvnw test
   ```

## Follow the video step by step

Each step in the video is one commit. Open the commit history on GitHub to see the code at any step:

| Commit | What it adds |
|---|---|
| Step 1 | Project setup, `application.yml`, Flyway migration `V1__create_employees.sql` |
| Step 2a | The AI's first entity, with `double salary`: the app refuses to start (schema validation) |
| Step 2 | Fixed entity with `BigDecimal salary` |
| Step 3 | Repository, DTOs, the AI's first service, and the controller. Has the real bugs from the video: `Optional.get()` gives 500, duplicate emails give 500, `deleteById` returns 204 for a missing employee |
| Step 4 | Custom exceptions, `GlobalExceptionHandler` with `ProblemDetail`, and the fixed service |
| Step 5 | Unit tests and MockMvc tests (the final code) |

To try a step locally, run `git log --oneline`, then `git checkout` the commit you want.

The prompts used in the video are in [PROMPTS.md](PROMPTS.md).

## Project layout

```
src/main/java/com/coderworld/employees/
  EmployeeApiApplication.java
  model/        Employee (JPA entity)
  repository/   EmployeeRepository (Spring Data JPA)
  dto/          EmployeeRequest, EmployeeResponse (records)
  service/      EmployeeService (business rules)
  controller/   EmployeeController (HTTP)
  exception/    EmployeeNotFoundException, DuplicateEmailException, GlobalExceptionHandler
src/main/resources/
  application.yml
  db/migration/V1__create_employees.sql
src/test/java/...  EmployeeServiceTest, EmployeeControllerTest
```

The password in `application.yml` comes from the `DB_PASSWORD` environment variable. Never commit real passwords.
