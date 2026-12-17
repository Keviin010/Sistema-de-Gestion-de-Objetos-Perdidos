package com.objetos.perdidos.dto;

import com.objetos.perdidos.model.TipoPersona;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PersonaRequest(@NotBlank @Size(max = 150) String nombre,
                             @NotBlank @Size(max = 30) String telefono,
                             @NotBlank @Email @Size(max = 150) String email,
                             @NotNull TipoPersona tipo) {
}
