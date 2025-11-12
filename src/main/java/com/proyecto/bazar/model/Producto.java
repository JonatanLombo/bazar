package com.proyecto.bazar.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA que representa un producto dentro del sistema de gestión de ventas.
 *
 * <p>Define los atributos persistentes de un producto y aplica validaciones
 * mediante anotaciones de Jakarta Validation para garantizar la integridad
 * de los datos en operaciones de creación.</p>
 *
 * <p>Esta clase se encuentra mapeada a una tabla de base de datos y
 * es administrada por el contexto de persistencia de JPA.</p>
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Producto {

    /**
     * Identificador único del producto.
     *
     * <p>Generado automáticamente mediante la estrategia
     * {@link GenerationType#IDENTITY} al persistir la entidad.</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo_producto;

    /**
     * Nombre del producto.
     *
     *<p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     *<p>No puede superar los 40 caracteres.</p>
     */
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 40, message = "El nombre no puede superar los 40 caracteres")
    private String nombre;

    /**
     * Marca del producto.
     *
     *<p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     *<p>No puede superar los 40 caracteres.</p>
     */
    @NotBlank(message = "La marca es obligatorio")
    @Size(max = 40, message = "La marca no puede superar los 40 caracteres")
    private String marca;

    /**
     * Costo del producto.
     *
     *<p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     *<p>Debe ser mayor a cero.</p>
     */
    @Positive(message = "El costo debe ser mayor a cero")
    @NotNull(message = "El valor no puede estar vació")
    private Double costo;

    /**
     * Cantidad de unidades disponibles del producto.
     *
     *<p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     */
    @NotNull(message = "El valor no puede estar vació")
    private Double cantidad_disponible;

    /**
     * Ventas asociadas a un producto.
     *
     * <p> Un mismo producto puede formar parte de múltiples ventas,
     * y a su vez, una venta puede incluir varios productos.<p>
     *
     * Esta lista contiene las ventas en las que el producto ha sido incluido.
     * Se ignora en la serialización JSON para evitar ciclos de referencia.
     *
     */
    @ManyToMany(mappedBy = "listaProductos")
    @JsonIgnore
    private List<Venta> ventas;

}
