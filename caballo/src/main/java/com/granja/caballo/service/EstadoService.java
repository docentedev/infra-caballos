package com.granja.caballo.service;

import com.granja.caballo.dto.StatusDto;

public interface EstadoService {
    StatusDto getStatus(Integer id);
}
