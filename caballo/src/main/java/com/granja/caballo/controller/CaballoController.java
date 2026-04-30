package com.granja.caballo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.granja.caballo.dto.CaballoDto;
import com.granja.caballo.service.CaballoService;

@RestController
@RequestMapping("/caballos")
public class CaballoController {

    private final CaballoService caballoService;

    public CaballoController(CaballoService caballoService) {
        this.caballoService = caballoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CaballoDto> getCaballoById(@PathVariable Integer id) {
        return ResponseEntity.ok(caballoService.getCaballo(id));
    }
}
