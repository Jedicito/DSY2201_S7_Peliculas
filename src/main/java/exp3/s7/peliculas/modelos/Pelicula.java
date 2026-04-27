package exp3.s7.peliculas.modelos;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "peliculas")
@Data
@NoArgsConstructor
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "anno")
    private int anno;

    @ManyToOne
    @JoinColumn(name = "iddirector")
    private Director director;

    @ManyToOne
    @JoinColumn(name = "idgenero")
    private Genero genero;

    @Column(name = "sinopsis")
    private String sinopsis;
}