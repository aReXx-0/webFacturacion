-- Script de creación de la base de datos y tablas para MySQL
-- Ejecutar en MySQL Workbench o vía cliente mysql

CREATE DATABASE IF NOT EXISTS facturahp;
USE facturahp;

CREATE TABLE IF NOT EXISTS cliente (
  cliente_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  cliente_nombre VARCHAR(200) NOT NULL,
  cliente_direcion VARCHAR(255),
  cliente_aplellido VARCHAR(255),
  cliente_telefono VARCHAR(50),
  cliente_mail VARCHAR(255),
  cliente_estado INT
);

CREATE TABLE IF NOT EXISTS producto (
  producto_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  producto_serial VARCHAR(255),
  producto_nombre VARCHAR(255),
  producto_precio DOUBLE,
  producto_stock DOUBLE,
  producto_tasa DOUBLE,
  producto_estado INT,
  producto_categoria VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS factura (
  factura_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  factura_numero VARCHAR(255),
  factura_fecha DATETIME,
  factura_total DOUBLE,
  factura_estado INT,
  factura_iva15 DOUBLE,
  factura_subtotal0 DOUBLE,
  factura_subtotal15 DOUBLE,
  factura_descuento DOUBLE,
  cliente_id BIGINT,
  CONSTRAINT fk_factura_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(cliente_id)
);

CREATE TABLE IF NOT EXISTS detalle_factura (
  detalle_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  factura_id BIGINT,
  producto_id BIGINT,
  cantidad DOUBLE,
  precio_unitario DOUBLE,
  subtotal DOUBLE,
  CONSTRAINT fk_detalle_factura_factura FOREIGN KEY (factura_id) REFERENCES factura(factura_id) ON DELETE CASCADE,
  CONSTRAINT fk_detalle_factura_producto FOREIGN KEY (producto_id) REFERENCES producto(producto_id)
);
