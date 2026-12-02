package com.example.mybatis.dto;

import lombok.Data;

@Data
public class PasskeyUsuarioDTO {

    private String idUsuario;
    private String webauthnUserId;
    private String username;
    private String idPasskeyUsuario;
    private String displayName;
    private String fechaRegistro;
}
