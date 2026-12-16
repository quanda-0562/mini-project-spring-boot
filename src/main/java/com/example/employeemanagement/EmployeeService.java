package com.example.employeemanagement;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class EmployeeService {

    private final UtilityService utilityService;
    private final EmployeeRepository employees;
    private final DepartmentRepository departments;

    public EmployeeService(UtilityService utilityService, EmployeeRepository employees,
                           DepartmentRepository departments) {
        this.utilityService = utilityService;
        this.employees = employees;
        this.departments = departments;
    }

    public List<EmployeeResponse> findAll(String name, String department) {
        List<Employee> matches = department.isBlank()
                ? employees.findByNameContainingIgnoreCaseOrderByCode(name.strip())
                : employees.findByNameContainingIgnoreCaseAndDepartmentNameContainingIgnoreCaseOrderByCode(
                        name.strip(), department.strip());
        return matches.stream().map(Employee::toResponse).toList();
    }

    public EmployeeResponse findByCode(String code) {
        return requireEmployee(code).toResponse();
    }

    @Transactional
    public EmployeeResponse create(CreateEmployeeRequest request) {
        Employee employee = new Employee(utilityService.generateEmployeeCode(), request.name(),
                request.email(), findDepartment(request.departmentId()));
        return employees.save(employee).toResponse();
    }

    @Transactional
    public EmployeeResponse update(String code, CreateEmployeeRequest request) {
        Employee employee = requireEmployee(code);
        employee.update(request.name(), request.email(), findDepartment(request.departmentId()));
        return employee.toResponse();
    }

    @Transactional
    public void delete(String code) {
        employees.delete(requireEmployee(code));
    }

    private Employee requireEmployee(String code) {
        return employees.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    private Department findDepartment(Long id) {
        if (id == null) {
            return null;
        }
        return departments.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown departmentId"));
    }
}
