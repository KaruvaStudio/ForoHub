package com.aluracursos.forohub.domain.topico.validaciones;

import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.domain.topico.DatosRegistroTopico;

public interface ValidadorDeTopicos {
    void validar(DatosRegistroTopico datos, Usuario autor);
}
