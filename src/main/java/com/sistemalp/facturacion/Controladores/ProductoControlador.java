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

import com.sistemalp.facturacion.Entidades.Producto;
import com.sistemalp.facturacion.Servicios.ProductoServicio;

@RestController
@RequestMapping("/api/productos")
public class ProductoControlador {
    @Autowired
    private ProductoServicio productoServicio;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@RequestBody Producto producto) {
        return productoServicio.guardar(producto);
    }

    @GetMapping
    public List<Producto> listarAll() {
        return productoServicio.listarAll();
    }

    @GetMapping("/{id}")
    public Producto buscarId(@PathVariable Long id) {
        return productoServicio.buscarId(id);
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        Producto existente = productoServicio.buscarId(id);
        if (existente == null)
            return null;
        // actualizar campos simples
        existente.setProductoNombre(producto.getProductoNombre());
        existente.setProductoPrecio(producto.getProductoPrecio());
        existente.setProductoStock(producto.getProductoStock());
        existente.setProductoCategoria(producto.getProductoCategoria());
        existente.setProductoEstado(producto.getProductoEstado());
        existente.setProductoSerial(producto.getProductoSerial());
        existente.setProductoTasa(producto.getProductoTasa());
        return productoServicio.guardar(existente);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        productoServicio.eliminar(id);
    }
}
