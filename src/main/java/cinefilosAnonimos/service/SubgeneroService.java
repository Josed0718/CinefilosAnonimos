package cinefilosAnonimos.service;

import java.util.List;
import cinefilosAnonimos.model.SubGenero;

/**
 * Servicio para la gestión de {@link SubGenero}.
 *
 * <p>Proporciona métodos para listar subgéneros de un género específico y buscar un subgénero por ID.
 * Esta interfaz es utilizada principalmente por:
 * <ul>
 *   <li>{@link cinefilosAnonimos.controller.AdminController}</li>
 *   <li>{@link cinefilosAnonimos.controller.UsuarioController}</li>
 * </ul>
 * </p>
 * 
 * <p>Los métodos permiten filtrar subgéneros según el género seleccionado y recuperar detalles de un subgénero.</p>
 * 
 * @author Jose David Garcia Campos
 * @see SubGenero
 */
public interface SubgeneroService {

    /**
     * Lista todos los subgéneros asociados a un género específico.
     *
     * <p>Se utiliza en:
     * <ul>
     *   <li>{@link cinefilosAnonimos.controller.AdminController#obtenerSubgeneros(Long)}</li>
     *   <li>{@link cinefilosAnonimos.controller.AdminController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}</li>
     *   <li>{@link cinefilosAnonimos.controller.UsuarioController#vistaPeliculas(Long, Long, org.springframework.ui.Model, org.springframework.security.core.Authentication)}</li>
     * </ul>
     * </p>
     *
     * @param generoId ID del género
     * @return lista de {@link SubGenero} pertenecientes al género
     */
    List<SubGenero> listarPorGenero(Long generoId);

    /**
     * Busca un subgénero por su ID.
     *
     * <p>Se utiliza en:
     * <ul>
     *   <li>{@link cinefilosAnonimos.controller.AdminController#registrar(cinefilosAnonimos.model.Pelicula, Long, Long, java.util.List)}</li>
     * </ul>
     * </p>
     *
     * @param id ID del subgénero
     * @return el {@link SubGenero} encontrado
     */
    SubGenero buscarPorId(Long id);
}
