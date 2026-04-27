package exp3.s7.peliculas.controladores;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import exp3.s7.peliculas.dto.PeliculaDTO;
import exp3.s7.peliculas.modelos.Director;
import exp3.s7.peliculas.modelos.Genero;
import exp3.s7.peliculas.modelos.Pelicula;
import exp3.s7.peliculas.servicios.PeliculaService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PeliculaControllerTest {

    @Mock
    private PeliculaService service;

    @InjectMocks
    private PeliculaController controller;

    private PeliculaDTO peliculaDTO;

    @BeforeEach
    void setUp() {
        Director director = new Director();
        director.setId(1);
        director.setNombre("Christopher Nolan");

        Genero genero = new Genero();
        genero.setId(1);
        genero.setGenero("Ciencia Ficción");

        Pelicula pelicula = new Pelicula();
        pelicula.setId(1);
        pelicula.setTitulo("Inception");
        pelicula.setAnno(2010);
        pelicula.setDirector(director);
        pelicula.setGenero(genero);
        pelicula.setSinopsis("Un ladrón de sueños.");

        peliculaDTO = new PeliculaDTO(pelicula);
    }

    // -------------------------------------------------------
    // Test 1: listarPeliculas() debe retornar lista con datos
    // -------------------------------------------------------
    @Test
    @DisplayName("listarPeliculas() - debe retornar la lista de películas del service")
    void listarPeliculas_DebeRetornarListaDePeliculas() {

        // ARRANGE
        when(service.listarPeliculas()).thenReturn(List.of(peliculaDTO));

        // ACT
        List<PeliculaDTO> resultado = controller.listarPeliculas();

        // ASSERT
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Inception", resultado.get(0).getTitulo());
        verify(service, times(1)).listarPeliculas();
    }

    // -------------------------------------------------------
    // Test 2: buscarPorId() con ID inexistente debe retornar 404
    // -------------------------------------------------------
    @Test
    @DisplayName("buscarPorId() - debe retornar 404 cuando la película no existe")
    void buscarPorId_CuandoNoExiste_DebeRetornar404() {

        // ARRANGE
        int idInexistente = 99;
        when(service.buscarPorId(idInexistente)).thenReturn(null);

        // ACT
        ResponseEntity<?> respuesta = controller.buscarPorId(idInexistente);

        // ASSERT
        assertEquals(HttpStatus.NOT_FOUND, respuesta.getStatusCode());
        verify(service, times(1)).buscarPorId(idInexistente);
    }
}