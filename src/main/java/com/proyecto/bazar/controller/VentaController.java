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

/**
 * Controlador REST responsable de gestionar las operaciones relacionadas con las ventas.
 *
 * <p>Esta clase expone los métodos necesarios para administrar el ciclo de vida
 * de las ventas dentro del sistema de gestión de ventas, incluyendo la
 * creación, consulta, actualización y eliminación de registros.</p>
 *
 * <p>El controlador delega la lógica de negocio en la capa de servicio
 * representada por {@link IVentaService}, manejando además las respuestas
 * HTTP y los códigos de estado apropiados para cada operación.</p>
 */
@RestController
public class VentaController {

    @Autowired
    private IVentaService vendeServ;

    /**
     * Registra una nueva venta en el sistema.
     *
     * @param vendeDTO objeto {@link VentaDTO} con los datos necesarios
     *                 para crear una venta.
     * @return una respuesta con estado {@code 201 Created} si se crea correctamente,
     *         o un código de error según el tipo de excepción capturada.
     */
    @PostMapping("/ventas/crear")
    public ResponseEntity<?> saveVenta(@RequestBody VentaDTO vendeDTO){
        try {
            vendeServ.saveVentas(vendeDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body("Venta exitosa");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al crear la venta" + e.getMessage());
        }
    }

    /**
     * Obtiene la lista de todas las ventas registradas en el sistema.
     *
     * @return una lista de objetos {@link VentaInfoDTO} con información de las ventas,
     *         o un mensaje indicando que no existen registros si la lista está vacía.
     */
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

    /**
     * Busca una venta específica por su identificador único.
     *
     * @param id identificador del venta a consultar.
     * @return la venta correspondiente en formato {@link VentaInfoDTO} y estado {@code 200 OK},
     *         o {@code 404 Not Found} si no existe el registro.
     */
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

    /**
     * Busca los productos de una venta específica por su identificador único.
     *
     * @param id identificador del venta a consultar.
     * @return la venta correspondiente en formato {@link VentaInfoDTO} y estado
     * {@code 404 Not Found} si no existe el registro.
     */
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

    /**
     * Elimina una venta existente del sistema.
     *
     * @param id identificador del venta a eliminar.
     * @return una respuesta con estado {@code 200 OK} si se elimina correctamente,
     *         o un mensaje de error si ocurre una excepción.
     */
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

    /**
     * Modifica los datos de una venta existente.
     *
     * @param id identificador de la venta a modificar.
     * @param vendeEditDTO objeto {@link VentaEditDTO} con los nuevos valores a actualizar.
     * @return una respuesta con el venta actualizado y estado {@code 404 Not Found}, si no se encuentra la venta.
     */
    @PutMapping("/ventas/editar/{id}")
    public ResponseEntity<?> editVenta(@PathVariable Long id, @RequestBody VentaEditDTO vendeEditDTO){ 
        
        VentaInfoDTO ventaActualizada = vendeServ.editVenta(id, vendeEditDTO); 
        if(ventaActualizada == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontró la venta con Id "+id);
        }

        return ResponseEntity.ok(ventaActualizada);
    }

}
