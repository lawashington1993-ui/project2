package com.medilabo.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GatewayApplication {
    // Starts Spring Cloud Gateway as the application's single external HTTP entry point.
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}
