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
import org.springframework.web.server.ResponseStatusException;

/**
 * Servicio que implementa la lógica de negocio asociada a la entidad {@link Producto}.
 *
 * <p>Esta clase actúa como intermediaria entre el controlador y el repositorio,
 * gestionando la creación, consulta, modificación y eliminación de ventas dentro del
 * sistema de gestión de ventas.</p>
 */
@Service
public class VentaService implements IVentaService {

    @Autowired
    private IVentaRepository vendeRepo;
    @Autowired
    private IProductoRepository producRepo;
    @Autowired
    private IClienteRepository clienRepo;


    /**
     * Registra una nueva venta en el sistema.
     *
     * @param vendeDTO objeto {@link VentaDTO} con los datos necesarios para la creación de la venta.
     */
    @Override
    public void saveVentas(VentaDTO vendeDTO) {
        Venta venta = new Venta();
        venta.setFecha_venta(vendeDTO.getFecha_venta());    
        venta.setTotal(vendeDTO.getTotal());

        List<Producto> listaProductos = producRepo.findAllById(vendeDTO.getProductosId());
        venta.setListaProductos(listaProductos);

        Cliente clien = clienRepo.findById(vendeDTO.getClienteId()).orElse(null);
        venta.setUnCliente(clien);

        vendeRepo.save(venta);

        //Actualiza la lista de productos disponibles restando 1
        for(Producto produc : listaProductos){
            Double stockDispo = produc.getCantidad_disponible();
            produc.setCantidad_disponible(stockDispo - 1);
            producRepo.save(produc);
        }
    }

    /**
     * Recupera la lista completa de las ventas registradas.
     *
     * <p>Convierte cada entidad {@link Venta} en un objeto {@link VentaInfoDTO}
     * para ser utilizado en las respuestas del controlador.</p>
     *
     * @return lista de préstamos existentes representados como {@link VentaInfoDTO}.
     */
    @Override
    public List<VentaInfoDTO> getVentas(){
        List<Venta> listaVentas = vendeRepo.findAll();
        List <VentaInfoDTO> listaDTO = new ArrayList<>();

        for(Venta vende: listaVentas){
            listaDTO.add(this.convertirDTO(vende));
        }
        return listaDTO;
    }

    /**
     * Busca una venta específica según su identificador.
     *
     * <p>Si no se encuentra la venta, retorna {@code null} para manejo adecuado
     * mediante {@code ResponseEntity} en la capa controladora.</p>
     *
     * @param id identificador único del venta.
     * @return objeto {@link VentaInfoDTO} con la información del venta, o {@code null} si no existe.
     */
    @Override
    public VentaInfoDTO findVenta(Long id) {
        Venta vende = vendeRepo.findById(id).orElse(null);
        if(vende == null){
            return null;
        }
        return this.convertirDTO(vende);
    }


    /**
     * Busca los productos de una venta específica según su identificador.
     *
     * <p>Si no se encuentra la venta, retorna {@code null} para manejo adecuado
     * mediante {@code ResponseEntity} en la capa controladora.</p>
     *
     * @param id identificador único del venta.
     * @return objeto {@link VentaInfoDTO} con la información de la venta, o {@code null} si no existe.
     */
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


    /**
     * Elimina una venta existente.
     *
     * @param id identificador único del venta a eliminar.
     */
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

    /**
     * Modifica los datos de una venta existente.
     *
     *
     * @param id identificador único de la venta a modificar.
     * @param vendeEditDTO objeto {@link VentaEditDTO} con los nuevos valores a actualizar.
     * @return la venta actualizada representada como {@link VentaEditDTO}, o {@code null} si no existe.
     */
    @Override
    public VentaInfoDTO editVenta(Long id, VentaEditDTO vendeEditDTO) {
        Venta vent = vendeRepo.findById(id).orElse(null);

        if(vent == null){
            return null;
        }

        vent.setFecha_venta(vendeEditDTO.getFecha_venta());
        vent.setTotal(vendeEditDTO.getTotal());
        Venta ventaActualizada = vendeRepo.save(vent);
        return this.convertirDTO(ventaActualizada);
    }


    //-----------------------------------------------------------------

    /**
     * Convierte una entidad {@link Venta} en su representación {@link VentaInfoDTO}.
     *
     * <p>Este método se utiliza internamente para preparar los datos que serán expuestos
     * a través de la capa de presentación. Incluye la información de la venta.</p>
     *
     * @param vende entidad {@link Venta} a convertir.
     * @return objeto {@link VentaInfoDTO} con los datos de la venta.
     */
    public VentaInfoDTO convertirDTO(Venta vende){
        VentaInfoDTO vendeDTO = new VentaInfoDTO();

        vendeDTO.setCodigo_venta(vende.getCodigo_venta());
        vendeDTO.setFecha_venta(vende.getFecha_venta());
        vendeDTO.setTotal(vende.getTotal());
        vendeDTO.setNombreCliente(vende.getUnCliente().getNombre()+ " "+ vende.getUnCliente().getApellido());

        List<String> nomProduc = new ArrayList<>();
        for(Producto produc : vende.getListaProductos()){
            nomProduc.add(produc.getNombre());
        }
        vendeDTO.setProductos(nomProduc);
        //Agregar valores a la lista
        return vendeDTO;
    } 

}


