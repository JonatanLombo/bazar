package com.proyecto.bazar.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA que representa un cliente dentro del sistema de gestión de ventas.
 *
 * <p>Define los atributos persistentes de un cliente y aplica validaciones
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
public class Cliente {

    /**
     * Identificador único del cliente.
     *
     * <p>Generado automáticamente mediante la estrategia
     * {@link GenerationType#IDENTITY} al persistir la entidad.</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_cliente;

    /**
     * Nombre del cliente.
     *
     * <p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     * <p>No puede superar los 40 caracteres.</p>
     */
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 40, message = "El nombre no puede superar los 40 caracteres")
    private String nombre;

    /**
     * Apellido del cliente.
     *
     * <p>No puede estar vacío y es requerido para el registro de la entidad.</p>
     * <p>No puede superar los 40 caracteres.</p>
     */
    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 40, message = "El apellido no puede superar los 40 caracteres")
    private String apellido;

    /**
     * Número de documento del cliente.
     *
     * <p>Campo obligatorio dentro del sistema.</p>
     */
    @NotBlank(message = "El número de documento es obligatorio")
    private String documento;

    /**
     * Lista de ventas asociados al cliente.
     *
     * <p>Representa la relación entre el cliente y las compras que ha realizado
     * dentro del sistema de gestión de ventas.</p>
     *
     * <p>Cada elemento de la lista corresponde a un registro de {@link Venta},
     * que contiene la información sobre las compras que ha realizado un cliente.</p>
     *
     * <p>Esta relación se define como <strong>uno a muchos</strong> desde el cliente hacia las ventas,
     * indicando que un cliente puede tener múltiples compras registradas.</p>
     *
     * <p>Se utiliza la anotación {@code @JsonIgnore} para evitar la serialización recursiva
     * durante la conversión a JSON, ya que la entidad {@link Venta} también
     * mantiene una referencia al cliente.</p>
     */
    @OneToMany(mappedBy = "unCliente")
    @JsonIgnore
    private List<Venta> ventas;

}
