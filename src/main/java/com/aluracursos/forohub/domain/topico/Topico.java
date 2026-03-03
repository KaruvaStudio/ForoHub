package com.aluracursos.forohub.domain.topico;

import com.aluracursos.forohub.domain.Curso;
import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.domain.respuesta.Respuesta;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
    @Table(name = "topicos")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @EqualsAndHashCode(of = "id")
    public class Topico {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(unique = true, nullable = false)
        private String titulo;

        @Column(unique = true, nullable = false)
        private String mensaje;

        @Column(name = "fecha_creacion")
        private LocalDateTime fechaCreacion = LocalDateTime.now();

        @Enumerated(EnumType.STRING)
        private StatusTopico status = StatusTopico.ABIERTO;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "usuario_id")
        private Usuario autor;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "curso_id")
        private Curso curso;


        @OneToMany(mappedBy = "topico")
        private List<Respuesta> respuestas = new ArrayList<>();
    }
