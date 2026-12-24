CREATE DATABASE IF NOT EXISTS fabrica_galletas
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE fabrica_galletas;

CREATE TABLE ingredientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    clave VARCHAR(60) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    unidad VARCHAR(20) NOT NULL,
    stock_actual DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    stock_minimo DECIMAL(12,2) NOT NULL DEFAULT 0.00
);

CREATE TABLE recetas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL UNIQUE,
    tamano_lote INT NOT NULL DEFAULT 12,
    origen VARCHAR(20) NOT NULL DEFAULT 'sistema',
    creada_en TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE receta_insumos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    receta_id INT NOT NULL,
    ingrediente_id INT NOT NULL,
    cantidad_por_lote DECIMAL(12,2) NOT NULL,
    UNIQUE KEY uq_receta_ingrediente (receta_id, ingrediente_id),
    CONSTRAINT fk_ri_receta FOREIGN KEY (receta_id) REFERENCES recetas(id) ON DELETE CASCADE,
    CONSTRAINT fk_ri_ingrediente FOREIGN KEY (ingrediente_id) REFERENCES ingredientes(id)
);

CREATE TABLE compras_ingredientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ingrediente_id INT NOT NULL,
    cantidad DECIMAL(12,2) NOT NULL,
    costo_total DECIMAL(12,2) NOT NULL,
    costo_unitario DECIMAL(12,4) NOT NULL,
    fecha_compra TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ci_ingrediente FOREIGN KEY (ingrediente_id) REFERENCES ingredientes(id)
);

CREATE TABLE producciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    receta_id INT NOT NULL,
    cantidad_galletas INT NOT NULL,
    costo_estimado DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    producida_en TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_prod_receta FOREIGN KEY (receta_id) REFERENCES recetas(id)
);
