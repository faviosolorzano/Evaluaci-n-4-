package com.tecsup.proyecto_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AvanceRequest {

    @NotNull(message = "El porcentaje de avance es obligatorio")
    private Double porcentajeAvance;
}