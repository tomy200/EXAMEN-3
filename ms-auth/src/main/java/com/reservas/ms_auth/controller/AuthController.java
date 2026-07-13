package com.reservas.ms_auth.controller;

import com.reservas.ms_auth.security.JwtProvider; // Asegúrate de tener esta clase
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtProvider jwtProvider;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String email = credenciales.get("email");
        String password = credenciales.get("password");

        // Validación que coincide con lo que envías en Postman
        if ("admin@canchas.com".equals(email) && "admin123".equals(password)) {

            // Generamos un token JWT real cifrado
            String tokenReal = jwtProvider.generateToken(email, "ROLE_ADMIN");

            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Login exitoso");
            response.put("token", tokenReal);
            response.put("rol", "ADMINISTRADOR");

            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(401).body(Map.of("error", "Credenciales incorrectas"));
    }
}