package com.objetos.perdidos.controller;

import com.objetos.perdidos.dto.CategoriaRequest;
import com.objetos.perdidos.model.Categoria;
import com.objetos.perdidos.service.CatalogoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CatalogoService servicio;

    public CategoriaController(CatalogoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Categoria> listar() {
        return servicio.listarCategorias();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria crear(@Valid @RequestBody CategoriaRequest datos) {
        return servicio.crearCategoria(datos);
    }
}
