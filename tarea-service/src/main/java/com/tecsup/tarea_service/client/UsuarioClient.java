package com.tecsup.tarea_service.client;

import com.tecsup.tarea_service.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuario-service", fallback = UsuarioClientFallback.class)
public interface UsuarioClient {

    @GetMapping("/api/usuarios/{id}")
    UsuarioDTO buscarPorId(@PathVariable("id") Long id);
}