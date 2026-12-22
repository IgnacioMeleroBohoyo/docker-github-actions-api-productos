package es.ignacio.productos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank String nombre,
        @Positive BigDecimal precio
) {
}
