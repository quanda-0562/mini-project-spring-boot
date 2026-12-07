package com.example.employeemanagement;

import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class UtilityService {

    private final Clock employeeCodeClock;

    public UtilityService(Clock employeeCodeClock) {
        this.employeeCodeClock = employeeCodeClock;
    }

    public String generateEmployeeCode() {
        String date = LocalDate.now(employeeCodeClock).format(DateTimeFormatter.BASIC_ISO_DATE);
        return "EMP-" + date + "-" + UUID.randomUUID();
    }
}
