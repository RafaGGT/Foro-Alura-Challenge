package com.alura.rggt.foroalura.domain.topico.validations.update;

import com.alura.rggt.foroalura.domain.topico.dto.ActualizarTopicoDTO;

public interface ValidarTopicoActualizado {
    void validate(ActualizarTopicoDTO data);
}