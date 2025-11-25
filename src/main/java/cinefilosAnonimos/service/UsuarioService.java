package cinefilosAnonimos.service;

import cinefilosAnonimos.model.Usuario;

/**
 * Servicio para la gestión de {@link Usuario}.
 *
 * <p>Proporciona métodos para buscar usuarios por ID o por nombre.
 * Esta interfaz es utilizada principalmente por:
 * <ul>
 *   <li>{@link cinefilosAnonimos.controller.AdminController}</li>
 *   <li>{@link cinefilosAnonimos.controller.UsuarioController}</li>
 * </ul>
 * </p>
 * 
 * <p>Los métodos permiten obtener información del usuario para su perfil o para operaciones administrativas.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Usuario
 */
public interface UsuarioService {

    /**
     * Busca un usuario por su ID.
     *
     * <p>Se utiliza en:
     * <ul>
     *   <li>{@link cinefilosAnonimos.controller.AdminController#perfilAdmin(org.springframework.ui.Model, java.security.Principal)}</li>
     * </ul>
     * </p>
     *
     * @param id ID del usuario
     * @return el {@link Usuario} encontrado
     */
    Usuario buscarPorId(Long id);

    /**
     * Busca un usuario por su nombre.
     *
     * <p>Se utiliza en:
     * <ul>
     *   <li>{@link cinefilosAnonimos.controller.AdminController#perfilAdmin(org.springframework.ui.Model, java.security.Principal)}</li>
     *   <li>{@link cinefilosAnonimos.controller.UsuarioController#verPerfil(org.springframework.ui.Model, java.security.Principal)}</li>
     * </ul>
     * </p>
     *
     * @param nombre nombre del usuario
     * @return el {@link Usuario} encontrado
     */
    Usuario buscarPorNombre(String nombre);
}
