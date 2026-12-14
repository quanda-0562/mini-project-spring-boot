package com.example.employeemanagement;

public record EmployeeResponse(Long id, String code, String name, String email, Long departmentId) {
}
