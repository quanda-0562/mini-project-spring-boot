package com.example.employeemanagement;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<EmployeeResponse> findAll(@RequestParam(defaultValue = "") String name,
                                          @RequestParam(defaultValue = "") String department) {
        return employeeService.findAll(name, department);
    }

    @GetMapping("/{code}")
    public ResponseEntity<EmployeeResponse> findByCode(@PathVariable String code) {
        return ResponseEntity.ok(employeeService.findByCode(code));
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody CreateEmployeeRequest request,
                                                   BindingResult result) throws BindException {
        requireValid(result);
        EmployeeResponse employee = employeeService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .pathSegment(employee.code())
                .build()
                .toUri();
        return ResponseEntity.created(location).body(employee);
    }

    @PutMapping("/{code}")
    public EmployeeResponse update(@PathVariable String code, @Valid @RequestBody CreateEmployeeRequest request,
                                   BindingResult result) throws BindException {
        requireValid(result);
        return employeeService.update(code, request);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        employeeService.delete(code);
        return ResponseEntity.noContent().build();
    }

    private void requireValid(BindingResult result) throws BindException {
        if (result.hasErrors()) {
            throw new BindException(result);
        }
    }
}
