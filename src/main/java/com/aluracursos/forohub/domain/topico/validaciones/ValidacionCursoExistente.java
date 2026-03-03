package com.aluracursos.forohub.domain.topico.validaciones;

import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.domain.topico.DatosRegistroTopico;
import com.aluracursos.forohub.infra.exception.ValidacionException;
import com.aluracursos.forohub.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidacionCursoExistente implements ValidadorDeTopicos {

    @Autowired
    private CursoRepository cursoRepository;

    @Override
    public void validar(DatosRegistroTopico datos, Usuario autor) {
        if (!cursoRepository.existsById(datos.cursoId())) {
            throw new ValidacionException("El curso especificado no existe");
        }
    }
}
