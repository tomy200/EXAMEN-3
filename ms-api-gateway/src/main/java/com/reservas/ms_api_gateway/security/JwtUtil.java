package com.reservas.ms_api_gateway.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Base64;

@Component
public class JwtUtil {

    // Debe ser EXACTAMENTE la misma clave que pusimos en ms-auth
    private static final String SECRET = "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970";

    public void validateToken(final String token) {
        // Decodificamos la clave
        byte[] keyBytes = Base64.getDecoder().decode(SECRET);
        Key key = Keys.hmacShaKeyFor(keyBytes);

        // Intentamos leer el token. Si está alterado o expirado, lanzará un error automáticamente
        Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }
}