package com.example.employeemanagement;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeCodeController {

    private final UtilityService utilityService;

    public EmployeeCodeController(UtilityService utilityService) {
        this.utilityService = utilityService;
    }

    @PostMapping(value = "/employee-codes", produces = MediaType.TEXT_PLAIN_VALUE)
    public String generateEmployeeCode() {
        return utilityService.generateEmployeeCode();
    }
}
