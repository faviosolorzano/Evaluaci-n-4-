package com.tecsup.tarea_service.dto;

import com.tecsup.tarea_service.model.EstadoTarea;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CambiarEstadoRequest {

    @NotNull(message = "El estado es obligatorio")
    private EstadoTarea estado;
}