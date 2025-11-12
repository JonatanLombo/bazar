package com.proyecto.bazar.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.proyecto.bazar.model.Producto;
import com.proyecto.bazar.service.IProductoService;

/**
 * Controlador REST responsable de gestionar las operaciones CRUD
 * relacionadas con la entidad {@link Producto}.
 *
 * <p>Esta clase actúa como punto de entrada para las solicitudes HTTP
 * dirigidas a la gestión de productos, delegando la lógica de negocio en el
 * servicio {@link IProductoService}.</p>
 *
 * <p>Proporciona métodos para crear, consultar, actualizar y eliminar
 * registros de productos, retornando respuestas HTTP adecuadas según el
 * resultado de cada operación.</p>
 *
 */
@RestController
public class ProductoController {

    @Autowired
    private IProductoService producServ;


    /**
     * Crea un nuevo producto en el sistema.
     *
     * @param produc objeto {@link Producto} con los datos del producto a registrar.
     */
    @PostMapping("/productos/crear")
    public String saveProducto(@RequestBody Producto produc){
        producServ.saveProductos(produc);
        return "Producto creado exitosamente";
    }


    /**
     * Obtiene la lista de todos los productos registrados.
     */
    @GetMapping("/productos/traer")
    public List<Producto> getProductos(){
        return producServ.getProductos();
    }


    /**
     * Obtiene la lista de todos los productos con menos de 5 unidades en stock.
     */
    @GetMapping("/productos/traer/escasos")
    public ResponseEntity<?> getProductosEscasos(){
        List<Producto> listaEscasos = producServ.getProductosEscasos();

        if(listaEscasos.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No hay productos con Stock interior a 5");
        }
        return ResponseEntity.ok(listaEscasos);
    }


    /**
     * Busca un producto por su identificador único.
     *
     * @param id identificador del producto a consultar.
     */
    @GetMapping("/productos/traer/{id}")
    public Producto findProducto(@PathVariable Long id){
        return producServ.findProducto(id);
    }


    /**
     * Elimina un producto existente.
     *
     * @param id identificador del producto a eliminar.
     */
    @DeleteMapping("/productos/eliminar/{id}")
    public String deleteProducto(@PathVariable Long id){
        producServ.deleteProducto(id);
        return "Producto eliminado correctamente";
    }


    /**
     * Actualiza los datos de un producto existente.
     *
     * @param produc objeto {@link Producto} con los nuevos valores a actualizar.
     */
    @PutMapping("/productos/editar")
    public Producto editProducto(@RequestBody Producto produc){
        producServ.editProducto(produc);
        return this.findProducto(produc.getCodigo_producto());
    }

}
