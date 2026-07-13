package com.reservas.ms_disponibilidad.controller;

import com.reservas.ms_disponibilidad.client.ReservaClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/disponibilidad")
@RequiredArgsConstructor
public class DisponibilidadController {

    private final ReservaClient reservaClient;

    @GetMapping("/chequear/{id}")
    public String chequear(@PathVariable Long id) {
        // Simulamos lógica: Si el ID es impar, decimos que está libre, si es par, ocupada.
        // (O podrías usar reservaClient para traer datos reales)
        if (id % 2 == 0) {
            return "La cancha " + id + " está OCUPADA actualmente.";
        }
        return "La cancha " + id + " está DISPONIBLE para reservar.";
    }
}