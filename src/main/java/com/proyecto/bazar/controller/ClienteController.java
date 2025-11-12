package com.proyecto.bazar.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.proyecto.bazar.model.Cliente;
import com.proyecto.bazar.service.IClienteService;

/**
 * Controlador REST responsable de gestionar las operaciones CRUD
 * relacionadas con la entidad {@link Cliente}.
 *
 * <p>Esta clase actúa como punto de entrada para las solicitudes HTTP
 * dirigidas a la gestión de usuarios, delegando la lógica de negocio en el
 * servicio {@link IClienteService}.</p>
 *
 * <p>Proporciona métodos para crear, consultar, actualizar y eliminar
 * registros de usuarios, retornando respuestas HTTP adecuadas según el
 * resultado de cada operación.</p>
 *
 */
@RestController
public class ClienteController {

    @Autowired
    private IClienteService clienServ;

    /**
     * Crea un nuevo cliente en el sistema.
     *
     * @param clien objeto {@link Cliente} con los datos del cliente a registrar.
     */
    @PostMapping("/clientes/crear")
    public String saveCliente(@RequestBody Cliente clien){
        clienServ.saveClientes(clien);
        return "Cliente creado exitosamente";
    }

    /**
     * Obtiene la lista de todos los clientes registrados.
     */
    @GetMapping("/clientes/traer")
    public List<Cliente> getClientes(){
        return clienServ.getClientes();
    }

    /**
     * Busca un cliente por su identificador único.
     *
     * @param id identificador del cliente a consultar.
     */
    @GetMapping("/clientes/traer/{id}")
    public Cliente findCliente(@PathVariable Long id){
        return clienServ.findCliente(id);
    }

    /**
     * Elimina un cliente existente.
     *
     * @param id identificador del cliente a eliminar.
     */
    @DeleteMapping("/clientes/eliminar/{id}")
    public String deleteCliente(@PathVariable Long id){
        clienServ.deleteCliente(id);
        return "Cliente eliminado correctamente";
    }

    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param clien objeto {@link Cliente} con los nuevos valores a actualizar.
     */
    @PutMapping("/clientes/editar")
    public Cliente editCliente(@RequestBody Cliente clien){
        clienServ.editCliente(clien);
        return this.findCliente(clien.getId_cliente());
    }

}
