package com.reservas.ms_reservas.client;

import com.reservas.ms_reservas.dto.CanchaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Rúbrica 2: Comunicación síncrona mediante Feign
@FeignClient(name = "ms-canchas")
public interface CanchaClient {

    @GetMapping("/canchas/{id}")
    CanchaDTO obtenerCanchaPorId(@PathVariable("id") Long id);

}