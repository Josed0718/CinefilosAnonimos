package cinefilosAnonimos.controller;

import cinefilosAnonimos.dto.ComentarioDTO;
import cinefilosAnonimos.model.Calificacion;
import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.service.CalificacionService;
import cinefilosAnonimos.service.ComentarioService;
import cinefilosAnonimos.service.LikeComentarioService;
import cinefilosAnonimos.service.PeliculaService;
import cinefilosAnonimos.service.SecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador encargado de gestionar la visualización de películas,
 * comentarios, likes y calificaciones de los usuarios.
 *
 * <p>Servicios relacionados:</p>
 * <ul>
 *     <li>{@link PeliculaService}</li>
 *     <li>{@link ComentarioService}</li>
 *     <li>{@link LikeComentarioService}</li>
 *     <li>{@link CalificacionService}</li>
 *     <li>{@link SecurityService}</li>
 * </ul>
 *
 * <p>Modelos relacionados:</p>
 * <ul>
 *     <li>{@link Pelicula}</li>
 *     <li>{@link Comentario}</li>
 *     <li>{@link Usuario}</li>
 *     <li>{@link Calificacion}</li>
 * </ul>
 *
 * @author José David García Campos
 */
@Controller
@RequestMapping("/pelicula")
@PreAuthorize("hasAnyRole('ADMIN', 'USUARIO')")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    @Autowired
    private ComentarioService comentarioService;
    
    @Autowired
    private LikeComentarioService likeComentarioService;
    
    @Autowired
    private CalificacionService calificacionService;
    
    @Autowired
    private SecurityService securityService;

    /**
     * Muestra la página de una película específica con sus comentarios,
     * calificación del usuario y likes.
     *
     * @param id id de la película
     * @param model modelo para enviar datos a la vista
     * @return nombre de la plantilla Thymeleaf para la película
     *
     * @see PeliculaService#buscarPorId(Long)
     * @see ComentarioService#listarComentariosPorPeliculaOrdenados(Long)
     * @see CalificacionService#buscarPorUsuarioYPelicula(Long, Long)
     * @see SecurityService#getUsuarioLogueado()
     */
    @GetMapping("/{id}")
    public String verPelicula(@PathVariable Long id, Model model) {
        Pelicula pelicula = peliculaService.buscarPorId(id);
        if (pelicula == null) {
            return "redirect:/";
        }

        List<Comentario> comentarios = comentarioService.listarComentariosPorPeliculaOrdenados(id);
        Usuario usuario = securityService.getUsuarioLogueado();

        List<Long> likesDelUsuario = comentarios.stream()
                .filter(c -> c.getLikes().stream().anyMatch(l -> l.getUsuario().getId().equals(usuario.getId())))
                .map(Comentario::getId)
                .collect(Collectors.toList());

        model.addAttribute("likesDelUsuario", likesDelUsuario);

        Float calificacionUsuario = null;
        if (usuario != null) {
            calificacionUsuario = calificacionService.buscarPorUsuarioYPelicula(usuario.getId(), id)
                    .map(Calificacion::getPuntaje)
                    .orElse(null);
        }

        model.addAttribute("pelicula", pelicula);
        model.addAttribute("comentarios", comentarios);
        model.addAttribute("usuario", usuario);
        model.addAttribute("calificacionUsuario", calificacionUsuario);

        return "pelicula";
    }

    /**
     * Permite que un usuario comente en una película.
     *
     * @param id id de la película
     * @param texto contenido del comentario
     * @return redirección a la página de la película
     *
     * @see ComentarioService#crearComentario(Long, Long, ComentarioDTO)
     * @see SecurityService#getUsuarioLogueado()
     */
    @PostMapping("/{id}/comentar")
    public String comentar(@PathVariable Long id, @RequestParam String texto) {
        Usuario usuario = securityService.getUsuarioLogueado();
        if (usuario == null) {
            return "redirect:/login";
        }

        ComentarioDTO dto = new ComentarioDTO();
        dto.setTexto(texto);

        comentarioService.crearComentario(usuario.getId(), id, dto);

        return "redirect:/pelicula/" + id;
    }

    /**
     * Permite que un usuario dé like a un comentario.
     *
     * @param peliculaId id de la película
     * @param comentarioId id del comentario
     * @return redirección a la página de la película
     *
     * @see LikeComentarioService#darLike(Long, Long)
     * @see SecurityService#getUsuarioLogueado()
     */
    @PostMapping("/{peliculaId}/like/{comentarioId}")
    public String darLike(@PathVariable Long peliculaId, @PathVariable Long comentarioId) {
        Usuario usuario = securityService.getUsuarioLogueado();
        if (usuario == null) return "redirect:/login";

        likeComentarioService.darLike(usuario.getId(), comentarioId);

        return "redirect:/pelicula/" + peliculaId;
    }

    /**
     * Permite que un usuario retire su like de un comentario.
     *
     * @param peliculaId id de la película
     * @param comentarioId id del comentario
     * @return redirección a la página de la película
     *
     * @see LikeComentarioService#quitarLike(Long, Long)
     * @see SecurityService#getUsuarioLogueado()
     */
    @PostMapping("/{peliculaId}/unlike/{comentarioId}")
    public String quitarLike(@PathVariable Long peliculaId, @PathVariable Long comentarioId) {
        Usuario usuario = securityService.getUsuarioLogueado();
        if (usuario == null) return "redirect:/login";

        likeComentarioService.quitarLike(usuario.getId(), comentarioId);

        return "redirect:/pelicula/" + peliculaId;
    }

    /**
     * Permite que un usuario califique una película.
     *
     * @param id id de la película
     * @param puntaje puntaje otorgado por el usuario
     * @return redirección a la página de la película
     *
     * @see CalificacionService#calificar(Long, Long, float)
     * @see SecurityService#getUsuarioLogueado()
     */
    @PostMapping("/{id}/calificar")
    public String calificar(@PathVariable Long id, @RequestParam float puntaje) {
        Usuario usuario = securityService.getUsuarioLogueado();
        if (usuario == null) return "redirect:/login";

        calificacionService.calificar(usuario.getId(), id, puntaje);

        return "redirect:/pelicula/" + id;
    }
}
