package com.example.employeemanagement;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UtilityConfiguration {

    @Bean
    public Clock employeeCodeClock() {
        return Clock.systemUTC();
    }
}
