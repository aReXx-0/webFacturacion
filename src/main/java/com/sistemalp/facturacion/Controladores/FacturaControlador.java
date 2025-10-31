package com.sistemalp.facturacion.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.sistemalp.facturacion.Dto.FacturaCreateDto;
import com.sistemalp.facturacion.Entidades.Factura;
import com.sistemalp.facturacion.Servicios.FacturaServicio;

@RestController
@RequestMapping("/api/facturas")
public class FacturaControlador {
    @Autowired
    private FacturaServicio facturaServicio;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Factura crear(@RequestBody FacturaCreateDto dto) {
        return facturaServicio.crear(dto);
    }

    @GetMapping
    public List<Factura> listarAll() {
        return facturaServicio.listarAll();
    }

    @GetMapping("/{id}")
    public Factura buscarId(@PathVariable Long id) {
        return facturaServicio.buscarId(id);
    }

    @PutMapping("/{id}")
    public Factura actualizar(@PathVariable Long id, @RequestBody Factura factura) {
        // implementacion simple: reemplaza algunos campos
        Factura existente = facturaServicio.buscarId(id);
        if (existente == null)
            return null;
        existente.setFacturaEstado(factura.getFacturaEstado());
        return facturaServicio.buscarId(facturaServicio.buscarId(id).getFacturaId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        facturaServicio.eliminar(id);
    }
}
