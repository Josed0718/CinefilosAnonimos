package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Entidad que representa la calificación asignada por un usuario a una película.
 * 
 * Esta clase se mapea a la tabla <strong>calificacion</strong> y mantiene una
 * restricción única para asegurar que un usuario solo pueda calificar una película una vez.
 *
 * Relacionamientos:
 * <ul>
 *     <li><b>usuario</b>: Usuario que realiza la calificación.</li>
 *     <li><b>pelicula</b>: Película que está siendo calificada.</li>
 * </ul>
 *
 * Campos principales:
 * <ul>
 *     <li><b>puntaje</b>: Valor numérico de la calificación (escala definida por el sistema).</li>
 *     <li><b>fecha</b>: Momento en que la calificación fue registrada.</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(
        name = "calificacion",
        uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "pelicula_id"})
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Calificacion {

    /** Identificador único de la calificación */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Puntaje asignado por el usuario */
    private float puntaje;

    /** Fecha y hora en que se registró la calificación */
    private LocalDateTime fecha;

    /** Usuario que realizó la calificación */
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    /** Película que fue calificada */
    @ManyToOne
    @JoinColumn(name = "pelicula_id")
    private Pelicula pelicula;
}
