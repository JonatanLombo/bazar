package com.proyecto.bazar.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.proyecto.bazar.model.Cliente;
import com.proyecto.bazar.repository.IClienteRepository;

/**
 * Servicio que implementa las operaciones de negocio relacionadas con la entidad {@link Cliente}.
 *
 * <p>Esta clase actúa como capa intermedia entre el controlador y el repositorio,
 * gestionando la lógica necesaria para la creación, consulta, edición y eliminación
 * de clientes dentro del sistema de gestión ventas.</p>
 *
 * <p>Delegando la persistencia en {@link IClienteRepository}, garantiza la integridad
 * de los datos y centraliza las reglas de negocio aplicables a la entidad {@code Cliente}.</p>
 *
 */
@Service
public class ClienteService implements IClienteService {

    @Autowired
    private IClienteRepository clienRepo;

    /**
     * Registra un nuevo cliente en el sistema.
     *
     * @param clien objeto {@link Cliente} que contiene los datos del nuevo cliente a registrar.
     */
    @Override
    public void saveClientes(Cliente clien) {
        clienRepo.save(clien);
    }

    /**
     * Obtiene la lista completa de clientes registrados.
     *
     * @return una lista de objetos {@link Cliente}.
     */
    @Override
    public List<Cliente> getClientes() {
        List<Cliente> listaClientes = clienRepo.findAll();
        return listaClientes;
    }

    /**
     * Busca un cliente específico por su identificador único.
     *
     * @param id identificador del cliente.
     * @return el objeto {@link Cliente} correspondiente.
     */
    @Override
    public Cliente findCliente(Long id) {
        Cliente clien = clienRepo.findById(id).orElse(null);
        return clien;
    }

    /**
     * Elimina un cliente del sistema según su identificador.
     *
     * @param id identificador del cliente a eliminar.
     */
    @Override
    public void deleteCliente(Long id) {
        clienRepo.deleteById(id);
    }

    /**
     * Actualiza un cliente en el sistema.
     *
     * @param clien objeto {@link Cliente} que contiene los nuevos datos del cliente.
     */
    @Override
    public void editCliente(Cliente clien) {
        this.saveClientes(clien);
    }

    

    

    

    
}
