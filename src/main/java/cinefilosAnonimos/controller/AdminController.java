package cinefilosAnonimos.controller;

import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.Genero;
import cinefilosAnonimos.service.ComentarioService;
import cinefilosAnonimos.service.GeneroService;
import cinefilosAnonimos.service.PeliculaService;
import cinefilosAnonimos.service.PlataformaService;
import cinefilosAnonimos.service.SubgeneroService;
import cinefilosAnonimos.service.UsuarioService;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.Plataforma;
import cinefilosAnonimos.model.SubGenero;
import cinefilosAnonimos.model.Usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador encargado de gestionar todas las funcionalidades del panel
 * de administración, incluyendo registro y eliminación de películas,
 * gestión de comentarios, carga de géneros/subgéneros y visualización del perfil admin.
 *
 * <p>Servicios relacionados:</p>
 * <ul>
 *     <li>{@link GeneroService}</li>
 *     <li>{@link SubgeneroService}</li>
 *     <li>{@link PeliculaService}</li>
 *     <li>{@link ComentarioService}</li>
 *     <li>{@link PlataformaService}</li>
 *     <li>{@link UsuarioService}</li>
 * </ul>
 *
 * <p>Modelos relacionados:</p>
 * <ul>
 *     <li>{@link Pelicula}</li>
 *     <li>{@link Genero}</li>
 *     <li>{@link SubGenero}</li>
 *     <li>{@link Plataforma}</li>
 *     <li>{@link Comentario}</li>
 *     <li>{@link Usuario}</li>
 * </ul>
 *
 * @author José David García Campos
 */
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private GeneroService generoService;

    @Autowired
    private SubgeneroService subgeneroService;

    @Autowired
    private PeliculaService peliculaService;

    @Autowired
    private ComentarioService comentarioService;

    @Autowired
    private PlataformaService plataformaService;
    
    @Autowired
    private UsuarioService usuarioService;

    /**
     * Carga la vista principal del panel de administración.
     *
     * @param model modelo para enviar datos al frontend
     * @return vista del panel admin
     * @see GeneroService#listarTodos()
     * @see PlataformaService#listar()
     */
    @GetMapping("/panel")
    public String adminPanel(Model model) {

        List<Genero> generos = generoService.listarTodos();
        List<Plataforma> plataformas = plataformaService.listar();

        model.addAttribute("generos", generos);
        model.addAttribute("plataformas", plataformas);
        model.addAttribute("pelicula", new Pelicula());

        return "admin_panel";
    }

    /**
     * Obtiene los subgéneros asociados a un género.
     *
     * @param id identificador del género
     * @return lista de {@link SubGenero}
     * @see SubgeneroService#listarPorGenero(Long)
     */
    @GetMapping("/subgeneros/{id}")
    @ResponseBody
    public List<SubGenero> obtenerSubgeneros(@PathVariable Long id) {
        return subgeneroService.listarPorGenero(id);
    }

    /**
     * Registra una película con su género, subgénero y plataformas seleccionadas.
     *
     * @param pelicula objeto película enviado desde el formulario
     * @param generoId id del género seleccionado
     * @param subgeneroId id del subgénero seleccionado
     * @param plataformasIds ids de plataformas
     * @return redirección a la lista de películas admin
     *
     * @see PeliculaService#guardar(Pelicula)
     */
    @PostMapping("/peliculas/registrar")
    public String registrar(@ModelAttribute Pelicula pelicula,
                            @RequestParam Long generoId,
                            @RequestParam Long subgeneroId,
                            @RequestParam(required = false, name = "plataformas") List<Long> plataformasIds) {

        pelicula.setGenero(generoService.buscarPorId(generoId));
        pelicula.setSubgenero(subgeneroService.buscarPorId(subgeneroId));

        if (plataformasIds != null && !plataformasIds.isEmpty()) {
            List<Plataforma> plataformas = plataformaService.buscarPorIds(plataformasIds);
            pelicula.setPlataformas(plataformas);
        } else {
            pelicula.setPlataformas(new ArrayList<>());
        }

        peliculaService.guardar(pelicula);

        return "redirect:/admin/peliculas";
    }

    /**
     * Elimina un comentario y redirige a la película correspondiente.
     *
     * @param id id del comentario
     * @param redirectAttributes atributos para mostrar mensajes
     * @return redirección a la vista de la película relacionada
     *
     * @see ComentarioService#buscarPeliculaIdPorComentario(Long)
     * @see ComentarioService#eliminarComentario(Long)
     */
    @PostMapping("/comentario/borrar/{id}")
    public String borrarComentario(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {

            Long peliculaId = comentarioService.buscarPeliculaIdPorComentario(id);

            comentarioService.eliminarComentario(id);

            redirectAttributes.addFlashAttribute("mensajeExito", "Comentario eliminado correctamente.");

            return "redirect:/pelicula/" + peliculaId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se pudo eliminar el comentario.");
            return "redirect:/";
        }
    }

    /**
     * Vista de administración de películas con filtros por género y subgénero.
     *
     * @param generoId id del género seleccionado
     * @param subgeneroId id del subgénero seleccionado
     * @param model modelo para datos de la vista
     * @param auth autenticación actual
     * @return vista de películas admin
     *
     * @see PeliculaService#listarPorRanking()
     * @see PeliculaService#filtrarPorGenero(Long)
     * @see PeliculaService#filtrarPorGeneroYSubgenero(Long, Long)
     */
    @GetMapping("/peliculas")
    public String vistaPeliculas(@RequestParam(required = false) Long generoId,
                                 @RequestParam(required = false) Long subgeneroId,
                                 Model model, Authentication auth) {

        List<Pelicula> peliculas;

        if (generoId != null && subgeneroId != null) {
            peliculas = peliculaService.filtrarPorGeneroYSubgenero(generoId, subgeneroId);
        } else if (generoId != null) {
            peliculas = peliculaService.filtrarPorGenero(generoId);
        } else {
            peliculas = peliculaService.listarPorRanking();
        }

        List<Genero> generos = generoService.listarTodos();
        List<SubGenero> subgeneros = (generoId != null)
                ? subgeneroService.listarPorGenero(generoId)
                : List.of();

        model.addAttribute("peliculas", peliculas);
        model.addAttribute("generos", generos);
        model.addAttribute("subgeneros", subgeneros);
        model.addAttribute("generoIdSeleccionado", generoId);
        model.addAttribute("subgeneroIdSeleccionado", subgeneroId);

        return "peliculas_admin";
    }

    /**
     * Elimina una película por su id.
     *
     * @param id id de la película
     * @return redirección a la lista admin
     * @see PeliculaService#eliminar(Long)
     */
    @PostMapping("peliculas/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        peliculaService.eliminar(id);
        return "redirect:/admin/peliculas";
    }

    /**
     * Muestra el perfil del administrador, junto con los comentarios del sistema.
     *
     * @param model modelo para la vista
     * @param p autenticación del usuario actual
     * @return vista del perfil admin
     *
     * @see UsuarioService#buscarPorNombre(String)
     * @see ComentarioService#listarTodos()
     */
    @GetMapping("/perfil")
    public String perfilAdmin(Model model, Principal p) {

        Usuario user = usuarioService.buscarPorNombre(p.getName());
        List<Comentario> comentarios = comentarioService.listarTodos();

        model.addAttribute("usuario", user);
        model.addAttribute("comentarios", comentarios);

        return "perfil_admin";
    }
}
