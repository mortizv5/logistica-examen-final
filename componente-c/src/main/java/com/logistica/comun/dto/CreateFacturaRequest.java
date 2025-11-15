package com.logistica.comun.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateFacturaRequest {
    private Long proveedorId;
    private BigDecimal montoTotal;
}
