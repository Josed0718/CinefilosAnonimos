package cinefilosAnonimos.service;

/**
 * Interfaz de servicio para la gestión de likes en {@link cinefilosAnonimos.model.Comentario}.
 *
 * <p>Proporciona métodos para que un usuario pueda dar o quitar like a comentarios.
 * Esta interfaz es utilizada principalmente por
 * {@link cinefilosAnonimos.controller.PeliculaController}.</p>
 * 
 * @author Jose David Garcia Campos
 * @see cinefilosAnonimos.model.Comentario
 */
public interface LikeComentarioService {

    /**
     * Permite que un usuario dé like a un comentario.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.PeliculaController#darLike(Long, Long)}.</p>
     *
     * @param usuarioId    ID del usuario que da el like
     * @param comentarioId ID del comentario que recibe el like
     */
    void darLike(Long usuarioId, Long comentarioId);

    /**
     * Permite que un usuario quite un like de un comentario.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.PeliculaController#quitarLike(Long, Long)}.</p>
     *
     * @param usuarioId    ID del usuario que quita el like
     * @param comentarioId ID del comentario del que se quita el like
     */
    void quitarLike(Long usuarioId, Long comentarioId);
}
