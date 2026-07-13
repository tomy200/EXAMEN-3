package com.reservas.ms_reservas.controller;

import com.reservas.ms_reservas.model.Reserva;
import com.reservas.ms_reservas.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    // Método para crear una reserva nueva
    @PostMapping
    public Reserva crearReserva(@RequestBody Reserva reserva) {
        return reservaService.crearReserva(reserva);
    }

    // Método para ver todas las reservas
    @GetMapping
    public List<Reserva> listarTodas() {
        return reservaService.listarTodas();
    }
}