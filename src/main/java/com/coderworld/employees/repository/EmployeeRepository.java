package com.coderworld.employees.repository;

import com.coderworld.employees.model.Employee;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartmentIgnoreCaseOrderByLastName(String department);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}
