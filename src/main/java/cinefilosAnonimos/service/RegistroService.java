package cinefilosAnonimos.service;

import cinefilosAnonimos.model.Rol;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.RolRepository;
import cinefilosAnonimos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Servicio para el registro de {@link Usuario}.
 *
 * <p>Proporciona métodos para crear un nuevo usuario, asignarle un rol y establecer su rango inicial.
 * Esta clase es utilizada principalmente por {@link cinefilosAnonimos.controller.AuthController}.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Usuario
 */
@Service
public class RegistroService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AuthController#registrarUsuario(Usuario, org.springframework.validation.BindingResult, org.springframework.ui.Model)}.</p>
     * <p>El método valida que el nombre de usuario no esté en uso, encripta la contraseña,
     * asigna el rol {@code ROLE_USUARIO} y establece el rango inicial como "Nuevo".</p>
     *
     * @param usuario Usuario a registrar
     * @return el {@link Usuario} registrado
     * @throws RuntimeException si el nombre de usuario ya existe
     */
    public Usuario registrarUsuario(Usuario usuario) {

        if (usuarioRepository.findByNombre(usuario.getNombre()).isPresent()) {
            throw new RuntimeException("El nombre de usuario ya está en uso");
        }

        // Encriptar contraseña
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // Asignar rol USUARIO
        Rol rolUsuario = rolRepository.findByNombre("ROLE_USUARIO");
        usuario.getRoles().add(rolUsuario);

        // Asignar rango por defecto
        usuario.setRango("Nuevo");

        return usuarioRepository.save(usuario);
    }
}
