package com.granja.caballo.service;

import org.springframework.stereotype.Service;

import com.granja.caballo.dto.CaballoDto;

@Service
public class CaballoServiceImpl implements CaballoService {

    private final EstadoService estadoService;

    public CaballoServiceImpl(EstadoService estadoService) {
        this.estadoService = estadoService;
    }

    @Override
    public CaballoDto getCaballo(Integer id) {
        return getCaballoMock(id);
    }

    // Simular 5 caballos con diferentes estados
    private CaballoDto getCaballoMock(Integer id) {
        CaballoDto caballo1 = new CaballoDto(1, "Relincho", estadoService.getStatus(1));
        CaballoDto caballo2 = new CaballoDto(2, "Galopar", estadoService.getStatus(2));
        CaballoDto caballo3 = new CaballoDto(3, "Descansar", estadoService.getStatus(3));
        CaballoDto caballo4 = new CaballoDto(4, "Comer", estadoService.getStatus(4));
        CaballoDto caballo5 = new CaballoDto(5, "Dormir", estadoService.getStatus(5));
        CaballoDto caballoMalo = new CaballoDto(6, "No existe", estadoService.getStatus(0));
        // Return the requested caballo based on the id
        return switch (id) {
            case 1 ->
                caballo1;
            case 2 ->
                caballo2;
            case 3 ->
                caballo3;
            case 4 ->
                caballo4;
            case 5 ->
                caballo5;
            default ->
                caballoMalo;
        };
    }
}
