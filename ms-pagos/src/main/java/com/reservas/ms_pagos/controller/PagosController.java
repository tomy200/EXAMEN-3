package com.reservas.ms_pagos.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/pagos")
public class PagosController {

    @PostMapping("/procesar")
    public Map<String, Object> procesarPago(@RequestBody Map<String, Object> datosPago) {
        // Simulamos que el pago siempre es exitoso y generamos un comprobante
        String nroTransaccion = UUID.randomUUID().toString();

        return Map.of(
                "estado", "APROBADO",
                "mensaje", "Pago procesado exitosamente",
                "transaccionId", nroTransaccion,
                "monto", datosPago.getOrDefault("monto", 0)
        );
    }
}