package com.logistica.componente_b.controller;

import com.logistica.componente_b.dto.CrearProveedorRequest;
import com.logistica.componente_b.model.Proveedor;
import com.logistica.componente_b.service.ProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
@RequiredArgsConstructor
public class ProveedorController {

    private final ProveedorService proveedorService;

    @GetMapping
    public List<Proveedor> listar() {
        return proveedorService.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Proveedor crear(@RequestBody CrearProveedorRequest request) {
        return proveedorService.crear(request);
    }
}
