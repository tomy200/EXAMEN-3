package com.reservas.ms_reservas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Microservicio de Reservas")
                        .version("1.0")
                        .description("Documentación de los endpoints para la gestión de reservas de canchas. Incluye integracion sincrona con ms-canchas y Tolerancia a Fallos.")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo")
                                .email("tomytono@canchas.com")));
    }
}