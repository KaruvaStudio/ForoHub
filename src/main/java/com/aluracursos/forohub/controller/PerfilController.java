package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.perfil.DatosActualizacionPerfil;
import com.aluracursos.forohub.domain.perfil.DatosDetallePerfil;
import com.aluracursos.forohub.domain.perfil.DatosRegistroPerfil;
import com.aluracursos.forohub.domain.perfil.Perfil;
import com.aluracursos.forohub.repository.PerfilRepository;
import com.aluracursos.forohub.service.PerfilService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/perfil")
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @Autowired
    private PerfilRepository repository;

    @Transactional
    @PostMapping
    public ResponseEntity registrar (@RequestBody @Valid DatosRegistroPerfil datos,
                                     UriComponentsBuilder uriComponentsBuilder) {

        Perfil perfil = perfilService.registrar(datos);
        URI uri = uriComponentsBuilder.path("/perfiles/{id}").buildAndExpand(perfil.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetallePerfil(perfil));
    }


    @PutMapping
    @Transactional
    public ResponseEntity atualizar(@RequestBody @Valid DatosActualizacionPerfil datos) {
        var perfil = repository.getReferenceById(datos.id());
        perfil.actualizarInformacion(datos);

        return ResponseEntity.ok(new DatosDetallePerfil(perfil));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity desactivar(@PathVariable Long id) {
        var perfil = repository.getReferenceById(id);
        perfil.desactivar();
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        var perfil = repository.getReferenceById(id);
        return ResponseEntity.ok(new DatosDetallePerfil(perfil));
    }
}
