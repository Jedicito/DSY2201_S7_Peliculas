package exp3.s7.peliculas.servicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import exp3.s7.peliculas.dto.PeliculaDTO;
import exp3.s7.peliculas.modelos.Director;
import exp3.s7.peliculas.modelos.Genero;
import exp3.s7.peliculas.modelos.Pelicula;
import exp3.s7.peliculas.repositorios.DirectorRepository;
import exp3.s7.peliculas.repositorios.GeneroRepository;
import exp3.s7.peliculas.repositorios.PeliculaRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PeliculaServiceTest {

    @Mock
    private PeliculaRepository peliculaRepository;
    @Mock
    private DirectorRepository directorRepository;
    @Mock
    private GeneroRepository generoRepository;

    @InjectMocks
    private PeliculaService peliculaService;

    private Pelicula pelicula;

    @BeforeEach
    void setUp() {
        Director director = new Director();
        director.setId(1);
        director.setNombre("Christopher Nolan");

        Genero genero = new Genero();
        genero.setId(1);
        genero.setGenero("Ciencia Ficción");

        pelicula = new Pelicula();
        pelicula.setId(1);
        pelicula.setTitulo("Inception");
        pelicula.setAnno(2010);
        pelicula.setDirector(director);
        pelicula.setGenero(genero);
        pelicula.setSinopsis("Un ladrón de sueños.");
    }

    // -------------------------------------------------------
    // Test 1: listarPeliculas() debe retornar lista de DTOs
    // -------------------------------------------------------
    @Test
    @DisplayName("listarPeliculas() - debe retornar lista de PeliculaDTO con los datos correctos")
    void listarPeliculas_DebeRetornarListaDeDTOs() {

        // ARRANGE
        when(peliculaRepository.findAll()).thenReturn(List.of(pelicula));

        // ACT
        List<PeliculaDTO> resultado = peliculaService.listarPeliculas();

        // ASSERT
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Inception", resultado.get(0).getTitulo());
        assertEquals("Christopher Nolan", resultado.get(0).getDirector());
        verify(peliculaRepository, times(1)).findAll();
    }

    // -------------------------------------------------------
    // Test 2: buscarPorId() con ID inexistente debe retornar null
    // -------------------------------------------------------
    @Test
    @DisplayName("buscarPorId() - debe retornar null cuando la película no existe")
    void buscarPorId_CuandoIdNoExiste_DebeRetornarNull() {

        // ARRANGE
        int idInexistente = 99;
        when(peliculaRepository.findById(idInexistente)).thenReturn(Optional.empty());

        // ACT
        PeliculaDTO resultado = peliculaService.buscarPorId(idInexistente);

        // ASSERT
        assertNull(resultado, "El resultado debe ser null para un ID que no existe");
        verify(peliculaRepository, times(1)).findById(idInexistente);
    }
}