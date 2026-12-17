package com.objetos.perdidos.dto;

import jakarta.validation.constraints.NotNull;

public record ReclamoRequest(@NotNull Long objetoId, @NotNull Long personaId) {
}
