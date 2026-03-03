package com.aluracursos.forohub.infra.security;

import com.aluracursos.forohub.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private TokenService tokenService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {


        var tokenJWT = recuperarToken(request);
        // Solo validamos el token SI existe
        if (tokenJWT != null) {
            var subject = tokenService.getSubject(tokenJWT);
            var usuario = repository.findByEmail(subject)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));            // En pasos siguientes:
            // aquí se carga el usuario en el SecurityContextHolder
            // aquí luego va el SecurityContext
            var authentication = new UsernamePasswordAuthenticationToken(
                    usuario,null,
                    usuario.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
            System.out.println( usuario.getRol().name()+" - " +usuario.getUsername());
        }
        // Siempre continuar la cadena de filtros
        filterChain.doFilter(request, response);
    }


    private String recuperarToken(HttpServletRequest request) {
        // El token JWT se envía en el header:
        // Authorization: Bearer <token>
        var authorizationHeader = request.getHeader("Authorization");
        // Si no hay token, no es error aquí.
        // /login y endpoints públicos no lo envían.
        if (authorizationHeader == null) {
            return null;
        }
        return authorizationHeader.replace("Bearer ", "");
    }
}
