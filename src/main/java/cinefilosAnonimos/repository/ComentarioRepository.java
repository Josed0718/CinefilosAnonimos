package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar operaciones CRUD relacionadas con la entidad {@link Comentario}.
 *
 * @author Jose David Garcia Campos
 * @see Comentario
 */
@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    /**
     * Obtiene un comentario realizado por un usuario sobre una película específica.
     *
     * <p>Este método es útil para validar si un usuario ya ha comentado una
     * misma película, permitiendo evitar duplicados a nivel lógico.
     *
     * @param usuarioId ID del usuario que realizó el comentario
     * @param peliculaId ID de la película comentada
     * @return un {@link Optional} que contiene el comentario si existe
     */
    Optional<Comentario> findByUsuarioIdAndPeliculaId(Long usuarioId, Long peliculaId);

    /**
     * Obtiene todos los comentarios asociados a una película, ordenados por la cantidad
     * de "likes" en orden descendente.
     *
     * @param peliculaId ID de la película
     * @return lista de comentarios ordenados por popularidad
     */
    List<Comentario> findByPeliculaIdOrderByLikesCountDesc(Long peliculaId);

    /**
     * Obtiene todos los comentarios realizados por un usuario específico.
     *
     * @param idUsuario ID del usuario
     * @return lista de comentarios asociados al usuario
     */
    List<Comentario> findByUsuarioId(Long idUsuario);

    /**
     * Cuenta cuántos comentarios ha realizado un usuario.
     *
     * @param usuarioId ID del usuario
     * @return número total de comentarios del usuario
     */
    long countByUsuarioId(Long usuarioId);
}
