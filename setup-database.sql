-- ============================================
-- SCRIPT: Crear Base de Datos APICS
-- ============================================
-- Ejecutar esto en phpMyAdmin

-- 1. Crear la base de datos
CREATE DATABASE IF NOT EXISTS apics 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- 2. Seleccionar la BD
USE apics;

-- 3. Crear tabla PILARES
CREATE TABLE IF NOT EXISTS pilares (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    posx DOUBLE NOT NULL,
    posy DOUBLE NOT NULL,
    estado VARCHAR(50) DEFAULT 'En guardia',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nombre (nombre)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. Crear tabla MENSAJES
CREATE TABLE IF NOT EXISTS mensajes (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pilar_id BIGINT NOT NULL,
    contenido_fragmentado TEXT NOT NULL,
    contenido_reconstruido TEXT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (pilar_id) REFERENCES pilares(id) ON DELETE CASCADE,
    INDEX idx_pilar_id (pilar_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. Insertar datos de ejemplo (OPCIONAL)
INSERT INTO pilares (nombre, posx, posy, estado) VALUES
('Pilar_del_Este', 10.5, 20.3, 'En guardia'),
('Pilar_del_Oeste', 15.2, 25.8, 'Combatiendo'),
('Pilar_del_Norte', 8.9, 12.1, 'Herido'),
('Pilar_del_Sur', 22.4, 18.7, 'En guardia');

-- 6. Verificar datos
SELECT * FROM pilares;
SELECT * FROM mensajes;

-- ¡Base de datos lista! 🚀
