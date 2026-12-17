package com.objetos.perdidos.dto;

import com.objetos.perdidos.model.EstadoReclamo;
import com.objetos.perdidos.model.Reclamo;

import java.time.LocalDate;

public record ReclamoResponse(Long id, Long objetoId, String objeto, Long personaId, String persona,
                              LocalDate fechaReclamo, EstadoReclamo estado, LocalDate fechaResolucion) {

    public static ReclamoResponse de(Reclamo r) {
        return new ReclamoResponse(r.getId(), r.getObjeto().getId(), r.getObjeto().getDescripcion(),
                r.getPersona().getId(), r.getPersona().getNombre(),
                r.getFechaReclamo(), r.getEstado(), r.getFechaResolucion());
    }
}
