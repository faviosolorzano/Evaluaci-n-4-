package com.tecsup.usuario_service.dto;

import com.tecsup.usuario_service.model.RolUsuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponse {
    private Long id;
    private String nombres;
    private String apellidos;
    private String email;
    private RolUsuario rol;
    private Boolean activo;
}