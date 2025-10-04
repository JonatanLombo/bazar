package com.proyecto.bazar.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.proyecto.bazar.dto.VentaEditDTO;
import com.proyecto.bazar.dto.VentaInfoDTO;
import com.proyecto.bazar.dto.VentaDTO;
import com.proyecto.bazar.model.Cliente;
import com.proyecto.bazar.model.Producto;
import com.proyecto.bazar.model.Venta;
import com.proyecto.bazar.repository.IClienteRepository;
import com.proyecto.bazar.repository.IProductoRepository;
import com.proyecto.bazar.repository.IVentaRepository;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private IVentaRepository vendeRepo;
    @Autowired
    private IProductoRepository producRepo;
    @Autowired
    private IClienteRepository clienRepo;


    //Creación de ventas
    @Override
    public void saveVentas(VentaDTO vendeDTO) {
        // Traemos los datos de venta
        Venta venta = new Venta();
        venta.setFecha_venta(vendeDTO.getFecha_venta());    
        venta.setTotal(vendeDTO.getTotal());    

        // Traemos el objeto producto
        List<Producto> listaProductos = producRepo.findAllById(vendeDTO.getProductosId());
        venta.setListaProductos(listaProductos);

        // Traemos el objeto cliente
        Cliente clien = clienRepo.findById(vendeDTO.getClienteId()).orElse(null);
        venta.setUnCliente(clien);

        // Guardar la busqueda
        vendeRepo.save(venta);

        //Actualiza la lista de productos disponibles restando 1 
        for(Producto produc : listaProductos){
            Double stockDispo = produc.getCantidad_disponible();
            produc.setCantidad_disponible(stockDispo - 1);
            producRepo.save(produc);
        }
    }


    //Traer todas las ventas
    @Override
    public List<VentaInfoDTO> getVentas(){

        List<Venta> listaVentas = vendeRepo.findAll();
        List <VentaInfoDTO> listaDTO = new ArrayList<>();

        for(Venta vende: listaVentas){
            listaDTO.add(this.convertirDTO(vende));
        }
        return listaDTO;
    } 


    // Traer una sola venta
    @Override
    public VentaInfoDTO findVenta(Long id) {

        Venta vende = vendeRepo.findById(id).orElse(null);

        //Retorno para manejo de ResponseEntity
        if(vende == null){
            return null;
        }
        return this.convertirDTO(vende);
    }


    //Trae los productos de una venta
    public VentaInfoDTO productosVenta(Long id){
        Venta vende = vendeRepo.findById(id).orElse(null);

        if (vende == null){
            return null;
        }

        VentaInfoDTO vendeDTO = new VentaInfoDTO();
        vendeDTO.setProductos(new ArrayList<>());
        
        for(Producto produc : vende.getListaProductos()){
            vendeDTO.getProductos().add(produc.getNombre());
        }
        return vendeDTO;
    }


    // Eliminación de una sola venta
    @Override
    public boolean deleteVenta(Long id) {
        if(vendeRepo.existsById(id)){
            vendeRepo.deleteById(id);
            return true;
        }
        else{
            return false;
        }
    }

    // Edición de una sola venta
    @Override
    public VentaInfoDTO editVenta(Long id, VentaEditDTO vendeEditDTO) {
        //Trae el objeto de la venta por Id 
        Venta vent = vendeRepo.findById(id).orElse(null);
        //Retorno para manejo de ResponseEntity
        if(vent == null){
            return null;
        }
        // Editar atributos de venta
        vent.setFecha_venta(vendeEditDTO.getFecha_venta());
        vent.setTotal(vendeEditDTO.getTotal());
        // Guarda el nuevo valor 
        Venta ventaActualizada = vendeRepo.save(vent);   
        //Convierte a DTO el resultado
        return this.convertirDTO(ventaActualizada);
    }


    //-----------------------------------------------------------------

    // Trae los valores de Venta y settea en el DTO de Info
    public VentaInfoDTO convertirDTO(Venta vende){
        VentaInfoDTO vendeDTO = new VentaInfoDTO();
            
        //Atributos de la venta a mostrar
        vendeDTO.setCodigo_venta(vende.getCodigo_venta());
        vendeDTO.setFecha_venta(vende.getFecha_venta());
        vendeDTO.setTotal(vende.getTotal());

        // Atributos del cliente a mostrar
        vendeDTO.setNombreCliente(vende.getUnCliente().getNombre()+ " "+ vende.getUnCliente().getApellido());

        // Atributos del producto a mostrar
        List<String> nomProduc = new ArrayList<>();
        for(Producto produc : vende.getListaProductos()){
            nomProduc.add(produc.getNombre());
        }
        vendeDTO.setProductos(nomProduc);
        //Agregar valores a la lista
        return vendeDTO;
    } 

}


