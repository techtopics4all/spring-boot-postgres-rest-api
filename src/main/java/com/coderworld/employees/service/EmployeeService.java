package com.coderworld.employees.service;

import com.coderworld.employees.dto.EmployeeRequest;
import com.coderworld.employees.dto.EmployeeResponse;
import com.coderworld.employees.exception.DuplicateEmailException;
import com.coderworld.employees.exception.EmployeeNotFoundException;
import com.coderworld.employees.model.Employee;
import com.coderworld.employees.repository.EmployeeRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<EmployeeResponse> findAll(String department) {
        List<Employee> employees = (department == null)
                ? repository.findAll(Sort.by("lastName", "firstName"))
                : repository.findByDepartmentIgnoreCaseOrderByLastName(department);
        return employees.stream().map(EmployeeResponse::from).toList();
    }

    public EmployeeResponse findById(Long id) {
        return EmployeeResponse.from(getEmployee(id));
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        String email = request.email().toLowerCase();
        if (repository.existsByEmail(email)) {
            throw new DuplicateEmailException(email);
        }
        Employee employee = new Employee(request.firstName(), request.lastName(), email,
                request.department(), request.salary(), request.hireDate());
        return EmployeeResponse.from(repository.save(employee));
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = getEmployee(id);
        String email = request.email().toLowerCase();
        if (repository.existsByEmailAndIdNot(email, id)) {
            throw new DuplicateEmailException(email);
        }
        employee.update(request.firstName(), request.lastName(), email,
                request.department(), request.salary(), request.hireDate());
        return EmployeeResponse.from(employee);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getEmployee(id));
    }

    private Employee getEmployee(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}
