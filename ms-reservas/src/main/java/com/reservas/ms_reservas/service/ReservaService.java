package com.reservas.ms_reservas.service;

import com.reservas.ms_reservas.client.CanchaClient;
import com.reservas.ms_reservas.dto.CanchaDTO;
import com.reservas.ms_reservas.model.Reserva;
import com.reservas.ms_reservas.repository.ReservaRepository;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    // Instancia de SLF4J para los logs estructurados (Rúbrica 3)
    private static final Logger log = LoggerFactory.getLogger(ReservaService.class);

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private CanchaClient canchaClient;

    @CircuitBreaker(name = "canchasCB", fallbackMethod = "fallbackCrearReserva")
    public Reserva crearReserva(Reserva reserva) {
        log.info("Iniciando proceso de creación de reserva para la cancha ID: {}", reserva.getIdCancha());

        // Log de Validación Fallida
        if (reserva.getIdCancha() == null || reserva.getIdCancha() <= 0) {
            log.warn("Validación fallida: El ID de la cancha proporcionado no es válido (ID: {}).", reserva.getIdCancha());
            throw new IllegalArgumentException("El ID de la cancha es obligatorio y debe ser mayor a 0.");
        }

        try {
            CanchaDTO cancha = canchaClient.obtenerCanchaPorId(reserva.getIdCancha());
            log.info("Comunicación exitosa con ms-canchas. Cancha recuperada: {} - Estado: {}", cancha.getNombre(), cancha.getEstado());

            Reserva reservaGuardada = reservaRepository.save(reserva);
            log.info("Evento: Reserva creada exitosamente en base de datos con ID: {}", reservaGuardada.getId());
            return reservaGuardada;

        } catch (FeignException.NotFound e) {
            // Log de Error
            log.error("Evento de Error: La cancha con ID {} no existe en el sistema.", reserva.getIdCancha());
            throw new RuntimeException("Error: La cancha con ID " + reserva.getIdCancha() + " no existe.");
        } catch (Exception e) {
            log.error("Error inesperado al procesar la reserva: {}", e.getMessage(), e);
            throw e;
        }
    }

    // --- PLAN B (Fallback Method) ---
    public Reserva fallbackCrearReserva(Reserva reserva, Throwable t) {
        log.warn("Evento: Ejecutando Fallback (Circuit Breaker activado) para la reserva. Causa: {}", t.getMessage());
        throw new RuntimeException("El servicio de canchas no está disponible en este momento. Por favor, intente su reserva en unos minutos.");
    }

    public List<Reserva> listarTodas() {
        log.info("Consultando la lista completa de reservas.");
        return reservaRepository.findAll();
    }
}