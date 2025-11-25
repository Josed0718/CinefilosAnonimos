package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

/**
 * Repositorio para gestionar operaciones CRUD sobre la entidad {@link Calificacion}.
 *
 * <p>Incluye consultas derivadas personalizadas para obtener calificaciones según
 * usuario y película.
 *
 * @author Jose David Garcia Campos
 * @see Calificacion
 */
public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {

    /**
     * Busca una calificación específica realizada por un usuario sobre una película.
     *
     * <p>Este método es útil para validar si un usuario ya calificó una película,
     * ya que la entidad {@link Calificacion} tiene una restricción única entre
     * usuario y película.
     *
     * @param usuarioId ID del usuario que realizó la calificación
     * @param peliculaId ID de la película calificada
     * @return un {@link Optional} que puede contener la calificación encontrada
     */
    Optional<Calificacion> findByUsuarioIdAndPeliculaId(Long usuarioId, Long peliculaId);

    /**
     * Obtiene todas las calificaciones asociadas a una película específica.
     *
     * @param peliculaId ID de la película a consultar
     * @return lista de calificaciones registradas para esa película
     */
    List<Calificacion> findByPeliculaId(Long peliculaId);
}
