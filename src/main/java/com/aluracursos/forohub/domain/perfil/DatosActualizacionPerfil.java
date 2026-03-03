package com.aluracursos.forohub.domain.perfil;

import jakarta.validation.constraints.NotNull;

public record DatosActualizacionPerfil (
        @NotNull Long id,
        String nombre,
        String telefono
){

}
