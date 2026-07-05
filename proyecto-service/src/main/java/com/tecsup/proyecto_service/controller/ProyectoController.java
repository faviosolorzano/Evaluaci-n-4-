package com.tecsup.proyecto_service.controller;

import com.tecsup.proyecto_service.dto.AvanceRequest;
import com.tecsup.proyecto_service.dto.ProyectoRequest;
import com.tecsup.proyecto_service.dto.ProyectoResponse;
import com.tecsup.proyecto_service.service.ProyectoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@RequiredArgsConstructor
public class ProyectoController {

    private final ProyectoService proyectoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProyectoResponse crear(@Valid @RequestBody ProyectoRequest request) {
        return proyectoService.crear(request);
    }

    @GetMapping
    public List<ProyectoResponse> listarTodos() {
        return proyectoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ProyectoResponse buscarPorId(@PathVariable Long id) {
        return proyectoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ProyectoResponse actualizar(@PathVariable Long id, @Valid @RequestBody ProyectoRequest request) {
        return proyectoService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        proyectoService.eliminar(id);
    }

    @PatchMapping("/{id}/avance")
    public ProyectoResponse actualizarAvance(@PathVariable Long id, @Valid @RequestBody AvanceRequest request) {
        return proyectoService.actualizarAvance(id, request);
    }
}