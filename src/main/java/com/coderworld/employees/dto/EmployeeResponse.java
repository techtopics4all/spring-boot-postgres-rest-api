package com.coderworld.employees.dto;

import com.coderworld.employees.model.Employee;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(Long id, String firstName, String lastName, String email,
                               String department, BigDecimal salary, LocalDate hireDate) {

    public static EmployeeResponse from(Employee e) {
        return new EmployeeResponse(e.getId(), e.getFirstName(), e.getLastName(),
                e.getEmail(), e.getDepartment(), e.getSalary(), e.getHireDate());
    }
}
