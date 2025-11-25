package cinefilosAnonimos.service;

import cinefilosAnonimos.model.Pelicula;
import java.util.List;

/**
 * Interfaz de servicio para la gestión de {@link Pelicula}.
 *
 * <p>Proporciona métodos para crear, buscar, listar, filtrar, eliminar y recalcular el ranking
 * de películas. Esta interfaz es utilizada principalmente por
 * {@link cinefilosAnonimos.controller.AdminController},
 * {@link cinefilosAnonimos.controller.UsuarioController} y
 * {@link cinefilosAnonimos.controller.VistaController}.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Pelicula
 */
public interface PeliculaService {

    /**
     * Guarda una película en la base de datos.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#registrar(cinefilosAnonimos.model.Pelicula, Long, Long, java.util.List)}.</p>
     *
     * @param pelicula Película a guardar
     * @return la {@link Pelicula} guardada
     */
    Pelicula guardar(Pelicula pelicula);

    /**
     * Busca una película por su ID.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.PeliculaController#verPelicula(Long, org.springframework.ui.Model)}
     * y en {@link cinefilosAnonimos.controller.AdminController#eliminar(Long)}.</p>
     *
     * @param id ID de la película
     * @return la {@link Pelicula} encontrada, o {@code null} si no existe
     */
    Pelicula buscarPorId(Long id);

    /**
     * Lista todas las películas existentes.
     *
     * <p>No se observa uso directo en los controllers enviados actualmente.</p>
     *
     * @return lista de {@link Pelicula}
     */
    List<Pelicula> listarTodas();

    /**
     * Lista todas las películas ordenadas por ranking promedio descendente.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.UsuarioController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}
     * y {@link cinefilosAnonimos.controller.VistaController#vistaPublica(org.springframework.ui.Model)}.</p>
     *
     * @return lista de {@link Pelicula} ordenada por ranking
     */
    List<Pelicula> listarPorRanking();

    /**
     * Filtra películas por género.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}
     * y {@link cinefilosAnonimos.controller.UsuarioController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}.</p>
     *
     * @param generoId ID del género
     * @return lista de {@link Pelicula} filtrada
     */
    List<Pelicula> filtrarPorGenero(Long generoId);

    /**
     * Filtra películas por género y subgénero.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}
     * y {@link cinefilosAnonimos.controller.UsuarioController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}.</p>
     *
     * @param generoId ID del género
     * @param subgeneroId ID del subgénero
     * @return lista de {@link Pelicula} filtrada
     */
    List<Pelicula> filtrarPorGeneroYSubgenero(Long generoId, Long subgeneroId);

    /**
     * Elimina una película por su ID.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#eliminar(Long)}.</p>
     *
     * @param id ID de la película a eliminar
     */
    void eliminar(Long id);

    /**
     * Recalcula el ranking promedio de una película basado en sus calificaciones.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.service.impl.CalificacionServiceImpl}.</p>
     *
     * @param peliculaId ID de la película
     */
    void recalcularRanking(Long peliculaId);
}
