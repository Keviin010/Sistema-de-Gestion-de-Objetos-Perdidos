package com.objetos.perdidos.controller;

import com.objetos.perdidos.dto.ObjetoRequest;
import com.objetos.perdidos.dto.ObjetoResponse;
import com.objetos.perdidos.model.EstadoObjeto;
import com.objetos.perdidos.service.ObjetoService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/objetos")
public class ObjetoController {

    private final ObjetoService servicio;

    public ObjetoController(ObjetoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<ObjetoResponse> buscar(
            @RequestParam(required = false) EstadoObjeto estado,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long ubicacionId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return servicio.buscar(estado, categoriaId, ubicacionId, desde, hasta);
    }

    @GetMapping("/{id}")
    public ObjetoResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ObjetoResponse registrar(@Valid @RequestBody ObjetoRequest datos) {
        return servicio.registrar(datos);
    }

    @PatchMapping("/{id}/custodia")
    public ObjetoResponse ponerEnCustodia(@PathVariable Long id) {
        return servicio.ponerEnCustodia(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
