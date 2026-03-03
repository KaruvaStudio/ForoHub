package com.aluracursos.forohub.infra.security;


import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.aluracursos.forohub.domain.usuario.Usuario;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {
    @Value("${api.security.token.secret}")
    private String secret;

    public String generarToken(Usuario usuario) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);

            return com.auth0.jwt.JWT.create()
                    // El issuer DEBE coincidir al generar y verificar
                    .withIssuer("forohub")
                    .withSubject(usuario.getEmail())
                    .withClaim("id", usuario.getId())
                    .withExpiresAt(fechaExpiracion()) // Agrega los paréntesis () para llamar al método
                    .sign(algoritmo);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("error al generar el token JWT", exception);
        }
    }

    private Instant fechaExpiracion() {


        return Instant.now().plus(2, ChronoUnit.HOURS);
    }

    public String getSubject(String tokenJWT){
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return com.auth0.jwt.JWT.require(algoritmo)
                    // DEBE ser exactamente igual al issuer usado al crear el token
                    .withIssuer("forohub")
                    // reusable verifier instance
                    .build()
                    .verify(tokenJWT)
                    .getSubject();

        } catch (JWTVerificationException exception){
            // Invalid signature/claims
            throw new RuntimeException("token JWT inválido o expirado");
        }
    }
}
