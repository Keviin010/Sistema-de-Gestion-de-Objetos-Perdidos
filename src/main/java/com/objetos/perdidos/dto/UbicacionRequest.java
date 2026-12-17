package com.objetos.perdidos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UbicacionRequest(@NotBlank @Size(max = 100) String nombre,
                               @NotBlank @Size(max = 50) String tipoLugar) {
}
