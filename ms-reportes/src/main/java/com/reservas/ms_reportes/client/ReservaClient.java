package com.reservas.ms_reportes.client;

import com.reservas.ms_reportes.dto.ReservaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@FeignClient(name = "ms-reservas") // Se conecta usando el nombre registrado en Eureka
public interface ReservaClient {
    @GetMapping("/reservas")
    List<ReservaDTO> obtenerTodasLasReservas();
}