package com.example.employeemanagement;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateEmployeeRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 255, message = "Name must be at most 255 characters")
        String name,

        @NotBlank(message = "Email is required")
        @Size(max = 255, message = "Email must be at most 255 characters")
        @Email(message = "Email must be a valid email address")
        String email,

        Long departmentId) {

    public CreateEmployeeRequest {
        name = name == null ? null : name.strip();
        email = email == null ? null : email.strip();
    }
}
