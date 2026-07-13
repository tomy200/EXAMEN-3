package com.reservas.ms_canchas.controller;

import com.reservas.ms_canchas.model.Cancha;
import com.reservas.ms_canchas.service.CanchaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/canchas")
@Tag(name = "Canchas", description = "API para la gestión y administración de canchas deportivas")
public class CanchaController {

    @Autowired
    private CanchaService canchaService;

    @Operation(summary = "Listar todas las canchas", description = "Obtiene una lista completa de todas las canchas registradas en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de canchas obtenida exitosamente")
    })
    @GetMapping
    public ResponseEntity<List<Cancha>> listarCanchas() {
        return ResponseEntity.ok(canchaService.listarTodas());
    }

    @Operation(summary = "Buscar cancha por ID", description = "Retorna los detalles de una cancha específica buscando por su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cancha encontrada exitosamente"),
            @ApiResponse(responseCode = "400", description = "El formato del ID proporcionado es inválido"),
            @ApiResponse(responseCode = "404", description = "No existe ninguna cancha con el ID proporcionado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Cancha> obtenerCanchaPorId(
            @Parameter(description = "ID único de la cancha", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(canchaService.obtenerPorId(id));
    }

    @Operation(summary = "Registrar nueva cancha", description = "Guarda una nueva cancha en la base de datos con los datos proporcionados en el cuerpo de la petición.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cancha creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de la cancha inválidos o incompletos")
    })
    @PostMapping
    public ResponseEntity<Cancha> guardarCancha(
            @Parameter(description = "Objeto Cancha con los datos a guardar")
            @RequestBody Cancha cancha) {
        Cancha nuevaCancha = canchaService.guardarCancha(cancha);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCancha);
    }
}