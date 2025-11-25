package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.Plataforma;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio encargado de gestionar el acceso a los datos de la entidad
 * {@link Plataforma}, que representa los servicios o plataformas donde una película
 * puede estar disponible (por ejemplo: Netflix, Amazon Prime, etc.).
 *
 * <p>Este repositorio permite realizar operaciones CRUD y consultas derivadas para
 * la entidad {@link Plataforma}.</p>
 *
 * @author Jose David Garcia Campos
 * @see Plataforma
 */
public interface PlataformaRepository extends JpaRepository<Plataforma, Long> {
}
