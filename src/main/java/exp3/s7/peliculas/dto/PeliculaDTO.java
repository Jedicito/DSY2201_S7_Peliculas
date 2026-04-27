package exp3.s7.peliculas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import exp3.s7.peliculas.modelos.Pelicula;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;

@JsonPropertyOrder({"id", "titulo", "año", "director", "genero", "sinopsis"})
@Getter
public class PeliculaDTO extends RepresentationModel<PeliculaDTO> {

    private int id;
    private String titulo;

    @JsonProperty("año")
    private int anno;

    private String director;
    private String genero;
    private String sinopsis;

    public PeliculaDTO(Pelicula p) {
        this.id       = p.getId();
        this.titulo   = p.getTitulo();
        this.anno     = p.getAnno();
        this.director = p.getDirector().getNombre();
        this.genero   = p.getGenero().getGenero();
        this.sinopsis = p.getSinopsis();
    }
}