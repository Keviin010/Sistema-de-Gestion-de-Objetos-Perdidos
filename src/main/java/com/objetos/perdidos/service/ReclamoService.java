package com.objetos.perdidos.service;

import com.objetos.perdidos.dto.ReclamoRequest;
import com.objetos.perdidos.dto.ReclamoResponse;
import com.objetos.perdidos.exception.RecursoNoEncontradoException;
import com.objetos.perdidos.exception.ReglaNegocioException;
import com.objetos.perdidos.model.EstadoObjeto;
import com.objetos.perdidos.model.EstadoReclamo;
import com.objetos.perdidos.model.Objeto;
import com.objetos.perdidos.model.Persona;
import com.objetos.perdidos.model.Reclamo;
import com.objetos.perdidos.repository.ObjetoRepository;
import com.objetos.perdidos.repository.PersonaRepository;
import com.objetos.perdidos.repository.ReclamoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ReclamoService {

    private final ReclamoRepository reclamos;
    private final ObjetoRepository objetos;
    private final PersonaRepository personas;

    public ReclamoService(ReclamoRepository reclamos, ObjetoRepository objetos, PersonaRepository personas) {
        this.reclamos = reclamos;
        this.objetos = objetos;
        this.personas = personas;
    }

    @Transactional(readOnly = true)
    public List<ReclamoResponse> listar(EstadoReclamo estado) {
        List<Reclamo> lista = estado == null
                ? reclamos.findAllByOrderByIdDesc()
                : reclamos.findByEstadoOrderByIdDesc(estado);
        return lista.stream().map(ReclamoResponse::de).toList();
    }

    public ReclamoResponse crear(ReclamoRequest datos) {
        Objeto objeto = objetos.findById(datos.objetoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el objeto " + datos.objetoId()));
        Persona persona = personas.findById(datos.personaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la persona " + datos.personaId()));

        if (objeto.getEstado() != EstadoObjeto.EN_CUSTODIA) {
            throw new ReglaNegocioException("Solo se puede reclamar un objeto EN_CUSTODIA");
        }
        if (reclamos.existsByObjetoIdAndPersonaIdAndEstado(objeto.getId(), persona.getId(), EstadoReclamo.PENDIENTE)) {
            throw new ReglaNegocioException("Esa persona ya tiene un reclamo pendiente por este objeto");
        }
        return ReclamoResponse.de(reclamos.save(new Reclamo(objeto, persona)));
    }

    /** Aprueba el reclamo, entrega el objeto y rechaza los demás reclamos, todo en una transacción. */
    public ReclamoResponse verificar(Long id) {
        Reclamo reclamo = buscarPorId(id);
        reclamo.verificar();
        reclamo.getObjeto().entregar();
        reclamos.findByObjetoIdAndEstado(reclamo.getObjeto().getId(), EstadoReclamo.PENDIENTE).stream()
                .filter(otro -> !otro.getId().equals(id))
                .forEach(Reclamo::rechazar);
        return ReclamoResponse.de(reclamo);
    }

    public ReclamoResponse rechazar(Long id) {
        Reclamo reclamo = buscarPorId(id);
        reclamo.rechazar();
        return ReclamoResponse.de(reclamo);
    }

    private Reclamo buscarPorId(Long id) {
        return reclamos.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el reclamo " + id));
    }
}
