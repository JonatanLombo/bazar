package com.proyecto.bazar.model;

import java.time.LocalDate;
import java.util.List;
import com.proyecto.bazar.dto.VentaDTO;
import com.proyecto.bazar.dto.VentaEditDTO;
import com.proyecto.bazar.dto.VentaInfoDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA que representa una venta dentro del sistema de gestión de ventas.
 *
 * <p>Define los atributos principales y las relaciones asociadas a una venta realizada.</p>
 *
 * <p>La entidad se encuentra relacionada con un cliente mediante {@code unCliente},
 * que representa al comprador, y con una colección de productos mediante {@code listaProductos},
 * los cuales corresponden a los productos registrados en la base de datos.</p>
 *
 * <p>Durante su ciclo de vida, la entidad {@code Venta} interactúa con diferentes
 * objetos de transferencia de datos (DTO):</p>
 * <ul>
 *   <li>{@link VentaDTO}: utilizado para la creación de nuevas ventas.</li>
 *   <li>{@link VentaInfoDTO}: empleado en las operaciones de lectura y consulta de información.</li>
 *   <li>{@link VentaEditDTO}: usado para la edición de ventas existentes sin exponer la entidad persistente.</li>
 * </ul>
 *
 * <p>Esta clase está mapeada a la tabla <strong>venta</strong> en la base de datos
 * y es administrada por el contexto de persistencia de JPA.</p>
 */
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Venta {

    /**
     * Código único de la venta.
     *
     * <p>Permite identificar el préstamo al realizar consultas o actualizaciones.</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo_venta;

    /**
     * Fecha de venta.
     *
     * <p>La fecha es obligatoria.</p>
     * <p>Debe ser una fecha presente o futura, de acuerdo con las restricciones
     * definidas en las reglas de negocio.</p>
     */
    @NotNull(message = "La fecha de inicio es obligatoria")
    @FutureOrPresent(message= "La fecha de inicio debe ser futura o presente")
    private LocalDate fecha_venta;

    /**
     * Total de la venta .
     *
     *<p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     *<p>Debe ser mayor a cero.</p>
     */
    @Positive(message = "El costo debe ser mayor a cero")
    @NotNull(message = "El valor no puede estar vació")
    private Double total;

    /**
     * Lista de productos asociados a la venta.
     *
     * <p>Representa la relación entre la venta y los productos que han solicitado
     * dentro del sistema de gestión de ventas.</p>
     *
     * <p>Esta relación se define como <strong>muchos a muchos</strong> desde la venta hacia los productos,
     * indicando que una venta puede tener muchos productos.</p>
     */
    @ManyToMany
    @JoinTable(name = "venta_producto",joinColumns = @JoinColumn(name = "venta_id"),
               inverseJoinColumns = @JoinColumn(name = "producto_id"))
    private List<Producto> listaProductos;

    /**
     * Cliente asociado a la venta.
     *
     * <p>Establece la relación entre la venta y el cliente al que pertenece.</p>
     */
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente unCliente;

}
