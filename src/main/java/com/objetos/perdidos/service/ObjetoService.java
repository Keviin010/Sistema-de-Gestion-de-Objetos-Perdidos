package com.objetos.perdidos.service;

import com.objetos.perdidos.dto.ObjetoRequest;
import com.objetos.perdidos.dto.ObjetoResponse;
import com.objetos.perdidos.exception.RecursoNoEncontradoException;
import com.objetos.perdidos.exception.ReglaNegocioException;
import com.objetos.perdidos.model.Categoria;
import com.objetos.perdidos.model.EstadoObjeto;
import com.objetos.perdidos.model.Objeto;
import com.objetos.perdidos.model.Ubicacion;
import com.objetos.perdidos.repository.CategoriaRepository;
import com.objetos.perdidos.repository.ObjetoRepository;
import com.objetos.perdidos.repository.ReclamoRepository;
import com.objetos.perdidos.repository.UbicacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ObjetoService {

    private final ObjetoRepository objetos;
    private final CategoriaRepository categorias;
    private final UbicacionRepository ubicaciones;
    private final ReclamoRepository reclamos;

    public ObjetoService(ObjetoRepository objetos, CategoriaRepository categorias,
                         UbicacionRepository ubicaciones, ReclamoRepository reclamos) {
        this.objetos = objetos;
        this.categorias = categorias;
        this.ubicaciones = ubicaciones;
        this.reclamos = reclamos;
    }

    @Transactional(readOnly = true)
    public List<ObjetoResponse> buscar(EstadoObjeto estado, Long categoriaId, Long ubicacionId,
                                       LocalDate desde, LocalDate hasta) {
        return objetos.buscar(estado, categoriaId, ubicacionId, desde, hasta)
                .stream().map(ObjetoResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public ObjetoResponse obtener(Long id) {
        return ObjetoResponse.de(buscarPorId(id));
    }

    public ObjetoResponse registrar(ObjetoRequest datos) {
        Categoria categoria = categorias.findById(datos.categoriaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la categoría " + datos.categoriaId()));
        Ubicacion ubicacion = ubicaciones.findById(datos.ubicacionId())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la ubicación " + datos.ubicacionId()));
        Objeto objeto = new Objeto(datos.descripcion(), categoria, ubicacion, datos.fechaEncontrado());
        return ObjetoResponse.de(objetos.save(objeto));
    }

    public ObjetoResponse ponerEnCustodia(Long id) {
        Objeto objeto = buscarPorId(id);
        objeto.ponerEnCustodia();
        return ObjetoResponse.de(objeto);
    }

    public void eliminar(Long id) {
        Objeto objeto = buscarPorId(id);
        if (reclamos.existsByObjetoId(id)) {
            throw new ReglaNegocioException("No se puede eliminar: tiene reclamos en el historial");
        }
        objetos.delete(objeto);
    }

    private Objeto buscarPorId(Long id) {
        return objetos.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el objeto " + id));
    }
}
