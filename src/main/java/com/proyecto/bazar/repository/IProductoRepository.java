package com.proyecto.bazar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.proyecto.bazar.model.Producto;

/**
 * Repositorio JPA para la entidad {@link Producto}.
 *
 * <p>Extiende la interfaz {@link JpaRepository} de Spring Data JPA,
 * proporcionando operaciones CRUD y consultas personalizadas sobre la entidad {@code Producto}.</p>
 *
 * <p>Esta interfaz actúa como la capa de acceso a datos (DAO) dentro del
 * sistema de gestión de ventas, encargada de la persistencia y recuperación
 * de información de los usuarios registrados.</p>
 */
@Repository
public interface IProductoRepository extends JpaRepository<Producto, Long> {

}
