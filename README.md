# Sistema de Reserva de Canchas — Arquitectura de Microservicios

## Contexto del proyecto
Sistema distribuido para la gestión y reserva de canchas deportivas, compuesto por microservicios independientes que manejan usuarios, canchas, reservas, disponibilidad, pagos, notificaciones y reportes, todos orquestados a través de un API Gateway con autenticación JWT y registro de servicios vía Eureka.

## Integrantes
- [Tomas Gonzalez Llanos]
- [Antonio Espinoza]


## Microservicios implementados
| Microservicio | Puerto | Descripción |
|---|--|---|
| ms-eureka | 8761 | Service Discovery |
| ms-api-gateway | 8080 | Punto de entrada unificado, filtro JWT |
| ms-auth | 8086 | Autenticación y generación de tokens JWT |
| ms-usuarios | 8081 | CRUD de usuarios |
| ms-canchas | 8083 | CRUD de canchas deportivas |
| ms-reservas | 8082 | Gestión de reservas, comunicación con ms-canchas vía Feign |
| ms-disponibilidad | 8084 | Consulta de disponibilidad de canchas |
| ms-pagos | 8087 | Procesamiento de pagos |
| ms-notificaciones | 8085 | Envío de notificaciones a usuarios |
| ms-reportes | 8088 | Generación de reportes agregando datos de reservas y canchas |

## Rutas principales del Gateway
- `/auth/**` → ms-auth
- `/usuarios/**` → ms-usuarios
- `/canchas/**` → ms-canchas
- `/reservas/**` → ms-reservas
- [completa con las que tengas configuradas en tu application.yml del gateway]

## Documentación Swagger
- ms-canchas: `http://localhost:[puerto]/swagger-ui.html`
- ms-reservas: `http://localhost:[puerto]/swagger-ui.html`

## Ejecución local
```bash
# 1. Levantar Eureka primero
cd ms-eureka && ./mvnw spring-boot:run

# 2. Levantar el resto de los microservicios (en cualquier orden)
cd ms-canchas && ./mvnw spring-boot:run
cd ms-reservas && ./mvnw spring-boot:run
# ... etc

# 3. Levantar el Gateway al final
cd ms-api-gateway && ./mvnw spring-boot:run
```

## Ejecución con Docker
```bash
docker-compose up --build
```

## Tecnologías
Spring Boot, Spring Cloud Gateway, Spring Cloud Netflix Eureka, Spring Data JPA, Feign Client, Resilience4j (Circuit Breaker), JWT, Swagger/OpenAPI, JUnit + Mockito.