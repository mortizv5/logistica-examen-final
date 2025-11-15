package com.logistica.componente_b.service;

import com.logistica.componente_b.dto.CrearProveedorRequest;
import com.logistica.componente_b.model.Proveedor;
import com.logistica.componente_b.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public List<Proveedor> listar() {
        return proveedorRepository.findAll();
    }

    public Proveedor crear(CrearProveedorRequest request) {
        Proveedor proveedor = Proveedor.builder()
                .codigo("PROV-" + System.currentTimeMillis()) // código simple pero no nulo
                .nombre(request.getNombre())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .direccion(request.getDireccion())
                .fechaRegistro(LocalDateTime.now())
                .estado("ACTIVO")
                .build();

        return proveedorRepository.save(proveedor);
    }

    public Proveedor obtenerPorId(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
    }
}
