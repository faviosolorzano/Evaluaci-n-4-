package com.tecsup.tarea_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TareaRequest {

    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    private String descripcion;

    @NotNull(message = "El proyecto es obligatorio")
    private Long proyectoId;

    @NotNull(message = "El responsable es obligatorio")
    private Long responsableId;

    private LocalDate fechaLimite;
}