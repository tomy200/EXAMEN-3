package com.reservas.ms_notificaciones.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionController {

    @PostMapping("/enviar")
    public String enviarNotificacion(@RequestBody Map<String, String> datosUsuario) {
        String correo = datosUsuario.getOrDefault("correo", "usuario@default.com");
        String mensaje = datosUsuario.getOrDefault("mensaje", "Su reserva está confirmada.");

        // Aquí iría la lógica real para conectarse a un servidor SMTP (Gmail, SendGrid, etc.)
        System.out.println("Enviando correo a: " + correo);
        System.out.println("Contenido: " + mensaje);

        return "Notificación enviada exitosamente a " + correo;
    }
}