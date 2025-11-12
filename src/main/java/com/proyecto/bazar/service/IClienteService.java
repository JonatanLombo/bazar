package com.proyecto.bazar.service;

import java.util.List;
import com.proyecto.bazar.model.Cliente;

/**
 * Interfaz que define las operaciones del servicio relacionadas con la entidad {@link Cliente}.
 *
 * <p>Proporciona los métodos necesarios para gestionar el ciclo de vida de los clientes,
 * incluyendo creación, consulta, actualización y eliminación de registros.</p>
 *
 * <p>Su implementación concreta delega la persistencia en el repositorio correspondiente
 * y aplica la lógica de negocio necesaria antes de interactuar con la base de datos.</p>
 */
public interface IClienteService {

    /**
     * Crea un nuevo registro de cliente.
     *
     * <p>Valida los datos del objeto recibido antes de persistirlo.</p>
     *
     * @param clien objeto {@link Cliente} que contiene los datos a guardar.
     */
    public void saveClientes(Cliente clien);

    /**
     * Obtiene la lista completa de clientes registrados en el sistema.
     *
     * @return una lista de objetos {@link Cliente}.
     */
    public List<Cliente> getClientes();

    /**
     * Busca un cliente por su identificador único.
     *
     * @param id identificador del cliente a buscar.
     */
    public Cliente findCliente(Long id);

    /**
     * Elimina el registro de un cliente existente.
     *
     * @param id identificador único del cliente a eliminar.
     */
    public void deleteCliente(Long id);

    /**
     * Actualiza los datos de un cliente existente en el sistema.
     *
     * <p>Este método permite modificar los campos de un cliente previamente registrado.
     * Solo se actualizan los atributos que contengan nuevos valores, manteniendo el resto sin cambios.</p>
     *
     * @param clien objeto {@link Cliente} que contiene la información actualizada del cliente.
     */
    public void editCliente(Cliente clien);

}
