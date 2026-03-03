package com.aluracursos.forohub.service;

import com.aluracursos.forohub.domain.usuario.RolUsuario;
import com.aluracursos.forohub.domain.usuario.Usuario;
import com.aluracursos.forohub.domain.perfil.DatosRegistroPerfil;
import com.aluracursos.forohub.domain.perfil.Perfil;
import com.aluracursos.forohub.repository.PerfilRepository;
import com.aluracursos.forohub.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PerfilService {
    // 🔹 Repositorio de Perfil
    private final PerfilRepository perfilRepository;

    // 🔹 Repositorio de Usuario (para login y seguridad)
    private final UsuarioRepository usuarioRepository;

    // 🔹 Para encriptar la contraseña
    private final PasswordEncoder passwordEncoder;


    @Transactional
    public Perfil registrar(DatosRegistroPerfil datos) {
        Usuario usuario = new Usuario(
                datos.email(),
                passwordEncoder.encode(datos.contrasena()),
                RolUsuario.USER);
        usuarioRepository.save(usuario);

        Perfil perfil = new Perfil(datos,usuario);
        return perfilRepository.save(perfil);
    }
}
