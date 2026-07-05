-- ============================================
-- Script de creación de bases de datos
-- Sistema de Gestión de Proyectos - Tecsup
-- ============================================

-- Base de datos: usuarios
CREATE DATABASE IF NOT EXISTS db_usuarios
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE db_usuarios;

CREATE TABLE IF NOT EXISTS usuarios (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    rol VARCHAR(20) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE
    );

INSERT INTO usuarios (nombres, apellidos, email, rol, activo) VALUES
                                                                  ('Daniella', 'León Andrés', 'daniella.leon@tecsup.edu.pe', 'RESPONSABLE', TRUE),
                                                                  ('Favio', 'Solórzano Cárdenas', 'favio.solorzano@tecsup.edu.pe', 'ADMIN', TRUE);

-- ============================================

-- Base de datos: proyectos
CREATE DATABASE IF NOT EXISTS db_proyectos
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE db_proyectos;

CREATE TABLE IF NOT EXISTS proyectos (
                                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         nombre VARCHAR(150) NOT NULL,
    descripcion VARCHAR(500),
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE,
    estado VARCHAR(20) NOT NULL DEFAULT 'PLANIFICADO',
    porcentaje_avance DOUBLE NOT NULL DEFAULT 0.0
    );

INSERT INTO proyectos (nombre, descripcion, fecha_inicio, estado, porcentaje_avance) VALUES
    ('Impulsa AI', 'Plataforma de marketing con capacidades de IA', '2026-01-15', 'EN_PROGRESO', 40.0);

-- ============================================

-- Base de datos: tareas
CREATE DATABASE IF NOT EXISTS db_tareas
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE db_tareas;

CREATE TABLE IF NOT EXISTS tareas (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      titulo VARCHAR(150) NOT NULL,
    descripcion VARCHAR(500),
    proyecto_id BIGINT NOT NULL,
    responsable_id BIGINT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE',
    fecha_limite DATE
    );

INSERT INTO tareas (titulo, descripcion, proyecto_id, responsable_id, estado, fecha_limite) VALUES
                                                                                                ('Diseñar API de notificaciones', 'Definir endpoints para el módulo de notificaciones IA', 1, 1, 'COMPLETADA', '2026-02-01'),
                                                                                                ('Implementar panel Android', 'Construir pantallas principales en Jetpack Compose', 1, 2, 'EN_PROGRESO', '2026-03-01');