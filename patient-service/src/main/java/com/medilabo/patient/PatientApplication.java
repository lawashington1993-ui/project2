package com.medilabo.patient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PatientApplication {
    // The entry point starts Spring Boot, loads the patient API, security, and JPA configuration.
    public static void main(String[] args) {
        SpringApplication.run(PatientApplication.class, args);
    }
}
