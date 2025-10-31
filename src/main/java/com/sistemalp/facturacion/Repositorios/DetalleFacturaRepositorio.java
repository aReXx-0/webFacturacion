package com.sistemalp.facturacion.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sistemalp.facturacion.Entidades.DetalleFactura;

@Repository
public interface DetalleFacturaRepositorio extends JpaRepository<DetalleFactura, Long> {

}
