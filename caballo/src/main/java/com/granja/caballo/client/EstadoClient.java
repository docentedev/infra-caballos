package com.granja.caballo.client;

import com.granja.caballo.dto.StatusDto;

public interface EstadoClient {
    StatusDto getEstado(Integer id);
}
