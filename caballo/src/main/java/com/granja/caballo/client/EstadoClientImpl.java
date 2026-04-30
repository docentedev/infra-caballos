package com.granja.caballo.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.granja.caballo.dto.StatusDto;

@Component
public class EstadoClientImpl implements EstadoClient {

    private final RestClient restClient;

    public EstadoClientImpl(
            @Value("${api.estado.baseUrl}") String estadoBaseUrl
    ) {
        this.restClient = RestClient.builder()
                .baseUrl(estadoBaseUrl)
                .build();
    }

    @Override
    public StatusDto getEstado(Integer id) {
        return restClient.get()
                .uri("/status/{id}", id)
                .retrieve()
                .body(StatusDto.class);
    }
}
