package com.logistica.componente_b.config;

import com.logistica.comun.CodigoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CodigoConfig {

    @Bean
    public CodigoService codigoService() {
        return new CodigoService();
    }
}
