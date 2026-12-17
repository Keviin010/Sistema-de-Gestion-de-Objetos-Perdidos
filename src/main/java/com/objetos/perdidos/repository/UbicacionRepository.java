package com.objetos.perdidos.repository;

import com.objetos.perdidos.model.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UbicacionRepository extends JpaRepository<Ubicacion, Long> {

    boolean existsByNombreIgnoreCase(String nombre);
}
