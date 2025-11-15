package com.logistica.comun.controller;

import com.logistica.comun.dto.FacturaDto;
import com.logistica.comun.dto.ProveedorDto;
import com.logistica.comun.dto.CreateFacturaRequest;
import com.logistica.comun.service.ComponenteBClient;
import com.logistica.comun.service.ComponenteAClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {

    private final ComponenteBClient componenteBClient;
    private final ComponenteAClient componenteAClient;

    public DashboardController(ComponenteBClient componenteBClient,
                               ComponenteAClient componenteAClient) {
        this.componenteBClient = componenteBClient;
        this.componenteAClient = componenteAClient;
    }

    // ----------- B: Proveedores / Facturas -----------

    @GetMapping("/proveedores")
    public List<ProveedorDto> listarProveedores() {
        return componenteBClient.obtenerProveedores();
    }

    @GetMapping("/facturas")
    public List<FacturaDto> listarFacturas() {
        return componenteBClient.obtenerFacturas();
    }

    @PostMapping("/facturas")
    public FacturaDto crearFactura(@RequestBody CreateFacturaRequest request) {
        return componenteBClient.crearFactura(request);
    }

    // ----------- A: Clientes / Pedidos -----------

    @GetMapping("/clientes")
    public List<Map<String, Object>> listarClientes() {
        return componenteAClient.obtenerClientes();
    }

    @GetMapping("/pedidos")
    public List<Map<String, Object>> listarPedidos() {
        return componenteAClient.obtenerPedidos();
    }
}
