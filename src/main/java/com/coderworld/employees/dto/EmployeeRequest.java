package com.coderworld.employees.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank @Size(max = 50) String firstName,
        @NotBlank @Size(max = 50) String lastName,
        @NotBlank @Email @Size(max = 120) String email,
        @NotBlank @Size(max = 50) String department,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal salary,
        @NotNull @PastOrPresent LocalDate hireDate) {
}
