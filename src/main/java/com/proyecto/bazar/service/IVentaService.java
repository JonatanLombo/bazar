package com.proyecto.bazar.service;

import java.util.List;
import com.proyecto.bazar.dto.VentaEditDTO;
import com.proyecto.bazar.dto.VentaInfoDTO;
import com.proyecto.bazar.dto.VentaDTO;

public interface IVentaService {

    //Creación de ventas
    public void saveVentas(VentaDTO vendeDTO);

    //Traer todas los ventas
    public List<VentaInfoDTO> getVentas();

    // Traer una sola venta
    public VentaInfoDTO findVenta(Long id);

    // Trae los productos de una venta
    public VentaInfoDTO productosVenta(Long id);

    // Eliminar una solo venta
    public boolean deleteVenta(Long id);

    // Modificar venta 
    public VentaInfoDTO editVenta(Long id, VentaEditDTO ventaEditDTO);

}
