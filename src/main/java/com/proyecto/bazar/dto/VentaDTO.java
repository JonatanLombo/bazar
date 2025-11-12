package com.proyecto.bazar.dto;

import java.time.LocalDate;
import java.util.List;
import com.proyecto.bazar.model.Venta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) que encapsula los datos necesarios para la creación de una nueva venta.
 *
 * <p>Se utiliza para transferir la información requerida desde la capa de presentación o API
 * hacia la capa de servicio, evitando la exposición directa de la entidad {@link Venta}.</p>
 *
 * <p>Este objeto se emplea exclusivamente para operaciones de creación,
 * mientras que la gestión y persistencia se realizan mediante la entidad {@link Venta}.</p>
 *
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class VentaDTO {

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
     * Lista de identificadores de los productos.
     *
     * <p>Contiene los IDs de los productos disponibles
     * que el cliente puede comprar.</p>
     */
    private List<Long> productosId;

    /**
     * Identificador único de los clientes.
     *
     * <p>Se utiliza para establecer la relación entre la venta y clientes
     * correspondiente durante la creación de la entidad {@link Venta}.</p>
     */
    private Long clienteId;
}
