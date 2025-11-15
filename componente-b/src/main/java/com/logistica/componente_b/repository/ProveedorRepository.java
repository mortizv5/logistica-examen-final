package com.logistica.componente_b.repository;

import com.logistica.componente_b.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    Optional<Proveedor> findByCodigo(String codigo);
}
