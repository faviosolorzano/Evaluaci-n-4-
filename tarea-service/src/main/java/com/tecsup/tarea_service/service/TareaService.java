package com.tecsup.tarea_service.service;

import com.tecsup.tarea_service.dto.CambiarEstadoRequest;
import com.tecsup.tarea_service.dto.TareaRequest;
import com.tecsup.tarea_service.dto.TareaResponse;

import java.util.List;

public interface TareaService {
    TareaResponse crear(TareaRequest request);
    List<TareaResponse> listarTodas();
    TareaResponse buscarPorId(Long id);
    TareaResponse actualizar(Long id, TareaRequest request);
    void eliminar(Long id);
    TareaResponse cambiarEstado(Long id, CambiarEstadoRequest request);
}