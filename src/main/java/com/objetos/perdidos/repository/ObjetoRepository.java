package com.objetos.perdidos.repository;

import com.objetos.perdidos.model.EstadoObjeto;
import com.objetos.perdidos.model.Objeto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ObjetoRepository extends JpaRepository<Objeto, Long> {

    /** Cada filtro es opcional: si llega nulo, no se aplica. */
    @EntityGraph(attributePaths = {"categoria", "ubicacion"})
    @Query("""
            select o from Objeto o
            where (:estado is null or o.estado = :estado)
              and (:categoriaId is null or o.categoria.id = :categoriaId)
              and (:ubicacionId is null or o.ubicacion.id = :ubicacionId)
              and (:desde is null or o.fechaEncontrado >= :desde)
              and (:hasta is null or o.fechaEncontrado <= :hasta)
            order by o.fechaEncontrado desc, o.id desc
            """)
    List<Objeto> buscar(@Param("estado") EstadoObjeto estado,
                        @Param("categoriaId") Long categoriaId,
                        @Param("ubicacionId") Long ubicacionId,
                        @Param("desde") LocalDate desde,
                        @Param("hasta") LocalDate hasta);
}
