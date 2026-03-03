package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.usuario.DatosRegistroUsuario;
import com.aluracursos.forohub.domain.usuario.RolUsuario;
import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    @Transactional
    public ResponseEntity<?> registrar(@RequestBody @Valid DatosRegistroUsuario datos) {
        // Verificar si el email ya está registrado
        if (usuarioRepository.existsByEmail(datos.email())) {
            return ResponseEntity.badRequest().body("El email ya está registrado");
        }

        // Crear nuevo usuario con rol USER por defecto
        Usuario usuario = new Usuario(
                datos.email(),
                passwordEncoder.encode(datos.contrasena()),
                RolUsuario.USER
        );
        usuarioRepository.save(usuario);

        // Puedes devolver los datos del usuario o un mensaje de éxito
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuario registrado con éxito");
    }
}
