package com.proyecto.bazar.service;

import java.util.List;
import com.proyecto.bazar.model.Cliente;

public interface IClienteService {

    //Creación de clientes
    public void saveClientes(Cliente clien);

    //Traer todos los clientes
    public List<Cliente> getClientes();

    // Traer un solo cliente
    public Cliente findCliente(Long id);

    // Eliminar un solo cliente
    public void deleteCliente(Long id);

    // Modificar cliente 
    public void editCliente(Cliente clien);

}
