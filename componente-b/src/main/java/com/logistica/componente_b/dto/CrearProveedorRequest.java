package com.logistica.componente_b.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearProveedorRequest {

    private String nombre;
    private String email;
    private String telefono;
    private String direccion;
}
