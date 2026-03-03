package com.aluracursos.forohub.domain.perfil;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record DatosRegistroPerfil (
        @NotBlank @Email String email,
        @NotBlank String contrasena,
        @NotBlank String nombre,
        @NotBlank String telefono
) {

}
