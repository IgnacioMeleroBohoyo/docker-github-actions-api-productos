package es.ignacio.productos;

import java.math.BigDecimal;

public record ProductoResponse(Long id, String nombre, BigDecimal precio) {

    static ProductoResponse desde(Producto producto) {
        return new ProductoResponse(producto.getId(), producto.getNombre(), producto.getPrecio());
    }
}
