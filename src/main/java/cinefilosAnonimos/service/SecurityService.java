package cinefilosAnonimos.service;

import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;

/**
 * Servicio de seguridad para autenticación y obtención del usuario logueado.
 *
 * <p>Implementa {@link UserDetailsService} para Spring Security. Permite cargar usuarios por nombre
 * y obtener información del usuario actualmente autenticado.</p>
 * 
 * 
 * @author Jose David Garcia Campos
 * @see Usuario
 * @see org.springframework.security.core.userdetails.UserDetailsService
 */
@Service
public class SecurityService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Carga un usuario por su nombre de usuario.
     *
     * <p>Se utiliza internamente por Spring Security durante la autenticación.</p>
     *
     * @param nombreUsuario nombre del usuario
     * @return detalles de usuario para Spring Security
     * @throws UsernameNotFoundException si no se encuentra el usuario
     */
    @Override
    public UserDetails loadUserByUsername(String nombreUsuario) throws UsernameNotFoundException {

        Usuario usuario = usuarioRepository.findByNombre(nombreUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        Collection<SimpleGrantedAuthority> authorities =
                usuario.getRoles().stream()
                        .map(rol -> new SimpleGrantedAuthority(rol.getNombre()))
                        .toList();

        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getNombre())
                .password(usuario.getPassword())
                .authorities(authorities)
                .build();
    }

    /**
     * Obtiene el usuario actualmente logueado.
     *
     * @return el {@link Usuario} logueado o {@code null} si no hay sesión activa
     */
    public Usuario getUsuarioLogueado() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String nombreUsuario;

        if (principal instanceof UserDetails) {
            nombreUsuario = ((UserDetails) principal).getUsername();
        } else {
            nombreUsuario = principal.toString();
        }

        return usuarioRepository.findByNombre(nombreUsuario).orElse(null);
    }
}
