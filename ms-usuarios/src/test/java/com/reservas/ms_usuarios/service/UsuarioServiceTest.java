package com.reservas.ms_usuarios.service;

import com.reservas.ms_usuarios.model.Usuario;
import com.reservas.ms_usuarios.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuarioPrueba;

    @BeforeEach
    void setUp() {
        usuarioPrueba = new Usuario();
        usuarioPrueba.setId(1L);
        usuarioPrueba.setRol(null); // Sin rol para probar el valor por defecto
    }

    // Given-When-Then: cuando el usuario no trae rol, el servicio debe asignarle "USER"
    @Test
    void guardarUsuario_SinRol_AsignaRolPorDefecto() {
        // Given
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        // When
        Usuario resultado = usuarioService.guardarUsuario(usuarioPrueba);

        // Then
        assertEquals("USER", resultado.getRol());
        verify(usuarioRepository, times(1)).save(usuarioPrueba);
    }

    // Given-When-Then: cuando el usuario SÍ trae rol, el servicio no debe modificarlo
    @Test
    void guardarUsuario_ConRol_MantieneRolOriginal() {
        // Given
        usuarioPrueba.setRol("ADMIN");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        // When
        Usuario resultado = usuarioService.guardarUsuario(usuarioPrueba);

        // Then
        assertEquals("ADMIN", resultado.getRol());
    }

    @Test
    void obtenerTodos_RetornaListaDeUsuarios() {
        // Given
        when(usuarioRepository.findAll()).thenReturn(List.of(usuarioPrueba));

        // When
        List<Usuario> resultado = usuarioService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    void eliminarUsuario_LlamaAlRepositorioConIdCorrecto() {
        // When
        usuarioService.eliminarUsuario(1L);

        // Then
        verify(usuarioRepository, times(1)).deleteById(1L);
    }
}