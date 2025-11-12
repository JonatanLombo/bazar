package com.proyecto.bazar.service;

import java.util.List;
import com.proyecto.bazar.model.Producto;

/**
 * Interfaz que define las operaciones del servicio relacionadas con la entidad {@link Producto}.
 *
 * <p>Proporciona los métodos necesarios para gestionar el ciclo de vida de los productos,
 * incluyendo creación, consulta, actualización y eliminación de registros.</p>
 *
 * <p>Su implementación concreta delega la persistencia en el repositorio correspondiente
 * y aplica la lógica de negocio necesaria antes de interactuar con la base de datos.</p>
 */
public interface IProductoService {

    /**
     * Crea un nuevo registro de producto.
     *
     * <p>Valida los datos del objeto recibido antes de persistirlo.</p>
     *
     * @param produc objeto {@link Producto} que contiene los datos a guardar.
     */
    public void saveProductos(Producto produc);

    /**
     * Obtiene la lista completa de productos registrados en el sistema.
     *
     * @return una lista de objetos {@link Producto}.
     */
    public List<Producto> getProductos();

    /**
     * Obtiene la lista completa de productos cuya disponibilidad sea inferior 5 en el sistema.
     *
     * @return una lista de objetos {@link Producto}.
     */
    public List<Producto> getProductosEscasos();

    /**
     * Busca un producto por su identificador único.
     *
     * @param id identificador del producto a buscar.
     */
    public Producto findProducto(Long id);

    /**
     * Elimina el registro de un producto existente.
     *
     * @param id identificador único del producto a eliminar.
     */
    public void deleteProducto(Long id);

    /**
     * Actualiza los datos de un producto existente en el sistema.
     *
     * <p>Este método permite modificar los campos de un producto previamente registrado.
     * Solo se actualizan los atributos que contengan nuevos valores, manteniendo el resto sin cambios.</p>
     *
     * @param produc objeto {@link Producto} que contiene la información actualizada del producto.
     */
    public void editProducto(Producto produc);

}
