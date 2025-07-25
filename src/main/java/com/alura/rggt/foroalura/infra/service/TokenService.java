package com.alura.rggt.foroalura.infra.service;

import com.alura.rggt.foroalura.domain.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.secret}")
    private String apiSecret;

    public String generarToken(Usuario usuario){
        try{
            Algorithm algorithm = Algorithm.HMAC256(apiSecret);
            return JWT.create()
                    .withIssuer("Foro ALura")
                    .withSubject(usuario.getUsername())
                    .withClaim("id", usuario.getId())
                    .withExpiresAt(generarFechaVencimiento())
                    .sign(algorithm);
        }catch (JWTCreationException e){
            throw new RuntimeException("Token no generado");
        }

    }

    public String getSubject(String token){
        if (token == null){
            throw new RuntimeException("Token nulo");
        }

        DecodedJWT verifier = null;

        //validar firma
        try {
            Algorithm algorithm = Algorithm.HMAC256(apiSecret);
            verifier = JWT.require(algorithm)
                    .withIssuer("Foro Alura")
                    .build()
                    .verify(token);
            verifier.getSubject();

        }catch (JWTVerificationException e){
            System.out.println(e.toString()); ////Esto podría mejorarse para que devuelva "token no válido" o "token caducado" en el cuerpo y no en la consola
        }
        if (verifier.getSubject() == null){
            throw new RuntimeException("Verificacion invalida");
        }
        return verifier.getSubject();
    }

    // Metodo privado que genera la fecha y hora de expiración del token en formato Instant
    private Instant generarFechaVencimiento() {
        // Se define la zona horaria correspondiente a Chile (incluye ajuste automático por horario de verano/invierno)
        ZoneId chileZone = ZoneId.of("America/Santiago");

        // Se obtiene la fecha y hora actual, se le suman 6 horas y se convierte a un ZonedDateTime con zona de Chile,
        // luego se transforma a un Instant que representa un punto exacto en el tiempo (UTC)
        return LocalDateTime.now().plusHours(6).atZone(chileZone).toInstant();
    }


}