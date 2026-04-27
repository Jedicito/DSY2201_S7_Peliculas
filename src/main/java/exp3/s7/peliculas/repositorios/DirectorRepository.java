package exp3.s7.peliculas.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import exp3.s7.peliculas.modelos.Director;

public interface DirectorRepository extends JpaRepository<Director, Integer> {
}