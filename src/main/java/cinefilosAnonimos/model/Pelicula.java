package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

/**
 * Entidad que representa una película dentro del sistema.
 *
 * Contiene información general como título, sinopsis, póster y ranking promedio,
 * además de sus relaciones con géneros, subgéneros, plataformas, comentarios y calificaciones.
 *
 * Tabla: <strong>pelicula</strong>
 *
 * Relaciones:
 * <ul>
 *     <li>{@link Genero}: Género principal de la película.</li>
 *     <li>{@link SubGenero}: Subgénero asociado al género principal.</li>
 *     <li>{@link Plataforma}: Plataformas donde está disponible la película (relación muchos a muchos).</li>
 *     <li>{@link Comentario}: Comentarios realizados por usuarios sobre la película.</li>
 *     <li>{@link Calificacion}: Calificaciones registradas por los usuarios.</li>
 * </ul>
 *
 * Campos importantes:
 * <ul>
 *     <li><b>titulo</b>: Nombre de la película. Obligatorio.</li>
 *     <li><b>sinopsis</b>: Descripción narrativa opcional.</li>
 *     <li><b>posterUrl</b>: URL del póster o imagen promocional.</li>
 *     <li><b>rankingPromedio</b>: Promedio calculado entre todas las calificaciones.</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(name = "pelicula")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {

    /** Identificador único de la película */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Título de la película. Campo obligatorio. */
    @Column(nullable = false)
    private String titulo;

    /** Sinopsis o descripción extendida de la película */
    @Column(columnDefinition = "TEXT")
    private String sinopsis;

    /** URL del póster o imagen promocional */
    private String posterUrl;

    /** Género principal de la película */
    @ManyToOne
    @JoinColumn(name = "genero_id")
    private Genero genero;

    /** Subgénero asociado a la película */
    @ManyToOne
    @JoinColumn(name = "subgenero_id")
    private SubGenero subgenero;

    /** Plataformas donde está disponible la película (e.g., Netflix, Amazon Prime) */
    @ManyToMany
    @JoinTable(
            name = "pelicula_plataforma",
            joinColumns = @JoinColumn(name = "pelicula_id"),
            inverseJoinColumns = @JoinColumn(name = "plataforma_id")
    )
    private List<Plataforma> plataformas = new ArrayList<>();

    /** Comentarios relacionados con esta película */
    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL)
    private List<Comentario> comentarios = new ArrayList<>();

    /** Calificaciones que los usuarios han otorgado a esta película */
    @OneToMany(mappedBy = "pelicula", cascade = CascadeType.ALL)
    private List<Calificacion> calificaciones = new ArrayList<>();

    /** Ranking promedio calculado a partir de las calificaciones */
    private Double rankingPromedio = 0.0;
}
