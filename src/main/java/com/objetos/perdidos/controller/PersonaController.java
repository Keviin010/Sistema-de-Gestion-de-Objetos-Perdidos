package com.objetos.perdidos.controller;

import com.objetos.perdidos.dto.PersonaRequest;
import com.objetos.perdidos.model.Persona;
import com.objetos.perdidos.service.PersonaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    private final PersonaService servicio;

    public PersonaController(PersonaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Persona> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Persona obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Persona crear(@Valid @RequestBody PersonaRequest datos) {
        return servicio.crear(datos);
    }

    @PutMapping("/{id}")
    public Persona actualizar(@PathVariable Long id, @Valid @RequestBody PersonaRequest datos) {
        return servicio.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
