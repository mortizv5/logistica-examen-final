package com.logistica.comun.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ResumenDTO {
    private long totalProveedores;
    private long totalFacturas;
    private BigDecimal montoTotalFacturas;
}
