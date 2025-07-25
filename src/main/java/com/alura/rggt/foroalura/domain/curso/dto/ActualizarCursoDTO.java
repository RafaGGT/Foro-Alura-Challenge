package com.alura.rggt.foroalura.domain.curso.dto;

import com.alura.rggt.foroalura.domain.curso.Categoria;;

public record ActualizarCursoDTO(
        String name,
        Categoria categoria,
        Boolean activo) {
}
