package com.alura.rggt.foroalura.domain.curso.dto;

import com.alura.rggt.foroalura.domain.curso.Categoria;
import jakarta.validation.constraints.*;

public record CrearCursoDTO(
        @NotBlank String name,
        @NotNull Categoria categoria) {
}
