package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio encargado de gestionar el acceso a los datos relacionados con la
 * entidad {@link Genero}.
 *
 * <p>Permite realizar operaciones de consulta y persistencia sobre los géneros
 * registrados en el sistema.</p>
 *
 * @author Jose David Garcia Campos
 * @see Genero
 */
public interface GeneroRepository extends JpaRepository<Genero, Long> {
}
