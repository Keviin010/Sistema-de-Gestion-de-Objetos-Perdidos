package com.objetos.perdidos.service;

import com.objetos.perdidos.dto.CategoriaRequest;
import com.objetos.perdidos.dto.UbicacionRequest;
import com.objetos.perdidos.exception.ReglaNegocioException;
import com.objetos.perdidos.model.Categoria;
import com.objetos.perdidos.model.Ubicacion;
import com.objetos.perdidos.repository.CategoriaRepository;
import com.objetos.perdidos.repository.UbicacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CatalogoService {

    private final CategoriaRepository categorias;
    private final UbicacionRepository ubicaciones;

    public CatalogoService(CategoriaRepository categorias, UbicacionRepository ubicaciones) {
        this.categorias = categorias;
        this.ubicaciones = ubicaciones;
    }

    @Transactional(readOnly = true)
    public List<Categoria> listarCategorias() {
        return categorias.findAll();
    }

    public Categoria crearCategoria(CategoriaRequest datos) {
        if (categorias.existsByNombreIgnoreCase(datos.nombre())) {
            throw new ReglaNegocioException("Ya existe esa categoría");
        }
        return categorias.save(new Categoria(datos.nombre()));
    }

    @Transactional(readOnly = true)
    public List<Ubicacion> listarUbicaciones() {
        return ubicaciones.findAll();
    }

    public Ubicacion crearUbicacion(UbicacionRequest datos) {
        if (ubicaciones.existsByNombreIgnoreCase(datos.nombre())) {
            throw new ReglaNegocioException("Ya existe esa ubicación");
        }
        return ubicaciones.save(new Ubicacion(datos.nombre(), datos.tipoLugar()));
    }
}
