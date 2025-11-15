package com.logistica.comun;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class CodigoService {

    public String generarCodigoUnico(String tipoEntidad) {
        String prefijo = tipoEntidad == null ? "GEN" : tipoEntidad.toUpperCase();
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String random = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        return prefijo + "-" + timestamp + "-" + random;
    }

    // Más adelante agregaremos aquí un método que llame a un endpoint REST
    // de los componentes A o B para cumplir el requisito del flujo circular.
}
