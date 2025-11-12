package com.proyecto.bazar.dto;

import java.time.LocalDate;

import com.proyecto.bazar.model.Venta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


/**
 * DTO (Data Transfer Object) que encapsula los datos necesarios para la edición de una nueva venta.
 *
 * <p>Se utiliza para transferir la información requerida desde la capa de presentación o API
 * hacia la capa de servicio, evitando la exposición directa de la entidad {@link Venta}.</p>
 *
 * <p>Este objeto se emplea exclusivamente para operaciones de edición,
 * mientras que la gestión y persistencia se realizan mediante la entidad {@link Venta}.</p>
 *
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class VentaEditDTO {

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

}
