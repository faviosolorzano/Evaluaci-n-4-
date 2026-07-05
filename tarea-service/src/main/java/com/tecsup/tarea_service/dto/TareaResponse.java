package com.tecsup.tarea_service.dto;

import com.tecsup.tarea_service.model.EstadoTarea;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TareaResponse {
    private Long id;
    private String titulo;
    private String descripcion;
    private Long proyectoId;
    private Long responsableId;
    private EstadoTarea estado;
    private LocalDate fechaLimite;
}