package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad que representa un género cinematográfico dentro del sistema.
 * 
 * Mapeada a la tabla <strong>genero</strong>, esta clase define únicamente el nombre del género,
 * el cual debe ser único en la base de datos.
 *
 * Relacionamientos:
 * Aunque esta entidad no contiene relaciones explícitas, suele estar asociada a:
 * <ul>
 *     <li>{@link cinefilosAnonimos.model.Pelicula}: Cada película pertenece a un género.</li>
 *     <li>{@link cinefilosAnonimos.model.SubGenero}: Los subgéneros dependen directamente de un género.</li>
 * </ul>
 *
 * Campos:
 * <ul>
 *     <li><b>nombre</b>: Nombre único del género (ej. "Acción", "Drama").</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(name = "genero")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Genero {

    /** Identificador único del género */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre del género, no puede repetirse y es obligatorio */
    @Column(nullable = false, unique = true)
    private String nombre;
}
