package com.objetos.perdidos.controller;

import com.objetos.perdidos.dto.UbicacionRequest;
import com.objetos.perdidos.model.Ubicacion;
import com.objetos.perdidos.service.CatalogoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ubicaciones")
public class UbicacionController {

    private final CatalogoService servicio;

    public UbicacionController(CatalogoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Ubicacion> listar() {
        return servicio.listarUbicaciones();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ubicacion crear(@Valid @RequestBody UbicacionRequest datos) {
        return servicio.crearUbicacion(datos);
    }
}
