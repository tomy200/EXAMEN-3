package com.reservas.ms_reportes.controller;

import com.reservas.ms_reportes.client.CanchaClient;
import com.reservas.ms_reportes.client.ReservaClient;
import com.reservas.ms_reportes.dto.CanchaDTO;
import com.reservas.ms_reportes.dto.ReservaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reportes")
public class ReporteController {

    @Autowired
    private ReservaClient reservaClient;

    @Autowired
    private CanchaClient canchaClient;

    @GetMapping("/detallado")
    public List<Map<String, Object>> generarReporte() {
        List<ReservaDTO> reservas = reservaClient.obtenerTodasLasReservas();
        List<Map<String, Object>> reporteFinal = new ArrayList<>();

        for (ReservaDTO reserva : reservas) {
            CanchaDTO cancha = canchaClient.obtenerCanchaPorId(reserva.getIdCancha());

            Map<String, Object> lineaReporte = new HashMap<>();
            lineaReporte.put("idReserva", reserva.getId());
            lineaReporte.put("cliente", reserva.getNombreCliente());
            lineaReporte.put("fecha", reserva.getFecha());
            lineaReporte.put("nombreCancha", cancha != null ? cancha.getNombre() : "Cancha no encontrada");

            reporteFinal.add(lineaReporte);
        }
        return reporteFinal;
    }
}