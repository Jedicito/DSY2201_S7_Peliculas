package exp3.s7.peliculas.controladores;

import exp3.s7.peliculas.dto.PeliculaDTO;
import exp3.s7.peliculas.servicios.PeliculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import exp3.s7.peliculas.dto.PeliculaRequest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private final PeliculaService service;

    // GET: http://localhost:8080/peliculas
    @GetMapping
    public List<PeliculaDTO> listarPeliculas() {
        List<PeliculaDTO> peliculas = service.listarPeliculas();
        peliculas.forEach(p -> {
            p.add(linkTo(methodOn(PeliculaController.class).buscarPorId(p.getId())).withSelfRel());
            p.add(linkTo(methodOn(PeliculaController.class).modificarPelicula(p.getId(), null)).withRel("modificar"));
            p.add(linkTo(methodOn(PeliculaController.class).eliminarPelicula(p.getId())).withRel("eliminar"));
        });
        return peliculas;
    }

    // GET: http://localhost:8080/peliculas/1
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        PeliculaDTO pelicula = service.buscarPorId(id);
        if (pelicula == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                Map.of(
                    "timestamp", LocalDateTime.now(),
                    "status", 404,
                    "errores", Map.of("id", "No se encontró una película con ese ID.")
                )
            );
        }
        pelicula.add(linkTo(methodOn(PeliculaController.class).buscarPorId(id)).withSelfRel());
        pelicula.add(linkTo(methodOn(PeliculaController.class).listarPeliculas()).withRel("todas"));
        pelicula.add(linkTo(methodOn(PeliculaController.class).modificarPelicula(id, null)).withRel("modificar"));
        pelicula.add(linkTo(methodOn(PeliculaController.class).eliminarPelicula(id)).withRel("eliminar"));
        return ResponseEntity.ok(pelicula);
    }

    // POST: http://localhost:8080/peliculas
    @PostMapping
    public ResponseEntity<?> crearPelicula(@RequestBody PeliculaRequest req) {
        PeliculaDTO creada = service.crear(req);
        if (creada == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                Map.of(
                    "timestamp", LocalDateTime.now().toString(),
                    "status", 400,
                    "errores", Map.of("referencia", "El idDirector o idGenero indicado no existe en la base de datos.")
                )
            );
        }
        creada.add(linkTo(methodOn(PeliculaController.class).buscarPorId(creada.getId())).withSelfRel());
        creada.add(linkTo(methodOn(PeliculaController.class).listarPeliculas()).withRel("todas"));
        creada.add(linkTo(methodOn(PeliculaController.class).modificarPelicula(creada.getId(), null)).withRel("modificar"));
        creada.add(linkTo(methodOn(PeliculaController.class).eliminarPelicula(creada.getId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // PUT: http://localhost:8080/peliculas/1
    @PutMapping("/{id}")
    public ResponseEntity<?> modificarPelicula(@PathVariable int id, @RequestBody PeliculaRequest req) {
        PeliculaDTO modificada = service.modificar(id, req);
        if (modificada == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                Map.of(
                    "timestamp", LocalDateTime.now().toString(),
                    "status", 404,
                    "errores", Map.of("id", "No se encontró una película con ese ID, o el idDirector/idGenero no existe.")
                )
            );
        }
        modificada.add(linkTo(methodOn(PeliculaController.class).buscarPorId(id)).withSelfRel());
        modificada.add(linkTo(methodOn(PeliculaController.class).listarPeliculas()).withRel("todas"));
        modificada.add(linkTo(methodOn(PeliculaController.class).eliminarPelicula(id)).withRel("eliminar"));
        return ResponseEntity.ok(modificada);
    }

    // DELETE: http://localhost:8080/peliculas/1
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarPelicula(@PathVariable int id) {
        boolean eliminada = service.eliminar(id);
        if (!eliminada) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                Map.of(
                    "timestamp", LocalDateTime.now().toString(),
                    "status", 404,
                    "errores", Map.of("id", "No se encontró una película con ese ID.")
                )
            );
        }
        return ResponseEntity.ok(
            Map.of(
                "timestamp", LocalDateTime.now().toString(),
                "status", 200,
                "mensaje", "Película con ID " + id + " eliminada correctamente."
            )
        );
    }
}