package com.aluracursos.forohub.domain.perfil;

public record DatosDetallePerfil(
        Long id,
        String nombre,
        String email,
        String telefono
) {
    public DatosDetallePerfil(Perfil perfil) {
        this(
                perfil.getId(),
                perfil.getNombre(),
                perfil.getUsuario().getEmail(),
                perfil.getTelefono()
        );
    }
}
