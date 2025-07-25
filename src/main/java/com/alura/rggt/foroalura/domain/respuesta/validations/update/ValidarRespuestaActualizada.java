package com.alura.rggt.foroalura.domain.respuesta.validations.update;

import com.alura.rggt.foroalura.domain.respuesta.dto.ActualizarRespuestaDTO;

public interface ValidarRespuestaActualizada {
    void validate(ActualizarRespuestaDTO data, Long respuestaId);
}