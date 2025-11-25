package cinefilosAnonimos.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.Genero;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.SubGenero;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.service.ComentarioService;
import cinefilosAnonimos.service.GeneroService;
import cinefilosAnonimos.service.PeliculaService;
import cinefilosAnonimos.service.SubgeneroService;
import cinefilosAnonimos.service.UsuarioService;

/**
 * Controlador encargado de la vista de usuario logueado, mostrando
 * el perfil del usuario y la lista de películas con filtros.
 *
 * <p>Servicios relacionados:</p>
 * <ul>
 *     <li>{@link PeliculaService}</li>
 *     <li>{@link GeneroService}</li>
 *     <li>{@link SubgeneroService}</li>
 *     <li>{@link UsuarioService}</li>
 *     <li>{@link ComentarioService}</li>
 * </ul>
 *
 * <p>Modelos relacionados:</p>
 * <ul>
 *     <li>{@link Pelicula}</li>
 *     <li>{@link Genero}</li>
 *     <li>{@link SubGenero}</li>
 *     <li>{@link Usuario}</li>
 *     <li>{@link Comentario}</li>
 * </ul>
 * 
 * @author José David García Campos
 */
@Controller
@RequestMapping("/usuario")
@PreAuthorize("hasAnyRole('ADMIN', 'USUARIO')")
public class UsuarioController {

    @Autowired
    private PeliculaService peliculaService;

    @Autowired
    private GeneroService generoService;

    @Autowired
    private SubgeneroService subgeneroService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ComentarioService comentarioService;

    /**
     * Muestra el perfil del usuario logueado junto con sus comentarios.
     *
     * @param model modelo para enviar datos a la vista
     * @param principal objeto Principal con información del usuario autenticado
     * @return plantilla Thymeleaf del perfil
     * 
     * @see UsuarioService#buscarPorNombre(String)
     * @see ComentarioService#listarPorUsuario(Long)
     */
    @GetMapping("/perfil")
    public String verPerfil(Model model, Principal principal) {
        Usuario usuario = usuarioService.buscarPorNombre(principal.getName());
        List<Comentario> comentarios = comentarioService.listarPorUsuario(usuario.getId());

        model.addAttribute("usuario", usuario);
        model.addAttribute("comentarios", comentarios);

        return "perfil";
    }

    /**
     * Muestra la lista de películas para el usuario, con opción de filtrar
     * por género y subgénero.
     *
     * @param generoId id del género seleccionado (opcional)
     * @param subgeneroId id del subgénero seleccionado (opcional)
     * @param model modelo para enviar datos a la vista
     * @param auth autenticación del usuario
     * @return plantilla Thymeleaf de películas del usuario
     * 
     * @see PeliculaService#listarPorRanking()
     * @see PeliculaService#filtrarPorGenero(Long)
     * @see PeliculaService#filtrarPorGeneroYSubgenero(Long, Long)
     * @see GeneroService#listarTodos()
     * @see SubgeneroService#listarPorGenero(Long)
     */
    @GetMapping("/peliculas")
    public String vistaPeliculas(@RequestParam(required = false) Long generoId,
                                 @RequestParam(required = false) Long subgeneroId,
                                 Model model, org.springframework.security.core.Authentication auth) {

        List<Pelicula> peliculas;
        if (generoId != null && subgeneroId != null) {
            peliculas = peliculaService.filtrarPorGeneroYSubgenero(generoId, subgeneroId);
        } else if (generoId != null) {
            peliculas = peliculaService.filtrarPorGenero(generoId);
        } else {
            peliculas = peliculaService.listarPorRanking();
        }

        List<Genero> generos = generoService.listarTodos();
        List<SubGenero> subgeneros = (generoId != null) ? subgeneroService.listarPorGenero(generoId) : List.of();

        model.addAttribute("peliculas", peliculas);
        model.addAttribute("generos", generos);
        model.addAttribute("subgeneros", subgeneros);
        model.addAttribute("generoIdSeleccionado", generoId);
        model.addAttribute("subgeneroIdSeleccionado", subgeneroId);

        return "peliculas_usuario";
    }
}
