package cinefilosAnonimos.controller;

import cinefilosAnonimos.model.Calificacion;
import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.service.CalificacionService;
import cinefilosAnonimos.service.ComentarioService;
import cinefilosAnonimos.service.LikeComentarioService;
import cinefilosAnonimos.service.PeliculaService;
import cinefilosAnonimos.service.SecurityService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Controlador encargado de las vistas públicas de la aplicación, incluyendo la
 * página principal, listado de películas públicas, página de error 403 y la
 * sección "Nosotros".
 *
 * <p>
 * Servicios relacionados:
 * </p>
 * <ul>
 * <li>{@link PeliculaService} – Para listar películas según ranking.</li>
 * </ul>
 *
 * <p>
 * Modelos relacionados:
 * </p>
 * <ul>
 * <li>{@link cinefilosAnonimos.model.Pelicula}</li>
 * </ul>
 * 
 * Autor: José David García Campos
 */
@Controller
public class VistaController {

	@Autowired
	private PeliculaService peliculaService;

	@Autowired
	private ComentarioService comentarioService;

	@Autowired
	private SecurityService securityService;

	@Autowired
	private CalificacionService calificacionService;

	/**
	 * Muestra la vista pública de películas con ranking.
	 *
	 * @param model modelo para enviar datos a la vista
	 * @return plantilla Thymeleaf de películas públicas
	 *
	 * @see PeliculaService#listarPorRanking()
	 */
	@GetMapping({ "/", "/peliculasPublic" })
	public String vistaPublica(Model model) {
		model.addAttribute("usuario", null);
		model.addAttribute("peliculas", peliculaService.listarPorRanking());
		model.addAttribute("esAdmin", false);
		model.addAttribute("publico", true); // bandera para mostrar botones login/registro

		return "peliculas";
	}

	/**
	 * Muestra la página de error 403 (acceso denegado).
	 *
	 * @return plantilla Thymeleaf de error 403
	 */
	@GetMapping("/403")
	public String error403() {
		return "error/403";
	}

	/**
	 * Muestra la sección "Nosotros" de la página.
	 *
	 * @return plantilla Thymeleaf de nosotros
	 */
	@GetMapping("/nosotros")
	public String nosotros() {
		return "nosotros";
	}

	@GetMapping("/{id}")
	public String verPelicula(@PathVariable Long id, Model model) {

		Pelicula pelicula = peliculaService.buscarPorId(id);
		if (pelicula == null) {
			return "redirect:/";
		}

		List<Comentario> comentarios = comentarioService.listarComentariosPorPeliculaOrdenados(id);
		Usuario usuario = securityService.getUsuarioLogueado();

		// ✅ Evitar error si no hay usuario
		List<Long> likesDelUsuario = new ArrayList<>();
		if (usuario != null) {
			likesDelUsuario = comentarios.stream()
					.filter(c -> c.getLikes().stream().anyMatch(l -> l.getUsuario().getId().equals(usuario.getId())))
					.map(Comentario::getId).collect(Collectors.toList());
		}

		// ✅ Calificación del usuario (solo si está logueado)
		Float calificacionUsuario = null;
		if (usuario != null) {
			calificacionUsuario = calificacionService.buscarPorUsuarioYPelicula(usuario.getId(), id)
					.map(Calificacion::getPuntaje).orElse(null);
		}

		model.addAttribute("pelicula", pelicula);
		model.addAttribute("comentarios", comentarios);
		model.addAttribute("usuario", usuario);
		model.addAttribute("likesDelUsuario", likesDelUsuario);
		model.addAttribute("calificacionUsuario", calificacionUsuario);

		return "pelicula_nr";
	}
}
