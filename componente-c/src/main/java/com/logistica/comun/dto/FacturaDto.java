package com.logistica.comun.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FacturaDto {   // <-- Nombre de clase igual al archivo

    private Long id;
    private String codigo;
    private LocalDateTime fechaEmision;
    private BigDecimal montoTotal;
    private String estado;

    private ProveedorDto proveedor;
}
