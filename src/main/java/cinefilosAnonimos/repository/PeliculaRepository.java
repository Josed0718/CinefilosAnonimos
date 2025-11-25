package cinefilosAnonimos.repository;

import cinefilosAnonimos.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio encargado de gestionar el acceso y consulta de datos relacionados
 * con la entidad {@link Pelicula}.
 *
 * <p>Incluye métodos para buscar películas por ranking, género y subgénero,
 * utilizando consultas derivadas basadas en el nombre de los métodos.</p>
 *
 * @author Jose David Garcia Campos
 * @see Pelicula
 */
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    /**
     * Obtiene todas las películas ordenadas de forma descendente
     * según su ranking promedio.
     *
     * @return lista de películas ordenadas por ranking
     */
    List<Pelicula> findAllByOrderByRankingPromedioDesc();

    /**
     * Busca todas las películas que coinciden con un género y subgénero
     * específicos, ordenadas por su ranking promedio de forma descendente.
     *
     * @param generoId     ID del género
     * @param subgeneroId  ID del subgénero
     * @return lista de películas filtradas y ordenadas por ranking
     */
    List<Pelicula> findByGeneroIdAndSubgeneroIdOrderByRankingPromedioDesc(
            Long generoId,
            Long subgeneroId
    );

    /**
     * Obtiene todas las películas asociadas a un género específico,
     * ordenadas de mayor a menor según su ranking promedio.
     *
     * @param generoId ID del género
     * @return lista de películas filtradas por género y ordenadas por ranking
     */
    List<Pelicula> findByGeneroIdOrderByRankingPromedioDesc(Long generoId);
}
