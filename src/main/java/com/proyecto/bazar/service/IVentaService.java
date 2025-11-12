package com.proyecto.bazar.service;

import java.util.List;
import com.proyecto.bazar.dto.VentaEditDTO;
import com.proyecto.bazar.dto.VentaInfoDTO;
import com.proyecto.bazar.dto.VentaDTO;
import com.proyecto.bazar.model.Cliente;
import com.proyecto.bazar.model.Producto;
import com.proyecto.bazar.model.Venta;

/**
 * Interfaz que define las operaciones del servicio relacionadas con la entidad {@link Venta}.
 *
 * <p>Proporciona los métodos necesarios para gestionar el ciclo de vida de las ventas,
 * incluyendo la creación, consulta, actualización y eliminación de registros.</p>
 *
 * <p>Su implementación concreta delega las operaciones de persistencia al repositorio correspondiente
 * y aplica la lógica de negocio necesaria antes de interactuar con la base de datos, asegurando
 * la integridad y consistencia de las relaciones entre {@link Producto} y {@link Cliente}.</p>
 *
 */
public interface IVentaService {

    /**
     * Crea una nueva venta en el sistema.
     *
     * <p>Utiliza los datos proporcionados en la {@link VentaDTO} para registrar una nueva venta,
     * asociando un cliente con una lista de productos.</p>
     *
     * @param vendeDTO objeto que contiene los datos necesarios para la creación de la venta.
     */
    public void saveVentas(VentaDTO vendeDTO);

    /**
     * Obtiene la lista completa de una venta registrada.
     *
     * <p>Devuelve todas las ventas almacenadas en el sistema</p>
     *
     * @return una lista de objetos {@link VentaInfoDTO} que representan las ventas existentes.
     */
    public List<VentaInfoDTO> getVentas();

    /**
     * Busca una venta específica según su identificador.
     *
     * <p>Permite consultar la información detallada de una venta existente.</p>
     *
     * @param id identificador único de la venta a buscar.
     * @return un objeto {@link VentaInfoDTO} con la información de la venta encontrada,
     *         o {@code null} si no existe.
     */
    public VentaInfoDTO findVenta(Long id);

    /**
     * Obtiene la lista completa de los productos de una venta.
     *
     * <p>Devuelve todos los productos de una venta almacenada en el sistema</p>
     *
     * @param id identificador único de la venta a buscar.
     * @return un objeto {@link VentaInfoDTO} con la información de los productos de la venta encontrada,
     *         o {@code null} si no existe.
     */
    public VentaInfoDTO productosVenta(Long id);

    /**
     * Elimina una venta del sistema según su identificador.
     *
     * @param id identificador único de la venta a eliminar.
     */
    public boolean deleteVenta(Long id);

    /**
     * Modifica la información de una venta existente.
     *
     * <p>Permite actualizar la información de una venta registrada.</p>
     *
     * @param id identificador único de la venta a modificar.
     * @param ventaEditDTO objeto {@link VentaEditDTO} que contiene los nuevos valores a actualizar.
     * @return la venta actualizada representada como {@link VentaEditDTO}.
     */
    public VentaInfoDTO editVenta(Long id, VentaEditDTO ventaEditDTO);

}
