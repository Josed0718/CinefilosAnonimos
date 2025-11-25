package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad que representa un subgénero cinematográfico dentro del sistema.
 * 
 * Un subgénero pertenece a un {@link Genero} principal y sirve para clasificar
 * películas con mayor precisión. Por ejemplo:
 * <ul>
 *     <li>Género: Terror — Subgénero: Slasher</li>
 *     <li>Género: Acción — Subgénero: Artes Marciales</li>
 * </ul>
 *
 * Relacionamientos:
 * <ul>
 *     <li>{@link Genero}: Cada subgénero está asociado a un único género.</li>
 *     <li>{@link Pelicula}: Muchas películas pueden estar clasificadas bajo un mismo subgénero.</li>
 * </ul>
 *
 * Campos:
 * <ul>
 *     <li><b>nombre</b>: Nombre del subgénero.</li>
 *     <li><b>genero</b>: Género al que pertenece este subgénero.</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(name = "subgenero")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubGenero {

    /** Identificador único del subgénero */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre del subgénero (por ejemplo: Slasher, Cyberpunk, Suspenso Psicológico) */
    @Column(nullable = false)
    private String nombre;

    /** Género principal al cual pertenece este subgénero */
    @ManyToOne
    @JoinColumn(name = "genero_id")
    private Genero genero;
}
