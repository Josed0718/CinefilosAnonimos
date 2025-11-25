package cinefilosAnonimos.service;

import cinefilosAnonimos.dto.ComentarioDTO;
import cinefilosAnonimos.model.Comentario;
import java.util.List;

/**
 * Interfaz de servicio para la gestión de {@link Comentario} de películas.
 *
 * <p>Proporciona métodos para crear, editar, eliminar y listar comentarios.
 * Esta interfaz es utilizada principalmente por {@link cinefilosAnonimos.controller.PeliculaController}
 * y {@link cinefilosAnonimos.controller.AdminController}.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Comentario
 * @see ComentarioDTO
 */
public interface ComentarioService {

    /**
     * Crea un comentario de un usuario sobre una película.
     *
     * <p>Este método se utiliza en {@link cinefilosAnonimos.controller.PeliculaController#comentar(Long, String)}.</p>
     *
     * @param usuarioId  ID del usuario que realiza el comentario
     * @param peliculaId ID de la película comentada
     * @param dto        Datos del comentario
     * @return el {@link Comentario} creado
     */
    Comentario crearComentario(Long usuarioId, Long peliculaId, ComentarioDTO dto);

    /**
     * Edita un comentario existente.
     *
     * <p>Metodo creado para su implementacion en versiones futuras.</p>
     *
     * @param comentarioId ID del comentario a editar
     * @param dto          Datos actualizados del comentario
     * @return el {@link Comentario} actualizado
     */
    Comentario editarComentario(Long comentarioId, ComentarioDTO dto);

    /**
     * Elimina un comentario por su ID.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#borrarComentario(Long, org.springframework.web.servlet.mvc.support.RedirectAttributes)}.</p>
     *
     * @param comentarioId ID del comentario a eliminar
     */
    void eliminarComentario(Long comentarioId);

    /**
     * Obtiene el ID de la película asociada a un comentario.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#borrarComentario(Long, org.springframework.web.servlet.mvc.support.RedirectAttributes)}
     * para redirigir a la página de la película después de eliminar un comentario.</p>
     *
     * @param comentarioId ID del comentario
     * @return ID de la película asociada
     */
    Long buscarPeliculaIdPorComentario(Long comentarioId);

    /**
     * Lista todos los comentarios de una película, ordenados según la cantidad de likes.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.PeliculaController#verPelicula(Long, org.springframework.ui.Model)}.</p>
     *
     * @param peliculaId ID de la película
     * @return lista de {@link Comentario} ordenada
     */
    List<Comentario> listarComentariosPorPeliculaOrdenados(Long peliculaId);

    /**
     * Lista todos los comentarios realizados por un usuario.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.UsuarioController#verPerfil(org.springframework.ui.Model, java.security.Principal)}
     * y en {@link cinefilosAnonimos.controller.AdminController#perfilAdmin(org.springframework.ui.Model, java.security.Principal)}.</p>
     *
     * @param idUsuario ID del usuario
     * @return lista de {@link Comentario} del usuario
     */
    List<Comentario> listarPorUsuario(Long idUsuario);
    
    /**
     * Lista todos los comentarios existentes en el sistema.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#perfilAdmin(org.springframework.ui.Model, java.security.Principal)}.</p>
     *
     * @return lista de todos los {@link Comentario}
     */
    List<Comentario> listarTodos();
}
