package com.alura.rggt.foroalura.domain.topico.dto;

import com.alura.rggt.foroalura.domain.topico.Estado;

public record ActualizarTopicoDTO (
        String titulo,
        String mensaje,
        Estado estado,
        Long cursoId
){
}