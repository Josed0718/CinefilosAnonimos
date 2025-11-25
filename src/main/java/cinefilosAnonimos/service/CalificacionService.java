package cinefilosAnonimos.service;

import java.util.Optional;
import cinefilosAnonimos.model.Calificacion;

/**
 * Interfaz de servicio para la gestión de {@link Calificacion} de películas por usuarios.
 *
 * <p>Proporciona métodos para calificar películas y consultar calificaciones
 * existentes según usuario y película.</p>
 * 
 * <p>Esta interfaz es utilizada principalmente por {@link cinefilosAnonimos.controller.PeliculaController}.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Calificacion
 */
public interface CalificacionService {

    /**
     * Registra o actualiza la calificación que un usuario da a una película.
     *
     * <p>Este método se utiliza en {@link cinefilosAnonimos.controller.PeliculaController#calificar(Long, float)}
     * para permitir que un usuario califique una película.</p>
     *
     * @param usuarioId  ID del usuario que realiza la calificación
     * @param peliculaId ID de la película a calificar
     * @param puntaje    Puntaje asignado por el usuario
     */
    void calificar(Long usuarioId, Long peliculaId, float puntaje);

    /**
     * Busca la calificación realizada por un usuario a una película específica.
     *
     * <p>Este método se utiliza en {@link cinefilosAnonimos.controller.PeliculaController#verPelicula(Long, org.springframework.ui.Model)}
     * para obtener la calificación de un usuario y mostrarla en la vista.</p>
     *
     * @param usuarioId  ID del usuario
     * @param peliculaId ID de la película
     * @return un {@link Optional} que contiene la {@link Calificacion} si existe
     */
    Optional<Calificacion> buscarPorUsuarioYPelicula(Long usuarioId, Long peliculaId);
}
