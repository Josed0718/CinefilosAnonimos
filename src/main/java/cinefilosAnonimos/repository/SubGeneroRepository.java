package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.SubGenero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso a los datos de la entidad
 * {@link SubGenero}, que representa los subgéneros asociados a un {@link cinefilosAnonimos.model.Genero}.
 *
 * <p>Permite realizar operaciones CRUD y consultas derivadas para obtener
 * subgéneros según su género padre.</p>
 * 
 * @author Jose David Garcia Campos
 * @see SubGenero
 * @see cinefilosAnonimos.model.Genero
 */
public interface SubGeneroRepository extends JpaRepository<SubGenero, Long> {

    /**
     * Obtiene todos los subgéneros asociados a un género específico.
     *
     * @param generoId ID del género padre
     * @return lista de {@link SubGenero} que pertenecen al género
     */
    List<SubGenero> findByGeneroId(Long generoId);
}
