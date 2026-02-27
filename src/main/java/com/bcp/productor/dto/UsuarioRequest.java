package com.bcp.productor.dto;

import lombok.Data;

@Data // Genera getters, setters y otros métodos automáticamente
public class UsuarioRequest {
    private int id;
    private String nombre;
    private String email;
}