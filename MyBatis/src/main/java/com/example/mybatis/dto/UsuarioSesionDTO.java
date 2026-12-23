package com.example.mybatis.dto;

import lombok.Data;

@Data
public class UsuarioSesionDTO {

    private Integer idUsuario;
    private String usuario;
    private String nombreCompleto;
    private Rol rol;
}
