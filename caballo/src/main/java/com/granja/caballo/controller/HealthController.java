package com.granja.caballo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {
    @RequestMapping("/check")
    public String check() {
        return "Caballo service is up and running!";
    }
}
