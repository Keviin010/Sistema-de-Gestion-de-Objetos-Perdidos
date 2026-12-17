package com.objetos.perdidos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ObjetoRequest(@NotBlank @Size(max = 255) String descripcion,
                            @NotNull Long categoriaId,
                            @NotNull Long ubicacionId,
                            @NotNull @PastOrPresent LocalDate fechaEncontrado) {
}
