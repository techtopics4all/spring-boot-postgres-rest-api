# Prompts used in the video

These are the exact prompts shown on screen. After each one, we read the AI's code line by line and ran it. Four of its first answers had real bugs, which the video shows and fixes.

## 1. For the migration (S07: Configuration, the first migration and the first run)

```text
Write a Flyway migration for PostgreSQL that creates an employees table: id, first name, last name, email, department, salary and hire date. Email must be unique, salary must be positive and stored exactly, and every column is required. Name the file for Flyway.
```

## 2. For the entity (S08: The entity: Employee)

```text
Write a JPA entity called Employee for the employees table in this migration: [paste V1__create_employees.sql]. Use the jakarta.persistence annotations, a protected no-argument constructor, a constructor for the required fields, getters, and an update method instead of setters.
```

## 3. For the dtos (S10: DTOs and validation)

```text
Write two Java records for the employee API: EmployeeRequest, with Jakarta validation annotations that match the employees table, and EmployeeResponse, with a static from(Employee) method. Don't include the id in the request.
```

## 4. For the service (S11: The service layer)

```text
Write a Spring @Service called EmployeeService that uses EmployeeRepository. Methods: findAll(department), findById, create, update and delete. Take EmployeeRequest in and return EmployeeResponse. Use constructor injection and @Transactional.
```

## 5. For the controller (S12: The controller)

```text
Write a Spring @RestController for /api/employees that uses EmployeeService. GET list with an optional department filter, GET by id, POST that returns 201 Created with a Location header, PUT, and DELETE that returns 204. Validate request bodies with @Valid.
```

## 6. To fix the service (S14: Fixing the service: custom exceptions)

```text
Review EmployeeService. findById and update call Optional.get(), delete uses deleteById, and emails are saved as typed. Throw EmployeeNotFoundException when an id doesn't exist, store emails in lower case, and throw DuplicateEmailException when the email is already used. Show me only what changes.
```

## 7. For the error handler (S15: One place for errors: @RestControllerAdvice)

```text
Write a @RestControllerAdvice called GlobalExceptionHandler that returns Spring ProblemDetail responses: 404 for EmployeeNotFoundException, 409 for DuplicateEmailException and for DataIntegrityViolationException, and 400 for MethodArgumentNotValidException, with a map of field name to error message.
```

## 8. For service tests (S17: Unit testing the service)

```text
Write JUnit 5 tests for EmployeeService with Mockito. Mock EmployeeRepository. Test that create stores the email in lower case, that create rejects a duplicate email without saving, and that findById throws EmployeeNotFoundException for a missing id.
```
