package com.proyecto.bazar.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.proyecto.bazar.model.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.proyecto.bazar.model.Producto;
import com.proyecto.bazar.repository.IProductoRepository;

/**
 * Servicio que implementa las operaciones de negocio relacionadas con la entidad {@link Producto}.
 *
 * <p>Esta clase actúa como capa intermedia entre el controlador y el repositorio,
 * gestionando la lógica necesaria para la creación, consulta, edición y eliminación
 * de productos dentro del sistema de gestión de ventas.</p>
 *
 * <p>Delegando la persistencia en {@link IProductoRepository}, garantiza la integridad
 * de los datos y centraliza las reglas de negocio aplicables a la entidad {@code Producto}.</p>
 *
 */
@Service
public class ProductoService implements IProductoService {

    @Autowired
    private IProductoRepository producRepo;

    /**
     * Registra un nuevo producto en el sistema.
     *
     * <p>Guarda el producto recibido en la base de datos mediante el repositorio.
     *
     * @param produc objeto {@link Producto} que contiene los datos del nuevo producto a registrar.
     */
    @Override
    public void saveProductos(Producto produc) {
        producRepo.save(produc);
    }

    /**
     * Obtiene la lista completa de productos registrados en el sistema.
     *
     * @return una lista de objetos {@link Producto}.
     */
    @Override
    public List<Producto> getProductos() {
        List<Producto> listaProductos = producRepo.findAll();
        return listaProductos;
    }

    /**
     * Obtiene la lista completa de productos registrados en el sistema,
     * cuya disponibilidad sea menor a 5 unidades.
     *
     * @return una lista de objetos {@link Producto}.
     */
    @Override
    public List<Producto> getProductosEscasos() {
        List<Producto> listaProductos = this.getProductos();

        List<Producto> listaEscasos = new ArrayList<Producto>();
        for(Producto produc: listaProductos){
            if(produc.getCantidad_disponible() <5){
                listaEscasos.add(produc);
            }
        }
        if(listaEscasos.isEmpty()){
            return Collections.emptyList();
        }
        else{
            return listaEscasos;
        }
    }

    /**
     * Busca un producto específico según su identificador único.
     *
     * @param id identificador único del producto a buscar.
     * @return el objeto {@link Producto} correspondiente.
     */
    @Override
    public Producto findProducto(Long id) {
        Producto produc = producRepo.findById(id).orElse(null);
        return produc;
    }

    /**
     * Elimina un producto del sistema según su identificador.
     *
     * @param id identificador único del producto a eliminar.
     */
    @Override
    public void deleteProducto(Long id) {
        producRepo.deleteById(id);
    }

    /**
     * Actualiza un producto en el sistema.
     *
     * @param produc objeto {@link Producto} que contiene los nuevos datos del producto.
     */
    @Override
    public void editProducto(Producto produc) {
        this.saveProductos(produc);
    }
    

}
