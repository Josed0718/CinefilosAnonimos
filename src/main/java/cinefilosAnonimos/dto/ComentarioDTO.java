package cinefilosAnonimos.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO para la transferencia de datos de un comentario de película.
 * Se utiliza para enviar información entre la vista y el backend,
 * principalmente en el controlador {@link cinefilosAnonimos.controller.PeliculaController}.
 * 
 * Campos principales:
 * <ul>
 *     <li>id: Identificador único del comentario.</li>
 *     <li>texto: Contenido del comentario.</li>
 *     <li>fechaCreacion: Fecha y hora de creación del comentario.</li>
 *     <li>fechaEdicion: Fecha y hora de la última edición del comentario.</li>
 *     <li>usuarioId: Identificador del usuario que realizó el comentario.</li>
 *     <li>peliculaId: Identificador de la película asociada al comentario.</li>
 * </ul>
 * 
 * Autor: José David García Campos
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComentarioDTO {

    /** Identificador único del comentario */
    private Long id;

    /** Contenido del comentario */
    private String texto;

    /** Fecha y hora de creación del comentario */
    private LocalDateTime fechaCreacion;

    /** Fecha y hora de la última edición del comentario */
    private LocalDateTime fechaEdicion;

    /** Id del usuario que realizó el comentario */
    private Long usuarioId;

    /** Id de la película asociada al comentario */
    private Long peliculaId;
}
