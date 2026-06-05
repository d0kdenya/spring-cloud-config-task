package com.example.clientapp.controller;

import com.example.clientapp.dto.ConfigResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
public class ConfigController {

    @Value("${app.message}")
    private String message;

    @Value("${app.description}")
    private String description;

    private final Environment environment;

    public ConfigController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/config")
    public ConfigResponse getConfig() {
        String activeProfile = Arrays.toString(environment.getActiveProfiles());

        return new ConfigResponse(
                message,
                description,
                activeProfile
        );
    }
}