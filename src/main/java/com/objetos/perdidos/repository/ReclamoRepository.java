package com.objetos.perdidos.repository;

import com.objetos.perdidos.model.EstadoReclamo;
import com.objetos.perdidos.model.Reclamo;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReclamoRepository extends JpaRepository<Reclamo, Long> {

    @EntityGraph(attributePaths = {"objeto", "persona"})
    List<Reclamo> findAllByOrderByIdDesc();

    @EntityGraph(attributePaths = {"objeto", "persona"})
    List<Reclamo> findByEstadoOrderByIdDesc(EstadoReclamo estado);

    List<Reclamo> findByObjetoIdAndEstado(Long objetoId, EstadoReclamo estado);

    boolean existsByObjetoId(Long objetoId);

    boolean existsByPersonaId(Long personaId);

    boolean existsByObjetoIdAndPersonaIdAndEstado(Long objetoId, Long personaId, EstadoReclamo estado);
}
