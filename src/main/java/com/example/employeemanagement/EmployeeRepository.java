package com.example.employeemanagement;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByCode(String code);

    List<Employee> findByNameContainingIgnoreCaseOrderByCode(String name);

    List<Employee> findByNameContainingIgnoreCaseAndDepartmentNameContainingIgnoreCaseOrderByCode(
            String name, String department);
}
