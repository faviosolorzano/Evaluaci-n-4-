package com.tecsup.tarea_service.controller;

import com.tecsup.tarea_service.dto.CambiarEstadoRequest;
import com.tecsup.tarea_service.dto.TareaRequest;
import com.tecsup.tarea_service.dto.TareaResponse;
import com.tecsup.tarea_service.service.TareaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
@RequiredArgsConstructor
public class TareaController {

    private final TareaService tareaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TareaResponse crear(@Valid @RequestBody TareaRequest request) {
        return tareaService.crear(request);
    }

    @GetMapping
    public List<TareaResponse> listarTodas() {
        return tareaService.listarTodas();
    }

    @GetMapping("/{id}")
    public TareaResponse buscarPorId(@PathVariable Long id) {
        return tareaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public TareaResponse actualizar(@PathVariable Long id, @Valid @RequestBody TareaRequest request) {
        return tareaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        tareaService.eliminar(id);
    }

    @PatchMapping("/{id}/estado")
    public TareaResponse cambiarEstado(@PathVariable Long id, @Valid @RequestBody CambiarEstadoRequest request) {
        return tareaService.cambiarEstado(id, request);
    }
}