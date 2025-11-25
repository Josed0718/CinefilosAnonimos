package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Entidad que representa un "like" otorgado por un usuario a un comentario dentro del sistema.
 *
 * Cada registro corresponde a un usuario que ha marcado con "me gusta" un comentario específico.
 * La combinación de usuario y comentario es única, asegurando que un usuario no pueda dar "like"
 * más de una vez al mismo comentario.
 *
 * Tabla: <strong>like_comentario</strong>
 *
 * Relaciones:
 * <ul>
 *     <li>{@link Usuario}: Usuario que da el like.</li>
 *     <li>{@link Comentario}: Comentario al cual se le dio el like.</li>
 * </ul>
 *
 * Campos:
 * <ul>
 *     <li><b>fecha</b>: Momento en el que se registró el like.</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(
        name = "like_comentario",
        uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "comentario_id"})
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LikeComentario {

    /** Identificador único del registro de like */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Fecha y hora en que se realizó el like */
    private LocalDateTime fecha;

    /** Usuario que realizó el like */
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    /** Comentario al cual se dio like */
    @ManyToOne
    @JoinColumn(name = "comentario_id")
    private Comentario comentario;
}
