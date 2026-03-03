package com.aluracursos.forohub.service;

import com.aluracursos.forohub.domain.Curso;
import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.domain.topico.DatosActualizarTopico;
import com.aluracursos.forohub.domain.topico.DatosRegistroTopico;
import com.aluracursos.forohub.domain.topico.StatusTopico;
import com.aluracursos.forohub.domain.topico.Topico;
import com.aluracursos.forohub.domain.topico.validaciones.ValidadorDeTopicos;
import com.aluracursos.forohub.infra.exception.ValidacionException;
import com.aluracursos.forohub.repository.CursoRepository;
import com.aluracursos.forohub.repository.TopicoRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class TopicoService {
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private CursoRepository cursoRepository;

    //inyeccion de valdiadores
    @Autowired
    private List<ValidadorDeTopicos> validadores;

    @Transactional
    public Topico registrar(DatosRegistroTopico datos, Usuario autor) {

        validadores.forEach(v -> v.validar(datos, autor));

        Curso curso = cursoRepository.findById(datos.cursoId())

                .orElseThrow(() -> new ValidacionException("Curso no encontrado"));


        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new ValidacionException("Ya existe un tópico con ese título y mensaje");
        }

        // 3. Crear y guardar
        Topico topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);
        topico.setStatus(StatusTopico.ABIERTO);
        return topicoRepository.save(topico);
    }

    @Transactional
    public Topico actualizar(Long id, DatosActualizarTopico datos) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacionException("Tópico no encontrado"));

        // Validar curso si se cambia
        if (!topico.getCurso().getId().equals(datos.cursoId())) {
            Curso curso = cursoRepository.findById(datos.cursoId())
                    .orElseThrow(() -> new ValidacionException("Curso no encontrado"));
            topico.setCurso(curso);
        }

        // Validar duplicado excluyendo el tópico actual
        if (!topico.getTitulo().equals(datos.titulo()) || !topico.getMensaje().equals(datos.mensaje())) {
            boolean existeOtro = topicoRepository.existsByTituloAndMensajeAndIdNot(
                    datos.titulo(), datos.mensaje(), id);
            if (existeOtro) {
                throw new ValidacionException("Ya existe otro tópico con el mismo título y mensaje");
            }
        }

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        return topico;
    }
}
