package com.example.employeemanagement;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final UtilityService utilityService;
    private final ConcurrentNavigableMap<String, Employee> employees = new ConcurrentSkipListMap<>();

    public EmployeeService(UtilityService utilityService) {
        this.utilityService = utilityService;
    }

    public List<Employee> findAll(String name) {
        String query = name.strip().toLowerCase(Locale.ROOT);
        return employees.values().stream()
                .filter(employee -> employee.name().toLowerCase(Locale.ROOT).contains(query))
                .toList();
    }

    public Optional<Employee> findByCode(String code) {
        return Optional.ofNullable(employees.get(code));
    }

    public Employee create(String name, String email) {
        Employee employee;
        do {
            employee = new Employee(utilityService.generateEmployeeCode(), name, email);
        } while (employees.putIfAbsent(employee.code(), employee) != null);
        return employee;
    }
}
