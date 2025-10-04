package com.proyecto.bazar.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.proyecto.bazar.model.Producto;
import com.proyecto.bazar.repository.IProductoRepository;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private IProductoRepository producRepo;

    //Creación de Productos
    @Override
    public void saveProductos(Producto produc) {
        producRepo.save(produc);
    }

    //Traer todos los Productos
    @Override
    public List<Producto> getProductos() {
        List<Producto> listaProductos = producRepo.findAll();
        return listaProductos;
    }

    // Trae los productos cuya disponibilidad sea inferior 5
    @Override
    public List<Producto> getProductosEscasos() {
        // Trae todos los productos
        List<Producto> listaProductos = this.getProductos();

        // Nueva lista de escasos
        List<Producto> listaEscasos = new ArrayList<Producto>();
        for(Producto produc: listaProductos){
            if(produc.getCantidad_disponible() <5){
                listaEscasos.add(produc);
            }
        }
        // Confirma si está vacia la lista
        if(listaEscasos.isEmpty()){
            return Collections.emptyList();
        }
        else{
            return listaEscasos;
        }
    }


    // Traer un solo Producto
    @Override
    public Producto findProducto(Long id) {
        Producto produc = producRepo.findById(id).orElse(null);
        return produc;
    }

    // Eliminación de un solo Producto
    @Override
    public void deleteProducto(Long id) {
        producRepo.deleteById(id);
    }

    // Edición de un solo Producto
    @Override
    public void editProducto(Producto produc) {
        this.saveProductos(produc);
    }
    

}
