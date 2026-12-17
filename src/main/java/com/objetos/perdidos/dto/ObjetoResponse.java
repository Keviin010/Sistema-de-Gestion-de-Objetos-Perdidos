package com.objetos.perdidos.dto;

import com.objetos.perdidos.model.EstadoObjeto;
import com.objetos.perdidos.model.Objeto;

import java.time.LocalDate;

public record ObjetoResponse(Long id, String descripcion, String categoria, String ubicacion,
                             LocalDate fechaEncontrado, EstadoObjeto estado) {

    public static ObjetoResponse de(Objeto o) {
        return new ObjetoResponse(o.getId(), o.getDescripcion(), o.getCategoria().getNombre(),
                o.getUbicacion().getNombre(), o.getFechaEncontrado(), o.getEstado());
    }
}
