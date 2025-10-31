package com.sistemalp.facturacion.Servicios;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistemalp.facturacion.Dto.FacturaCreateDto;
import com.sistemalp.facturacion.Dto.FacturaItemDto;
import com.sistemalp.facturacion.Entidades.Cliente;
import com.sistemalp.facturacion.Entidades.DetalleFactura;
import com.sistemalp.facturacion.Entidades.Factura;
import com.sistemalp.facturacion.Entidades.Producto;
import com.sistemalp.facturacion.Repositorios.ClienteRepositorio;
import com.sistemalp.facturacion.Repositorios.DetalleFacturaRepositorio;
import com.sistemalp.facturacion.Repositorios.FacturaRepositorio;
import com.sistemalp.facturacion.Repositorios.ProductoRepositorio;

@Service
public class FacturaServicio {
    @Autowired
    private FacturaRepositorio facturaRepositorio;
    @Autowired
    private ProductoRepositorio productoRepositorio;
    @Autowired
    private ClienteRepositorio clienteRepositorio;
    @Autowired
    private DetalleFacturaRepositorio detalleFacturaRepositorio;

    public List<Factura> listarAll() {
        return facturaRepositorio.findAll();
    }

    public Factura buscarId(Long id) {
        return facturaRepositorio.findById(id).orElse(null);
    }

    @Transactional
    public Factura crear(FacturaCreateDto dto) {
        if (dto.getItems() == null || dto.getItems().isEmpty()) {
            throw new RuntimeException("La factura debe tener al menos un item");
        }

        Cliente cliente = clienteRepositorio.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Factura factura = new Factura();
        factura.setCliente(cliente);
        factura.setFacturaFecha(LocalDateTime.now());
        factura.setFacturaEstado(1);
        factura.setFacturaDescuento(dto.getDescuento() != null ? dto.getDescuento() : 0.0);

        double subtotal0 = 0.0;
        double subtotal15 = 0.0;

        for (FacturaItemDto item : dto.getItems()) {
            Producto producto = productoRepositorio.findById(item.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + item.getProductoId()));
            double cantidad = item.getCantidad() == null ? 0.0 : item.getCantidad();
            if (cantidad <= 0)
                throw new RuntimeException("Cantidad invalida para producto: " + producto.getProductoId());
            // Validacion de stock
            double stock = producto.getProductoStock() == null ? 0.0 : producto.getProductoStock();
            if (stock < cantidad) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getProductoId());
            }
            // reducir stock
            producto.setProductoStock(stock - cantidad);
            productoRepositorio.save(producto);

            DetalleFactura detalle = new DetalleFactura();
            detalle.setFactura(factura);
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            double precioUnit = producto.getProductoPrecio() == null ? 0.0 : producto.getProductoPrecio();
            detalle.setPrecioUnitario(precioUnit);
            detalle.setSubtotal(precioUnit * cantidad);
            factura.getDetalles().add(detalle);
            // calcular subtotales segun tasa
            Double tasa = producto.getProductoTasa();
            if (tasa != null && tasa >= 15) {
                subtotal15 += detalle.getSubtotal();
            } else {
                subtotal0 += detalle.getSubtotal();
            }
        }

        double iva15 = subtotal15 * 0.15; // aplicamos 15% sobre subtotal15
        double total = subtotal0 + subtotal15 + iva15 - factura.getFacturaDescuento();

        factura.setFacturaSubtotal0(subtotal0);
        factura.setFacturaSubtotal15(subtotal15);
        factura.setFacturaIva15(iva15);
        factura.setFacturaTotal(total);

        // guardar factura (cascade guardará detalles)
        Factura guardada = facturaRepositorio.save(factura);

        // detalles ya tienen referencia a factura; si es necesario guardar
        // explícitamente:
        for (DetalleFactura d : guardada.getDetalles()) {
            detalleFacturaRepositorio.save(d);
        }

        return guardada;
    }

    public void eliminar(Long id) {
        facturaRepositorio.deleteById(id);
    }
}
