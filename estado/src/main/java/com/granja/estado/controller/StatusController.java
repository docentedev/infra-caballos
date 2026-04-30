package com.granja.estado.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.granja.estado.dto.StatusDto;
import com.granja.estado.service.EstadoService;

@RestController
@RequestMapping("/status")
public class StatusController {

    private final EstadoService statusService;

    public StatusController(EstadoService statusService) {
        this.statusService = statusService;
    }

    @GetMapping
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Caballo vivo y saludable");
    }

    @GetMapping("/{id}")
    public ResponseEntity<StatusDto> getStatusById(@PathVariable Integer id) {
        // In a real application, you would fetch the status from a database or service based on the provided ID.
        return ResponseEntity.ok(statusService.getStatus(id));
    }
}
