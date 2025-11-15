package com.logistica.componente_b.controller;

import com.logistica.componente_b.dto.CrearFacturaRequest;
import com.logistica.componente_b.model.Factura;
import com.logistica.componente_b.service.FacturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaService facturaService;

    @GetMapping
    public List<Factura> listar() {
        return facturaService.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Factura crear(@RequestBody CrearFacturaRequest request) {
        return facturaService.crear(request);
    }
}
