package com.example.employeemanagement;

public record CreateEmployeeRequest(String name, String email, Long departmentId) {
}
