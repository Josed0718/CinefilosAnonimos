package cinefilosAnonimos.controller;

import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.service.RegistroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador encargado de gestionar las operaciones de autenticación
 * y registro de nuevos usuarios. Incluye la vista de login y el formulario
 * de registro junto con su procesamiento.
 *
 * <p>Servicios relacionados:</p>
 * <ul>
 *     <li>{@link RegistroService} – Maneja la lógica de creación y validación de usuarios.</li>
 * </ul>
 *
 * <p>Modelos relacionados:</p>
 * <ul>
 *     <li>{@link Usuario}</li>
 * </ul>
 *
 * @author José David García Campos
 */
@Controller
public class AuthController {

    @Autowired
    private RegistroService registroService;

    /**
     * Muestra la vista de inicio de sesión.
     *
     * @return nombre de la plantilla Thymeleaf para el login
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * Muestra el formulario de registro de usuario.
     *
     * @param model modelo para enviar un objeto {@link Usuario} vacío a la vista
     * @return plantilla del registro
     */
    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    /**
     * Procesa el registro de un nuevo usuario. Si ocurre un error
     * (por ejemplo, email o username ya existente), el formulario
     * vuelve a mostrarse con el mensaje correspondiente.
     *
     * @param usuario objeto enviado por el formulario
     * @param result resultado de la validación (no usado pero necesario para el form)
     * @param model modelo para mostrar mensajes en la vista
     * @return redirección al login en caso de éxito, o al registro si ocurre error
     *
     * @see RegistroService#registrarUsuario(Usuario)
     */
    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute Usuario usuario, BindingResult result, Model model) {

        try {
            registroService.registrarUsuario(usuario);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "registro";
        }

        return "redirect:/login?registrado";
    }
}
