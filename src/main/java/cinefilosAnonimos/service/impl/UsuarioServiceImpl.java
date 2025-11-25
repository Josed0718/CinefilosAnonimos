package cinefilosAnonimos.service.impl;

import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación de {@link UsuarioService} para la gestión de usuarios.
 *
 * <p>Proporciona métodos para buscar usuarios por su ID o por su nombre.</p>
 * 
 * @author Jose David
 * @see Usuario
 */
@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepo;

    /**
     * Busca un usuario por su ID.
     *
     * @param id ID del usuario
     * @return Usuario encontrado o {@code null} si no existe
     */
    @Override
    public Usuario buscarPorId(Long id) {
        return usuarioRepo.findById(id).orElse(null);
    }

    /**
     * Busca un usuario por su nombre.
     *
     * @param nombre Nombre del usuario
     * @return Usuario encontrado o {@code null} si no existe
     */
    @Override
    public Usuario buscarPorNombre(String nombre) {
        return usuarioRepo.findByNombre(nombre).orElse(null);
    }
}
