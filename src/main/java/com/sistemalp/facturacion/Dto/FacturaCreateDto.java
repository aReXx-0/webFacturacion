package com.sistemalp.facturacion.Dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacturaCreateDto {
    private Long clienteId;
    private List<FacturaItemDto> items;
    private Double descuento = 0.0;
}
