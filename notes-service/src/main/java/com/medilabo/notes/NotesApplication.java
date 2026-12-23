package com.medilabo.notes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotesApplication {
    // Starts the MongoDB-backed physician notes API and its Spring Security configuration.
    public static void main(String[] args) {
        SpringApplication.run(NotesApplication.class, args);
    }
}
