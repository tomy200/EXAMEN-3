package com.reservas.ms_reportes.client;

import com.reservas.ms_reportes.dto.CanchaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-canchas")
public interface CanchaClient {
    @GetMapping("/canchas/{id}")
    CanchaDTO obtenerCanchaPorId(@PathVariable("id") Long id);
}