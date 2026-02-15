package com.example.matchmaking.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.cors.allowed-origins:http://localhost:3000}")
    private String allowedOrigins;

    @Value("${app.cors.allow-all-localhost:true}")
    private boolean allowAllLocalhost;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        var config = registry.addMapping("/api/**")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .maxAge(3600);
        if (allowAllLocalhost) {
            config.allowedOriginPatterns("http://localhost:*", "http://127.0.0.1:*");
        } else {
            config.allowedOrigins(allowedOrigins.split(","));
        }
    }
}
