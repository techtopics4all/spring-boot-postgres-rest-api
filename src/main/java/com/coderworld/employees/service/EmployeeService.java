package com.coderworld.employees.service;

import com.coderworld.employees.dto.EmployeeRequest;
import com.coderworld.employees.dto.EmployeeResponse;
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
        Employee employee = repository.findById(id).get();
        return EmployeeResponse.from(employee);
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        Employee employee = new Employee(request.firstName(), request.lastName(), request.email(),
                request.department(), request.salary(), request.hireDate());
        return EmployeeResponse.from(repository.save(employee));
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = repository.findById(id).get();
        employee.update(request.firstName(), request.lastName(), request.email(),
                request.department(), request.salary(), request.hireDate());
        return EmployeeResponse.from(employee);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
