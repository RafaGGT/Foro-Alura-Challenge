package com.alura.rggt.foroalura.domain.usuario.validations.update;

import com.alura.rggt.foroalura.domain.usuario.dto.ActualizarUsuarioDTO;

public interface ValidarActualizarUsuario {
    void validate(ActualizarUsuarioDTO data);
}