CREATE TABLE employees (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name  VARCHAR(50)    NOT NULL,
    last_name   VARCHAR(50)    NOT NULL,
    email       VARCHAR(120)   NOT NULL UNIQUE,
    department  VARCHAR(50)    NOT NULL,
    salary      NUMERIC(10, 2) NOT NULL CHECK (salary > 0),
    hire_date   DATE           NOT NULL
);
