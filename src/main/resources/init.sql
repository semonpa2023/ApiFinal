-- Script SQL para inicialización de la base de datos
-- Sistema de Coordinación Estratégica - Castillo Infinito

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS castillo_infinito;
USE castillo_infinito;

-- Crear tabla de Pilares
CREATE TABLE IF NOT EXISTS pilares (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    pos_x DOUBLE NOT NULL,
    pos_y DOUBLE NOT NULL,
    estado VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Crear tabla de Mensajes
CREATE TABLE IF NOT EXISTS mensajes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pilar_id BIGINT NOT NULL,
    contenido_fragmentado TEXT NOT NULL,
    contenido_reconstruido TEXT,
    timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Insertar Pilares iniciales
INSERT INTO pilares (nombre, pos_x, pos_y, estado) VALUES
('Giyu Tomioka', -500, -200, 'Combatiendo'),
('Sanemi Shinazugawa', 100, -100, 'Combatiendo'),
('Mitsuri Kanroji', 500, 100, 'Combatiendo');

-- Insertar mensajes de prueba
INSERT INTO mensajes (pilar_id, contenido_fragmentado) VALUES
(1, 'Enemigo... norte... atacar...'),
(2, 'Posición... comprometida...'),
(3, 'Refuerzo... solicitado...');
