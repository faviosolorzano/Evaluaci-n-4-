package com.tecsup.tarea_service.client;

import com.tecsup.tarea_service.dto.AvanceRequest;
import com.tecsup.tarea_service.dto.ProyectoDTO;
import org.springframework.stereotype.Component;

@Component
public class ProyectoClientFallback implements ProyectoClient {

    @Override
    public ProyectoDTO buscarPorId(Long id) {
        ProyectoDTO fallback = new ProyectoDTO();
        fallback.setId(id);
        fallback.setNombre("No fue posible consultar el servicio. Intente nuevamente.");
        fallback.setEstado("DESCONOCIDO");
        fallback.setPorcentajeAvance(0.0);
        return fallback;
    }

    @Override
    public ProyectoDTO actualizarAvance(Long id, AvanceRequest request) {
        ProyectoDTO fallback = new ProyectoDTO();
        fallback.setId(id);
        fallback.setNombre("No fue posible consultar el servicio. Intente nuevamente.");
        fallback.setEstado("DESCONOCIDO");
        fallback.setPorcentajeAvance(request.getPorcentajeAvance());
        return fallback;
    }
}