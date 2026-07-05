package com.tecsup.proyecto_service.service;

import com.tecsup.proyecto_service.dto.AvanceRequest;
import com.tecsup.proyecto_service.dto.ProyectoRequest;
import com.tecsup.proyecto_service.dto.ProyectoResponse;
import com.tecsup.proyecto_service.exception.RecursoNoEncontradoException;
import com.tecsup.proyecto_service.model.EstadoProyecto;
import com.tecsup.proyecto_service.model.Proyecto;
import com.tecsup.proyecto_service.repository.ProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoServiceImpl implements ProyectoService {

    private final ProyectoRepository proyectoRepository;

    @Override
    public ProyectoResponse crear(ProyectoRequest request) {
        Proyecto proyecto = new Proyecto();
        proyecto.setNombre(request.getNombre());
        proyecto.setDescripcion(request.getDescripcion());
        proyecto.setFechaInicio(request.getFechaInicio());
        proyecto.setFechaFin(request.getFechaFin());
        proyecto.setEstado(EstadoProyecto.PLANIFICADO);
        proyecto.setPorcentajeAvance(0.0);

        Proyecto guardado = proyectoRepository.save(proyecto);
        return mapearAResponse(guardado);
    }

    @Override
    public List<ProyectoResponse> listarTodos() {
        return proyectoRepository.findAll()
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    @Override
    public ProyectoResponse buscarPorId(Long id) {
        Proyecto proyecto = obtenerProyecto(id);
        return mapearAResponse(proyecto);
    }

    @Override
    public ProyectoResponse actualizar(Long id, ProyectoRequest request) {
        Proyecto proyecto = obtenerProyecto(id);
        proyecto.setNombre(request.getNombre());
        proyecto.setDescripcion(request.getDescripcion());
        proyecto.setFechaInicio(request.getFechaInicio());
        proyecto.setFechaFin(request.getFechaFin());

        Proyecto actualizado = proyectoRepository.save(proyecto);
        return mapearAResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Proyecto proyecto = obtenerProyecto(id);
        proyectoRepository.delete(proyecto);
    }

    @Override
    public ProyectoResponse actualizarAvance(Long id, AvanceRequest request) {
        Proyecto proyecto = obtenerProyecto(id);
        proyecto.setPorcentajeAvance(request.getPorcentajeAvance());

        if (request.getPorcentajeAvance() >= 100.0) {
            proyecto.setEstado(EstadoProyecto.FINALIZADO);
        } else if (request.getPorcentajeAvance() > 0.0) {
            proyecto.setEstado(EstadoProyecto.EN_PROGRESO);
        }

        Proyecto actualizado = proyectoRepository.save(proyecto);
        return mapearAResponse(actualizado);
    }

    private Proyecto obtenerProyecto(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proyecto no encontrado con id: " + id));
    }

    private ProyectoResponse mapearAResponse(Proyecto proyecto) {
        return new ProyectoResponse(
                proyecto.getId(),
                proyecto.getNombre(),
                proyecto.getDescripcion(),
                proyecto.getFechaInicio(),
                proyecto.getFechaFin(),
                proyecto.getEstado(),
                proyecto.getPorcentajeAvance()
        );
    }
}