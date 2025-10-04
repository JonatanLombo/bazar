package com.proyecto.bazar.dto;

import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class VentaInfoDTO {

    private Long codigo_venta;
    private LocalDate fecha_venta;
    private Double total;
    private List<String> productos;
    private String nombreCliente;


}
