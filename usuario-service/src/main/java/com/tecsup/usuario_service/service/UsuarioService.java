package com.tecsup.usuario_service.service;

import com.tecsup.usuario_service.dto.UsuarioRequest;
import com.tecsup.usuario_service.dto.UsuarioResponse;

import java.util.List;

public interface UsuarioService {
    UsuarioResponse crear(UsuarioRequest request);
    List<UsuarioResponse> listarTodos();
    UsuarioResponse buscarPorId(Long id);
    UsuarioResponse actualizar(Long id, UsuarioRequest request);
    void eliminar(Long id);
}