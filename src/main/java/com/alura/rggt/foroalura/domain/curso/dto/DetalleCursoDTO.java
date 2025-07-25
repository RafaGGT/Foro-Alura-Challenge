package com.alura.rggt.foroalura.domain.curso.dto;

import com.alura.rggt.foroalura.domain.curso.Categoria;
import com.alura.rggt.foroalura.domain.curso.Curso;


public record DetalleCursoDTO(
        Long id,
        String name,
        Categoria categoria,
        Boolean activo
) {
    public DetalleCursoDTO (Curso curso) {
        this(
                curso.getId(),
                curso.getName(),
                curso.getCategoria(),
                curso.getActivo());
    }
}
