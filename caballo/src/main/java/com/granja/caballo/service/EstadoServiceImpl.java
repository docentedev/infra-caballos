package com.granja.caballo.service;

import org.springframework.stereotype.Service;

import com.granja.caballo.client.EstadoClient;
import com.granja.caballo.dto.StatusDto;

@Service
public class EstadoServiceImpl implements EstadoService {

    private final EstadoClient estadoClient;

    public EstadoServiceImpl(EstadoClient estadoClient) {
        this.estadoClient = estadoClient;
    }

    @Override
    public StatusDto getStatus(Integer id) {
        return estadoClient.getEstado(id);
    }
}
