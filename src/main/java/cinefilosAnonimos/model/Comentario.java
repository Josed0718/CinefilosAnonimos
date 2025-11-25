package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Entidad que representa un comentario realizado por un usuario sobre una película.
 * 
 * Mapeada a la tabla <strong>comentario</strong>, esta clase almacena el texto del comentario,
 * su fecha de creación y las relaciones con el usuario autor y la película comentada.
 *
 * Además, mantiene un contador de "likes" optimizado (<code>likesCount</code>) y una lista
 * de entidades {@link LikeComentario} que representan los "me gusta" individuales.
 *
 * Relacionamientos:
 * <ul>
 *     <li><b>usuario</b>: Usuario que escribió el comentario.</li>
 *     <li><b>pelicula</b>: Película a la cual pertenece el comentario.</li>
 *     <li><b>likes</b>: Lista de likes asociados al comentario.</li>
 * </ul>
 *
 * Campos principales:
 * <ul>
 *     <li><b>texto</b>: Contenido textual del comentario.</li>
 *     <li><b>fechaCreacion</b>: Fecha en que fue creado.</li>
 *     <li><b>likesCount</b>: Contador de likes usado para consultas rápidas.</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(name = "comentario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comentario {

    /** Identificador único del comentario */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Contenido del comentario (texto completo) */
    @Column(columnDefinition = "TEXT", nullable = false)
    private String texto;

    /** Fecha y hora en que se creó el comentario */
    private LocalDateTime fechaCreacion;

    /** Usuario autor del comentario */
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    /** Película a la cual pertenece el comentario */
    @ManyToOne
    @JoinColumn(name = "pelicula_id")
    private Pelicula pelicula;

    /** Contador de likes para mejorar el rendimiento en consultas */
    @Column(nullable = false)
    private Long likesCount = 0L;

    /** Lista de likes asociados a este comentario */
    @OneToMany(mappedBy = "comentario", cascade = CascadeType.ALL)
    private List<LikeComentario> likes = new ArrayList<>();
}
