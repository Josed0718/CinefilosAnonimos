package cinefilosAnonimos.service;

import java.util.List;
import cinefilosAnonimos.model.Genero;

/**
 * Interfaz de servicio para la gestión de {@link Genero}.
 *
 * <p>Proporciona métodos para consultar géneros de películas.
 * Esta interfaz es utilizada principalmente por
 * {@link cinefilosAnonimos.controller.AdminController} y
 * {@link cinefilosAnonimos.controller.UsuarioController}.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Genero
 */
public interface GeneroService {

    /**
     * Busca un género por su ID.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#registrar(cinefilosAnonimos.model.Pelicula, Long, Long, java.util.List)}
     * y en {@link cinefilosAnonimos.controller.AdminController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}
     * y {@link cinefilosAnonimos.controller.UsuarioController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}.</p>
     *
     * @param id ID del género
     * @return el {@link Genero} encontrado
     */
    Genero buscarPorId(Long id);

    /**
     * Lista todos los géneros existentes en el sistema.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#adminPanel(org.springframework.ui.Model)}
     * y en {@link cinefilosAnonimos.controller.AdminController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}
     * y {@link cinefilosAnonimos.controller.UsuarioController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}.</p>
     *
     * @return lista de {@link Genero}
     */
    List<Genero> listarTodos();
}
