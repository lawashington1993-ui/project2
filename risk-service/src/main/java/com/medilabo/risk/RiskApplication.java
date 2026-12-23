package com.medilabo.risk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RiskApplication {
    // Starts the database-free assessment service that combines patient and note information.
    public static void main(String[] args) {
        SpringApplication.run(RiskApplication.class, args);
    }
}
