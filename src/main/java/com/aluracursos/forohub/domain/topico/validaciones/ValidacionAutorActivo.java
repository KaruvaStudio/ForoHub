package com.aluracursos.forohub.domain.topico.validaciones;

import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.domain.topico.DatosRegistroTopico;
import com.aluracursos.forohub.infra.exception.ValidacionException;
import com.aluracursos.forohub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidacionAutorActivo implements ValidadorDeTopicos {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void validar(DatosRegistroTopico datos, Usuario autor) {
        if (!autor.getActivo()) {  // ← Usa el campo activo de Usuario
            throw new ValidacionException("El usuario no está activo");
        }
    }
}