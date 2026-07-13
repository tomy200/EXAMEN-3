package com.reservas.ms_reservas.service;

import com.reservas.ms_reservas.client.CanchaClient;
import com.reservas.ms_reservas.dto.CanchaDTO;
import com.reservas.ms_reservas.model.Reserva;
import com.reservas.ms_reservas.repository.ReservaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    // 1. Simulamos el repositorio (para no tocar la base de datos real)
    @Mock
    private ReservaRepository reservaRepository;

    // 2. Simulamos el cliente de Feign (para no llamar al ms-canchas real)
    @Mock
    private CanchaClient canchaClient;

    // 3. Inyectamos los simulacros en el servicio que vamos a probar
    @InjectMocks
    private ReservaService reservaService;

    // Variables de apoyo
    private Reserva reservaPrueba;
    private CanchaDTO canchaPrueba;

    @BeforeEach
    void setUp() {
        // Se ejecuta antes de cada prueba para preparar los datos
        reservaPrueba = new Reserva(1L, 100L, LocalDateTime.now(), "CONFIRMADA");
        reservaPrueba.setId(10L); // Simulamos que la BD le asignó el ID 10

        canchaPrueba = new CanchaDTO(1L, "Cancha Central", "DISPONIBLE");
    }

    @Test
    void crearReserva_Exito() {
        // Arrange: Configuramos el comportamiento de los simulacros
        when(canchaClient.obtenerCanchaPorId(1L)).thenReturn(canchaPrueba);
        when(reservaRepository.save(any(Reserva.class))).thenReturn(reservaPrueba);

        // Act: Ejecutamos el metodo real
        Reserva resultado = reservaService.crearReserva(reservaPrueba);

        // Assert: Verificamos que el resultado es el esperado
        assertNotNull(resultado);
        assertEquals(10L, resultado.getId());
        assertEquals("CONFIRMADA", resultado.getEstado());

        // Verificamos que los metodos simulados se llamaron exactamente 1 vez
        verify(canchaClient, times(1)).obtenerCanchaPorId(1L);
        verify(reservaRepository, times(1)).save(reservaPrueba);
    }

    @Test
    void crearReserva_FallaPorIdInvalido() {
        // Arrange: Le ponemos un ID de cancha invalido (0)
        reservaPrueba.setIdCancha(0L);

        // Act & Assert: Verificamos que arroje la excepcion correcta (Validación Fallida)
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            reservaService.crearReserva(reservaPrueba);
        });

        assertEquals("El ID de la cancha es obligatorio y debe ser mayor a 0.", exception.getMessage());

        // Verificamos que el cliente de Feign NUNCA fue llamado porque falló antes
        verify(canchaClient, never()).obtenerCanchaPorId(anyLong());
    }
}