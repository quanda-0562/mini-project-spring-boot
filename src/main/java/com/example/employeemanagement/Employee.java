package com.example.employeemanagement;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    protected Employee() {
    }

    public Employee(String code, String name, String email, Department department) {
        this.code = code;
        update(name, email, department);
    }

    public void update(String name, String email, Department department) {
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public EmployeeResponse toResponse() {
        Long departmentId = department == null ? null : department.getId();
        return new EmployeeResponse(id, code, name, email, departmentId);
    }
}
