package com.proyecto.bazar.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class VentaDTO {

    private LocalDate fecha_venta;
    private Double total;
    private List<Long> productosId;
    private Long clienteId;
}
