package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio encargado de gestionar el acceso a los datos de la entidad
 * {@link Rol}, que representa los roles o permisos asignados a los usuarios.
 *
 * <p>Permite realizar operaciones CRUD y consultas derivadas para obtener roles
 * específicos por su nombre.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Rol
 */
public interface RolRepository extends JpaRepository<Rol, Long> {

    /**
     * Busca un rol por su nombre exacto.
     *
     * <p>Útil para asignar roles a usuarios durante el registro o la gestión
     * de permisos.</p>
     *
     * @param nombre Nombre del rol (por ejemplo: "ROLE_ADMIN", "ROLE_USUARIO")
     * @return el {@link Rol} que coincide con el nombre, o {@code null} si no existe
     */
    Rol findByNombre(String nombre);
}
