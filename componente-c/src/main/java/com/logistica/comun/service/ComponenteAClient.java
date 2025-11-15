package com.logistica.comun.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class ComponenteAClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${microservicio.a.url}")
    private String urlA; // ej: http://localhost:8081

    // Ejemplo: consumir lista de clientes
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> obtenerClientes() {
        String endpoint = urlA + "/api/clientes";
        return restTemplate.getForObject(endpoint, List.class);
    }

    // Ejemplo: consumir lista de pedidos
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> obtenerPedidos() {
        String endpoint = urlA + "/api/pedidos";
        return restTemplate.getForObject(endpoint, List.class);
    }
}
