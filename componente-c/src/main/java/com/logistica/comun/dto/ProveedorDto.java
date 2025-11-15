package com.logistica.comun.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ProveedorDto {   // <-- Nombre de clase igual al archivo

    private Long id;
    private String codigo;
    private String nombre;
    private String email;
    private String telefono;
    private String direccion;
    private LocalDateTime fechaRegistro;
    private String estado;
}
