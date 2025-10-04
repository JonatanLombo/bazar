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
import com.proyecto.bazar.dto.VentaDTO;
import com.proyecto.bazar.dto.VentaEditDTO;
import com.proyecto.bazar.dto.VentaInfoDTO;
import com.proyecto.bazar.service.IVentaService;

@RestController
public class VentaController {

    @Autowired
    private IVentaService vendeServ;

    //Endpoint creación de ventas
    @PostMapping("/ventas/crear")
    public ResponseEntity<?> saveVenta(@RequestBody VentaDTO vendeDTO){
        try {
            vendeServ.saveVentas(vendeDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body("Venta exitosa");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al crear la venta" + e.getMessage());
        }
    }

    //Endpoint busqueda de ventas
    @GetMapping("/ventas/traer")
    public ResponseEntity<?> ventasCompletas(){
        List<VentaInfoDTO> ventas = vendeServ.getVentas();
        
        if(ventas.isEmpty()){
            return ResponseEntity.ok("No hay ventas registradas, por favor registre una venta");
        }
        else{
            return ResponseEntity.ok(ventas);
        } 
    }


    //Endpoint busqueda de un venta especifico
    @GetMapping("/ventas/traer/{id}")
    public ResponseEntity<?> findVenta(@PathVariable Long id){
        VentaInfoDTO vendeDTO = vendeServ.findVenta(id);
        if(vendeDTO == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró la venta con Id "+id);
        }
        else{
            return ResponseEntity.ok(vendeDTO);
        }
    }    

    
    //Endpoint busqueda de productos de una venta especifico
    @GetMapping("/ventas/traer/productos/{id}")
    public ResponseEntity<?>  productosVenta(@PathVariable Long id){
        VentaInfoDTO vendeDTO = vendeServ.productosVenta(id);
        
        if(vendeDTO == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró la venta con Id "+id);
        }
        else if(vendeDTO.getProductos().isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("La venta no tiene productos");
        }
        return ResponseEntity.ok(vendeDTO);
    }
    

    //Endpoint eliminación de ventas
    @DeleteMapping("/ventas/eliminar/{id}")
    public ResponseEntity<?> deleteVenta(@PathVariable Long id){
        boolean delete = vendeServ.deleteVenta(id);

        if(delete){
            return ResponseEntity.ok("Venta eliminada exitosamente");
        }
        else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró la venta con Id "+id);
        }
    }


    //Endpoint modificación de venta
    @PutMapping("/ventas/editar/{id}")
    public ResponseEntity<?> editVenta(@PathVariable Long id, @RequestBody VentaEditDTO vendeEditDTO){ 
        
        VentaInfoDTO ventaActualizada = vendeServ.editVenta(id, vendeEditDTO); 
        if(ventaActualizada == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró la venta con Id "+id);
        }

        return ResponseEntity.ok(ventaActualizada);
    }

}
