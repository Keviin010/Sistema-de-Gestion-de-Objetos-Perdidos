package com.objetos.perdidos.service;

import com.objetos.perdidos.dto.PersonaRequest;
import com.objetos.perdidos.exception.RecursoNoEncontradoException;
import com.objetos.perdidos.exception.ReglaNegocioException;
import com.objetos.perdidos.model.Persona;
import com.objetos.perdidos.repository.PersonaRepository;
import com.objetos.perdidos.repository.ReclamoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PersonaService {

    private final PersonaRepository personas;
    private final ReclamoRepository reclamos;

    public PersonaService(PersonaRepository personas, ReclamoRepository reclamos) {
        this.personas = personas;
        this.reclamos = reclamos;
    }

    @Transactional(readOnly = true)
    public List<Persona> listar() {
        return personas.findAll();
    }

    @Transactional(readOnly = true)
    public Persona obtener(Long id) {
        return personas.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la persona " + id));
    }

    public Persona crear(PersonaRequest datos) {
        if (personas.existsByEmailIgnoreCase(datos.email())) {
            throw new ReglaNegocioException("Ya hay una persona con ese correo");
        }
        return personas.save(new Persona(datos.nombre(), datos.telefono(), datos.email(), datos.tipo()));
    }

    public Persona actualizar(Long id, PersonaRequest datos) {
        Persona persona = obtener(id);
        if (personas.existsByEmailIgnoreCaseAndIdNot(datos.email(), id)) {
            throw new ReglaNegocioException("Ya hay una persona con ese correo");
        }
        persona.actualizar(datos.nombre(), datos.telefono(), datos.email(), datos.tipo());
        return persona;
    }

    public void eliminar(Long id) {
        Persona persona = obtener(id);
        if (reclamos.existsByPersonaId(id)) {
            throw new ReglaNegocioException("No se puede eliminar: tiene reclamos en el historial");
        }
        personas.delete(persona);
    }
}
