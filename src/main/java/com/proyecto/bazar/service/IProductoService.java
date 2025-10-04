package com.proyecto.bazar.service;

import java.util.List;
import com.proyecto.bazar.model.Producto;

public interface IProductoService {

    //Creación de productos
    public void saveProductos(Producto produc);

    //Traer todos los productos
    public List<Producto> getProductos();

    //Traer los productos escasos
    public List<Producto> getProductosEscasos();

    // Traer un solo producto
    public Producto findProducto(Long id);

    // Eliminar un solo producto
    public void deleteProducto(Long id);

    // Modificar producto 
    public void editProducto(Producto produc);

}
