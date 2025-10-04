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

@RestController
public class ClienteController {

    @Autowired
    private IClienteService clienServ;

    //Endpoint creación de clientes
    @PostMapping("/clientes/crear")
    public String saveCliente(@RequestBody Cliente clien){
        clienServ.saveClientes(clien);
        return "Cliente creado exitosamente";
    }

    //Endpoint busqueda de todos los clientes
    @GetMapping("/clientes/traer")
    public List<Cliente> getClientes(){
        return clienServ.getClientes();
    }

    //Endpoint busqueda de un cliente especifico
    @GetMapping("/clientes/traer/{id}")
    public Cliente findCliente(@PathVariable Long id){
        return clienServ.findCliente(id);
    }

    //Endpoint eliminación de cliente
    @DeleteMapping("/clientes/eliminar/{id}")
    public String deleteCliente(@PathVariable Long id){
        clienServ.deleteCliente(id);
        return "Cliente eliminado correctamente";
    }

    //Endpoint modificación de cliente
    @PutMapping("/clientes/editar")
    public Cliente editCliente(@RequestBody Cliente clien){
        clienServ.editCliente(clien);
        return this.findCliente(clien.getId_cliente());
    }

}
