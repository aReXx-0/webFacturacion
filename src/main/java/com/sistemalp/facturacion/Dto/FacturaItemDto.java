package com.sistemalp.facturacion.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacturaItemDto {
    private Long productoId;
    private Double cantidad;
}
