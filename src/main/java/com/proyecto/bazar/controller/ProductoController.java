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

@RestController
public class ProductoController {

    @Autowired
    private IProductoService producServ;


    //Endpoint creación de productos
    @PostMapping("/productos/crear")
    public String saveProducto(@RequestBody Producto produc){
        producServ.saveProductos(produc);
        return "Producto creado exitosamente";
    }


    //Endpoint busqueda de todos los productos
    @GetMapping("/productos/traer")
    public List<Producto> getProductos(){
        return producServ.getProductos();
    }


    //Endpoint busqueda de productos con stock inferior a 5
    @GetMapping("/productos/traer/escasos")
    public ResponseEntity<?> getProductosEscasos(){
        List<Producto> listaEscasos = producServ.getProductosEscasos();

        if(listaEscasos.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No hay productos con Stock interior a 5");
        }
        return ResponseEntity.ok(listaEscasos);
    }


    //Endpoint busqueda de un producto especifico
    @GetMapping("/productos/traer/{id}")
    public Producto findProducto(@PathVariable Long id){
        return producServ.findProducto(id);
    }


    //Endpoint eliminación de productos
    @DeleteMapping("/productos/eliminar/{id}")
    public String deleteProducto(@PathVariable Long id){
        producServ.deleteProducto(id);
        return "Producto eliminado correctamente";
    }

    
    //Endpoint modificación de Producto
    @PutMapping("/productos/editar")
    public Producto editProducto(@RequestBody Producto produc){
        producServ.editProducto(produc);
        return this.findProducto(produc.getCodigo_producto());
    }

}
