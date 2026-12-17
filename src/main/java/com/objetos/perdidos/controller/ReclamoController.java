package com.objetos.perdidos.controller;

import com.objetos.perdidos.dto.ReclamoRequest;
import com.objetos.perdidos.dto.ReclamoResponse;
import com.objetos.perdidos.model.EstadoReclamo;
import com.objetos.perdidos.service.ReclamoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reclamos")
public class ReclamoController {

    private final ReclamoService servicio;

    public ReclamoController(ReclamoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<ReclamoResponse> listar(@RequestParam(required = false) EstadoReclamo estado) {
        return servicio.listar(estado);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReclamoResponse crear(@Valid @RequestBody ReclamoRequest datos) {
        return servicio.crear(datos);
    }

    @PatchMapping("/{id}/verificar")
    public ReclamoResponse verificar(@PathVariable Long id) {
        return servicio.verificar(id);
    }

    @PatchMapping("/{id}/rechazar")
    public ReclamoResponse rechazar(@PathVariable Long id) {
        return servicio.rechazar(id);
    }
}
