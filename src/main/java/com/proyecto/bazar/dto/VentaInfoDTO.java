package com.proyecto.bazar.dto;

import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) que representa la información de una venta existente
 * dentro del sistema de gestión de ventas.
 *
 * <p>Se utiliza para las operaciones de lectura de información
 * en el ciclo de vida de la venta, permitiendo consultar o mostrar
 * los datos asociados a una venta ya registrado.</p>

 * <p>Su principal función es servir como objeto de transferencia entre la capa de
 * persistencia y la capa de presentación en las operaciones de tipo <strong>read</strong>
 * del CRUD.</p>
 *
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class VentaInfoDTO {

    /**
     * Código identificador único de la venta.
     */
    private Long codigo_venta;

    /**
     * Fecha de venta.
     *
     * <p>La fecha es obligatoria.</p>
     * <p>Debe ser una fecha presente o futura, de acuerdo con las restricciones
     * definidas en las reglas de negocio.</p>
     */
    private LocalDate fecha_venta;

    /**
     * Total de la venta .
     *
     *<p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     *<p>Debe ser mayor a cero.</p>
     */
    private Double total;

    /**
     * Lista de productos.
     */
    private List<String> productos;

    /**
     * Nombre del cliente.
     */
    private String nombreCliente;


}
