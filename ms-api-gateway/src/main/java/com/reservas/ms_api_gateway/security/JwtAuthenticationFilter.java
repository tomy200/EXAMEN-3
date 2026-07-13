package com.reservas.ms_api_gateway.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config> {

    @Autowired
    private JwtUtil jwtUtil;

    public JwtAuthenticationFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {

            // 1. Verificamos si la petición trae el encabezado "Authorization"
            if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete(); // Lo rebotamos (401)
            }

            // 2. Extraemos el token del encabezado
            String authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                authHeader = authHeader.substring(7); // Quitamos la palabra "Bearer " para dejar solo el token
            }

            // 3. Validamos el token
            try {
                jwtUtil.validateToken(authHeader);
            } catch (Exception e) {
                // Si el token es inventado, viejo o alterado, lo rebotamos (401)
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            // 4. Si todo está perfecto, lo dejamos pasar al microservicio correspondiente
            return chain.filter(exchange);
        };
    }

    // Clase de configuración vacía necesaria para Spring Cloud Gateway
    public static class Config {
    }
}