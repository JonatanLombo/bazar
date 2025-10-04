package com.proyecto.bazar.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class VentaEditDTO {

    private LocalDate fecha_venta;
    private Double total;

}
