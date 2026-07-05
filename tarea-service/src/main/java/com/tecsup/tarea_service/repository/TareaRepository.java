package com.tecsup.tarea_service.repository;

import com.tecsup.tarea_service.model.EstadoTarea;
import com.tecsup.tarea_service.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByProyectoId(Long proyectoId);
    long countByProyectoId(Long proyectoId);
    long countByProyectoIdAndEstado(Long proyectoId, EstadoTarea estado);
}