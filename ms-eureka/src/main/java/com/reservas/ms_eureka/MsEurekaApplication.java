package com.reservas.ms_eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer; // <-- Asegúrate de que esta importación exista

@SpringBootApplication
@EnableEurekaServer // <-- ¡ESTA ANOTACIÓN ES OBLIGATORIA!
public class MsEurekaApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsEurekaApplication.class, args);
    }
}