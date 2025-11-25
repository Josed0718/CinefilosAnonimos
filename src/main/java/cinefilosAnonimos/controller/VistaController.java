package cinefilosAnonimos.controller;

import cinefilosAnonimos.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador encargado de las vistas públicas de la aplicación,
 * incluyendo la página principal, listado de películas públicas,
 * página de error 403 y la sección "Nosotros".
 *
 * <p>Servicios relacionados:</p>
 * <ul>
 *     <li>{@link PeliculaService} – Para listar películas según ranking.</li>
 * </ul>
 *
 * <p>Modelos relacionados:</p>
 * <ul>
 *     <li>{@link cinefilosAnonimos.model.Pelicula}</li>
 * </ul>
 * 
 * Autor: José David García Campos
 */
@Controller
public class VistaController {

    @Autowired
    private PeliculaService peliculaService;

    /**
     * Muestra la vista pública de películas con ranking.
     *
     * @param model modelo para enviar datos a la vista
     * @return plantilla Thymeleaf de películas públicas
     *
     * @see PeliculaService#listarPorRanking()
     */
    @GetMapping({"/", "/peliculasPublic"})
    public String vistaPublica(Model model) {
        model.addAttribute("usuario", null);
        model.addAttribute("peliculas", peliculaService.listarPorRanking());
        model.addAttribute("esAdmin", false);
        model.addAttribute("publico", true);  // bandera para mostrar botones login/registro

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
}
