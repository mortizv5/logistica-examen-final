package com.logistica.componente_b.repository;

import com.logistica.componente_b.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturaRepository extends JpaRepository<Factura, Long> {
}
