package com.reservas.ms_disponibilidad.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@FeignClient(name = "ms-reservas")
public interface ReservaClient {
    @GetMapping("/reservas")
    List<Object> getAllReservas();
}