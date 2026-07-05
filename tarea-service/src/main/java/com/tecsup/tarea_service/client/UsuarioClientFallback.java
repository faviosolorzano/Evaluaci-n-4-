package com.tecsup.tarea_service.client;

import com.tecsup.tarea_service.dto.UsuarioDTO;
import org.springframework.stereotype.Component;

@Component
public class UsuarioClientFallback implements UsuarioClient {

    @Override
    public UsuarioDTO buscarPorId(Long id) {
        UsuarioDTO fallback = new UsuarioDTO();
        fallback.setId(id);
        fallback.setNombres("No fue posible consultar el servicio. Intente nuevamente.");
        fallback.setApellidos("");
        fallback.setEmail("");
        fallback.setRol("DESCONOCIDO");
        fallback.setActivo(false);
        return fallback;
    }
}