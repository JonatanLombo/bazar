package com.proyecto.bazar.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.proyecto.bazar.model.Cliente;
import com.proyecto.bazar.repository.IClienteRepository;

@Service
public class ClienteService implements IClienteService {

    @Autowired
    private IClienteRepository clienRepo;

    //Creación de clientes
    @Override
    public void saveClientes(Cliente clien) {
        clienRepo.save(clien);
    }

    //Traer todos los clientes
    @Override
    public List<Cliente> getClientes() {
        List<Cliente> listaClientes = clienRepo.findAll();
        return listaClientes;
    }

    // Traer un solo cliente
    @Override
    public Cliente findCliente(Long id) {
        Cliente clien = clienRepo.findById(id).orElse(null);
        return clien;
    }

    // Eliminación de un solo cliente
    @Override
    public void deleteCliente(Long id) {
        clienRepo.deleteById(id);
    }

    // Edición de un solo cliente
    @Override
    public void editCliente(Cliente clien) {
        this.saveClientes(clien);
    }

    

    

    

    
}
