package com.proyecto.bazar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.proyecto.bazar.model.Venta;

@Repository
public interface IVentaRepository extends JpaRepository<Venta, Long> {

    

}
