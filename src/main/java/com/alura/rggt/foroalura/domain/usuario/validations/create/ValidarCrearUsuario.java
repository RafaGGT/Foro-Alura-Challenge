package com.alura.rggt.foroalura.domain.usuario.validations.create;

import com.alura.rggt.foroalura.domain.usuario.dto.CrearUsuarioDTO;

public interface ValidarCrearUsuario {
    void validate(CrearUsuarioDTO data);
}