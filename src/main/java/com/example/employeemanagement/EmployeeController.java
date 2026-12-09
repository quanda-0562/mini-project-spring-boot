package com.example.employeemanagement;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> findAll(@RequestParam(defaultValue = "") String name) {
        return employeeService.findAll(name);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Employee> findByCode(@PathVariable String code) {
        return ResponseEntity.of(employeeService.findByCode(code));
    }

    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody CreateEmployeeRequest request) {
        if (request.name() == null || request.name().isBlank()
                || request.email() == null || request.email().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "name and email are required");
        }

        Employee employee = employeeService.create(request.name().strip(), request.email().strip());
        URI location = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .pathSegment(employee.code())
                .build()
                .toUri();
        return ResponseEntity.created(location).body(employee);
    }
}
