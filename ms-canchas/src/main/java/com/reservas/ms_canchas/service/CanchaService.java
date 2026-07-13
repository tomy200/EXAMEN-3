package com.reservas.ms_canchas.service;

import com.reservas.ms_canchas.model.Cancha;
import com.reservas.ms_canchas.repository.CanchaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CanchaService {

    private static final Logger log = LoggerFactory.getLogger(CanchaService.class);

    @Autowired
    private CanchaRepository canchaRepository;

    public List<Cancha> listarTodas() {
        log.info("Evento: Consultando el inventario completo de canchas.");
        return canchaRepository.findAll();
    }

    public Cancha obtenerPorId(Long id) {
        log.info("Evento: Buscando cancha con ID: {}", id);
        Optional<Cancha> cancha = canchaRepository.findById(id);

        if (cancha.isPresent()) {
            log.info("Cancha encontrada exitosamente: {}", cancha.get().getNombre());
            return cancha.get();
        } else {
            log.warn("Validación fallida: No se encontró ninguna cancha con el ID: {}", id);
            throw new RuntimeException("Cancha no encontrada");
        }
    }

    public Cancha guardarCancha(Cancha cancha) {
        log.info("Evento: Iniciando guardado de nueva cancha con nombre: {}", cancha.getNombre());
        Cancha guardada = canchaRepository.save(cancha);
        log.info("Cancha creada exitosamente en base de datos con ID: {}", guardada.getId());
        return guardada;
    }
}