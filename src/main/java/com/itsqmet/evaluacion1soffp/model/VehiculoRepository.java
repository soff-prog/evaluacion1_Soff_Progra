package com.itsqmet.evaluacion1soffp.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    List<Vehiculo> findByCategoriaAndUnidadesDisponiblesGreaterThan(
            String categoria,
            Integer unidadesDisponibles
    );

    List<Vehiculo> findByPrecioPorDiaBetweenOrderByPrecioPorDiaAsc(
            Double precioMin,
            Double precioMax
    );

    List<Vehiculo> findByModeloContainingIgnoreCase(
            String modelo
    );

}