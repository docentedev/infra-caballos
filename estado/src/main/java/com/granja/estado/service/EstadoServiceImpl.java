package com.granja.estado.service;

import org.springframework.stereotype.Service;

import com.granja.estado.dto.StatusDto;

@Service
public class EstadoServiceImpl implements EstadoService {

    @Override
    public StatusDto getStatus(Integer id) {
        // Implementación de ejemplo, en un caso real se obtendría de una base de datos o fuente de datos
        return getMockStatus(id);
    }

    StatusDto getMockStatus(Integer id) {
        StatusDto status1 = new StatusDto(1, "Vivo");
        StatusDto status2 = new StatusDto(2, "Enfermo");
        StatusDto status3 = new StatusDto(3, "Muerto");
        return switch (id) {
            case 1 -> status1;
            case 2 -> status2;
            case 3 -> status3;
            default -> new StatusDto(id, "Desconocido");
        };
    }
}
