package com.logistica.comun.service;

import com.logistica.comun.dto.FacturaDto;
import com.logistica.comun.dto.ProveedorDto;
import com.logistica.comun.dto.CreateFacturaRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Arrays;
import java.util.List;

@Service
public class ComponenteBClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${microservicio.b.url}")
    private String baseUrlB;

    public List<ProveedorDto> obtenerProveedores() {
        String url = UriComponentsBuilder
                .fromHttpUrl(baseUrlB)
                .path("/api/proveedores")
                .toUriString();

        ProveedorDto[] response =
                restTemplate.getForObject(url, ProveedorDto[].class);

        if (response == null) {
            return List.of();
        }
        return Arrays.asList(response);
    }

    public List<FacturaDto> obtenerFacturas() {
        String url = UriComponentsBuilder
                .fromHttpUrl(baseUrlB)
                .path("/api/facturas")
                .toUriString();

        FacturaDto[] response =
                restTemplate.getForObject(url, FacturaDto[].class);

        if (response == null) {
            return List.of();
        }
        return Arrays.asList(response);
    }

    public FacturaDto crearFactura(CreateFacturaRequest request) {
        String url = UriComponentsBuilder
                .fromHttpUrl(baseUrlB)
                .path("/api/facturas")
                .toUriString();

        return restTemplate.postForObject(url, request, FacturaDto.class);
    }
}
