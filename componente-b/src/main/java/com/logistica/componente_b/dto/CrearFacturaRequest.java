package com.logistica.componente_b.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearFacturaRequest {
    private Long proveedorId;
    private BigDecimal montoTotal;
}
