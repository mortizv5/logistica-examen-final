package com.logistica.comun;

import java.math.BigDecimal;
import java.util.List;

public class CalculosService {

    public BigDecimal calcularTotal(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            return BigDecimal.ZERO;
        }

        return productos.stream()
                .map(p -> p.getPrecioUnitario().multiply(BigDecimal.valueOf(p.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
