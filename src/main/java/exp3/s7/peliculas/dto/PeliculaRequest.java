package exp3.s7.peliculas.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PeliculaRequest {

    private String titulo;
    private int anno;
    private int idDirector;
    private int idGenero;
    private String sinopsis;
}