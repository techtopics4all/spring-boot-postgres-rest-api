package com.coderworld.employees.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.coderworld.employees.dto.EmployeeRequest;
import com.coderworld.employees.exception.DuplicateEmailException;
import com.coderworld.employees.exception.EmployeeNotFoundException;
import com.coderworld.employees.model.Employee;
import com.coderworld.employees.repository.EmployeeRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    EmployeeRepository repository;

    @InjectMocks
    EmployeeService service;

    EmployeeRequest request = new EmployeeRequest("Asha", "Rao", "Asha.Rao@Example.com",
            "Engineering", new BigDecimal("95000.00"), LocalDate.of(2023, 3, 15));

    @Test
    void createStoresEmailInLowercase() {
        when(repository.existsByEmail("asha.rao@example.com")).thenReturn(false);
        when(repository.save(any(Employee.class))).thenAnswer(call -> call.getArgument(0));

        var created = service.create(request);

        assertThat(created.email()).isEqualTo("asha.rao@example.com");
        verify(repository).save(any(Employee.class));
    }

    @Test
    void createRejectsDuplicateEmail() {
        when(repository.existsByEmail("asha.rao@example.com")).thenReturn(true);

        assertThatThrownBy(() -> service.create(request))
                .isInstanceOf(DuplicateEmailException.class);
        verify(repository, never()).save(any());
    }

    @Test
    void findByIdThrowsWhenEmployeeIsMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(EmployeeNotFoundException.class)
                .hasMessage("Employee 99 was not found");
    }
}
