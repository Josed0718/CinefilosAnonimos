package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.LikeComentario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio responsable de gestionar los datos asociados a los "likes" de comentarios,
 * representados por la entidad {@link LikeComentario}.
 *
 * <p>Permite verificar si un usuario ya ha dado "like" a un comentario
 * y obtener el total de likes recibidos por un comentario específico.</p>
 *
 * @author Jose David Garcia Campos
 * @see LikeComentario
 */
public interface LikeComentarioRepository extends JpaRepository<LikeComentario, Long> {

    /**
     * Busca el "like" que un usuario ha dado sobre un comentario específico.
     *
     * @param usuarioId    ID del usuario que dio el like
     * @param comentarioId ID del comentario al que se reaccionó
     * @return un {@link Optional} que contiene el like si existe
     */
    Optional<LikeComentario> findByUsuarioIdAndComentarioId(Long usuarioId, Long comentarioId);

    /**
     * Cuenta la cantidad total de likes que ha recibido un comentario.
     *
     * @param comentarioId ID del comentario
     * @return número de likes registrados
     */
    Long countByComentarioId(Long comentarioId);
}
