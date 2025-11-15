package com.logistica.componente_b.service;

import com.logistica.componente_b.dto.CrearFacturaRequest;
import com.logistica.componente_b.model.Factura;
import com.logistica.componente_b.model.Proveedor;
import com.logistica.componente_b.repository.FacturaRepository;
import com.logistica.componente_b.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaService {

    private final FacturaRepository facturaRepository;
    private final ProveedorRepository proveedorRepository;

    public List<Factura> listar() {
        return facturaRepository.findAll();
    }

    public Factura crear(CrearFacturaRequest request) {

        Proveedor proveedor = proveedorRepository.findById(request.getProveedorId())
                .orElseThrow(() -> new RuntimeException("Proveedor no existe"));

        Factura factura = Factura.builder()
                .codigo("FAC-" + System.currentTimeMillis())  // evita NULL en columna codigo
                .fechaEmision(LocalDateTime.now())
                .montoTotal(request.getMontoTotal())
                .estado("PENDIENTE")
                .proveedor(proveedor)
                .build();

        return facturaRepository.save(factura);
    }
}
