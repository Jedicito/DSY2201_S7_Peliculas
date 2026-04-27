package exp3.s7.peliculas.repositorios;


import org.springframework.data.jpa.repository.JpaRepository;

import exp3.s7.peliculas.modelos.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {
    // JpaRepository tiene findAll() y findById(). ¿Paq esto toncs?
}