package com.tecsup.proyecto_service.repository;

import com.tecsup.proyecto_service.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
}