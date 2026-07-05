package com.tecsup.tarea_service.client;

import com.tecsup.tarea_service.dto.AvanceRequest;
import com.tecsup.tarea_service.dto.ProyectoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "proyecto-service", fallback = ProyectoClientFallback.class)
public interface ProyectoClient {

    @GetMapping("/api/proyectos/{id}")
    ProyectoDTO buscarPorId(@PathVariable("id") Long id);

    @PatchMapping("/api/proyectos/{id}/avance")
    ProyectoDTO actualizarAvance(@PathVariable("id") Long id, @RequestBody AvanceRequest request);
}