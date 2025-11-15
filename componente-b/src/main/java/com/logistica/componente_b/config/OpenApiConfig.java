package com.logistica.componenteb.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "API de Proveedores y Facturas - Componente B",
                version = "1.0",
                description = "Microservicio B para gestión de proveedores y facturas usando PostgreSQL."
        )
)
public class OpenApiConfig {
    // Solo anotaciones
}
