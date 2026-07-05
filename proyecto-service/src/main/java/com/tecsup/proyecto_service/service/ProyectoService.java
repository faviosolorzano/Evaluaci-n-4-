package com.tecsup.proyecto_service.service;

import com.tecsup.proyecto_service.dto.AvanceRequest;
import com.tecsup.proyecto_service.dto.ProyectoRequest;
import com.tecsup.proyecto_service.dto.ProyectoResponse;

import java.util.List;

public interface ProyectoService {
    ProyectoResponse crear(ProyectoRequest request);
    List<ProyectoResponse> listarTodos();
    ProyectoResponse buscarPorId(Long id);
    ProyectoResponse actualizar(Long id, ProyectoRequest request);
    void eliminar(Long id);
    ProyectoResponse actualizarAvance(Long id, AvanceRequest request);
}