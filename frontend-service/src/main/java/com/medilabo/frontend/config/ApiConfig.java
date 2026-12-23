package com.medilabo.frontend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ExchangeFilterFunctions;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ApiConfig {
    // Creates a gateway client that supplies Basic credentials instead of exposing internal service addresses.
    @Bean
    WebClient gatewayClient(@Value("${gateway.url:http://localhost:8080}") String gatewayUrl,
                            @Value("${gateway.user:coordinator}") String user,
                            @Value("${gateway.password:password}") String password) {
        return WebClient.builder()
                .baseUrl(gatewayUrl)
                .filter(ExchangeFilterFunctions.basicAuthentication(user, password))
                .build();
    }
}
