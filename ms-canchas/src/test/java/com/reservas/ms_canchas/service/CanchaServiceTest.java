package com.reservas.ms_canchas.service;

import com.reservas.ms_canchas.model.Cancha;
import com.reservas.ms_canchas.repository.CanchaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CanchaServiceTest {

    @Mock
    private CanchaRepository canchaRepository;

    @InjectMocks
    private CanchaService canchaService;

    private Cancha canchaPrueba;

    @BeforeEach
    void setUp() {
        canchaPrueba = new Cancha("Cancha Central", "DISPONIBLE");
        canchaPrueba.setId(1L);
    }

    // Given-When-Then: la cancha existe -> se retorna correctamente
    @Test
    void obtenerPorId_CanchaExiste_RetornaCancha() {
        // Given
        when(canchaRepository.findById(1L)).thenReturn(Optional.of(canchaPrueba));

        // When
        Cancha resultado = canchaService.obtenerPorId(1L);

        // Then
        assertNotNull(resultado);
        assertEquals("Cancha Central", resultado.getNombre());
        verify(canchaRepository, times(1)).findById(1L);
    }

    // Given-When-Then: la cancha NO existe -> se lanza la excepción esperada
    @Test
    void obtenerPorId_CanchaNoExiste_LanzaExcepcion() {
        // Given
        when(canchaRepository.findById(99L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            canchaService.obtenerPorId(99L);
        });

        assertEquals("Cancha no encontrada", exception.getMessage());
        verify(canchaRepository, times(1)).findById(99L);
    }

    @Test
    void listarTodas_RetornaListaDeCanchas() {
        // Given
        when(canchaRepository.findAll()).thenReturn(List.of(canchaPrueba));

        // When
        List<Cancha> resultado = canchaService.listarTodas();

        // Then
        assertEquals(1, resultado.size());
        verify(canchaRepository, times(1)).findAll();
    }

    @Test
    void guardarCancha_GuardaYRetornaLaCanchaConId() {
        // Given
        when(canchaRepository.save(any(Cancha.class))).thenReturn(canchaPrueba);

        // When
        Cancha resultado = canchaService.guardarCancha(new Cancha("Cancha Central", "DISPONIBLE"));

        // Then
        assertNotNull(resultado.getId());
        assertEquals("DISPONIBLE", resultado.getEstado());
        verify(canchaRepository, times(1)).save(any(Cancha.class));
    }
}