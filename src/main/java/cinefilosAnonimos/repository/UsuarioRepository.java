package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio encargado de gestionar el acceso a los datos de la entidad
 * {@link Usuario}, que representa a los usuarios registrados en el sistema.
 *
 * <p>Permite realizar operaciones CRUD y consultas derivadas para buscar
 * usuarios según distintos criterios.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Usuario
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su nombre de usuario único.
     *
     * <p>Útil para autenticación y validaciones durante el registro o inicio de sesión.</p>
     *
     * @param nombre Nombre del usuario
     * @return un {@link Optional} que contiene el {@link Usuario} si existe, o {@code empty} en caso contrario
     */
    Optional<Usuario> findByNombre(String nombre);
}
