package com.medilabo.frontend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FrontendApplication {
    // Starts the independent UI; it never directly stores patient or physician information.
    public static void main(String[] args) {
        SpringApplication.run(FrontendApplication.class, args);
    }
}
