package com.tecsup.tarea_service.service;

import com.tecsup.tarea_service.client.ProyectoClient;
import com.tecsup.tarea_service.client.UsuarioClient;
import com.tecsup.tarea_service.dto.*;
import com.tecsup.tarea_service.exception.RecursoNoEncontradoException;
import com.tecsup.tarea_service.model.EstadoTarea;
import com.tecsup.tarea_service.model.Tarea;
import com.tecsup.tarea_service.repository.TareaRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TareaServiceImpl implements TareaService {

    private final TareaRepository tareaRepository;
    private final UsuarioClient usuarioClient;
    private final ProyectoClient proyectoClient;

    @Override
    public TareaResponse crear(TareaRequest request) {
        // Validamos que el proyecto y el responsable existan (protegido por Resilience4j)
        validarProyectoExiste(request.getProyectoId());
        validarResponsableExiste(request.getResponsableId());

        Tarea tarea = new Tarea();
        tarea.setTitulo(request.getTitulo());
        tarea.setDescripcion(request.getDescripcion());
        tarea.setProyectoId(request.getProyectoId());
        tarea.setResponsableId(request.getResponsableId());
        tarea.setFechaLimite(request.getFechaLimite());
        tarea.setEstado(EstadoTarea.PENDIENTE);

        Tarea guardada = tareaRepository.save(tarea);
        return mapearAResponse(guardada);
    }

    @Override
    public List<TareaResponse> listarTodas() {
        return tareaRepository.findAll()
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    @Override
    public TareaResponse buscarPorId(Long id) {
        return mapearAResponse(obtenerTarea(id));
    }

    @Override
    public TareaResponse actualizar(Long id, TareaRequest request) {
        Tarea tarea = obtenerTarea(id);
        tarea.setTitulo(request.getTitulo());
        tarea.setDescripcion(request.getDescripcion());
        tarea.setResponsableId(request.getResponsableId());
        tarea.setFechaLimite(request.getFechaLimite());

        Tarea actualizada = tareaRepository.save(tarea);
        return mapearAResponse(actualizada);
    }

    @Override
    public void eliminar(Long id) {
        Tarea tarea = obtenerTarea(id);
        tareaRepository.delete(tarea);
        recalcularAvanceProyecto(tarea.getProyectoId());
    }

    @Override
    public TareaResponse cambiarEstado(Long id, CambiarEstadoRequest request) {
        Tarea tarea = obtenerTarea(id);
        tarea.setEstado(request.getEstado());
        Tarea actualizada = tareaRepository.save(tarea);

        // Cada vez que cambia el estado de una tarea, recalculamos el % de avance del proyecto
        recalcularAvanceProyecto(tarea.getProyectoId());

        return mapearAResponse(actualizada);
    }

    // ================== MÉTODOS PROTEGIDOS CON RESILIENCE4J ==================

    @CircuitBreaker(name = "proyectoService", fallbackMethod = "fallbackValidarProyecto")
    @Retry(name = "proyectoService")
    public void validarProyectoExiste(Long proyectoId) {
        ProyectoDTO proyecto = proyectoClient.buscarPorId(proyectoId);
        log.info("Proyecto validado correctamente: {}", proyecto.getNombre());
    }

    public void fallbackValidarProyecto(Long proyectoId, Throwable t) {
        log.warn("No fue posible consultar el servicio. Intente nuevamente. (proyecto-service). Motivo: {}", t.getMessage());
    }

    @CircuitBreaker(name = "usuarioService", fallbackMethod = "fallbackValidarResponsable")
    @Retry(name = "usuarioService")
    public void validarResponsableExiste(Long responsableId) {
        UsuarioDTO usuario = usuarioClient.buscarPorId(responsableId);
        log.info("Responsable validado correctamente: {}", usuario.getNombres());
    }

    public void fallbackValidarResponsable(Long responsableId, Throwable t) {
        log.warn("No fue posible consultar el servicio. Intente nuevamente. (usuario-service). Motivo: {}", t.getMessage());
    }

    @CircuitBreaker(name = "proyectoService", fallbackMethod = "fallbackActualizarAvance")
    @Retry(name = "proyectoService")
    public void actualizarAvanceProyecto(Long proyectoId, AvanceRequest avanceRequest) {
        proyectoClient.actualizarAvance(proyectoId, avanceRequest);
        log.info("Avance del proyecto {} actualizado a {}%", proyectoId, avanceRequest.getPorcentajeAvance());
    }

    public void fallbackActualizarAvance(Long proyectoId, AvanceRequest avanceRequest, Throwable t) {
        log.warn("No fue posible consultar el servicio. Intente nuevamente. (proyecto-service). Motivo: {}", t.getMessage());
    }

    // ================== MÉTODOS PRIVADOS DE APOYO ==================

    private void recalcularAvanceProyecto(Long proyectoId) {
        long totalTareas = tareaRepository.countByProyectoId(proyectoId);
        if (totalTareas == 0) {
            return;
        }
        long tareasCompletadas = tareaRepository.countByProyectoIdAndEstado(proyectoId, EstadoTarea.COMPLETADA);
        double porcentaje = (tareasCompletadas * 100.0) / totalTareas;

        AvanceRequest avanceRequest = new AvanceRequest();
        avanceRequest.setPorcentajeAvance(porcentaje);

        actualizarAvanceProyecto(proyectoId, avanceRequest);
    }

    private Tarea obtenerTarea(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Tarea no encontrada con id: " + id));
    }

    private TareaResponse mapearAResponse(Tarea tarea) {
        return new TareaResponse(
                tarea.getId(),
                tarea.getTitulo(),
                tarea.getDescripcion(),
                tarea.getProyectoId(),
                tarea.getResponsableId(),
                tarea.getEstado(),
                tarea.getFechaLimite()
        );
    }
}