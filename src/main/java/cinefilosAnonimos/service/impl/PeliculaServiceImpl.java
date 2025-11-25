package cinefilosAnonimos.service.impl;

import cinefilosAnonimos.model.Calificacion;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.repository.CalificacionRepository;
import cinefilosAnonimos.repository.PeliculaRepository;
import cinefilosAnonimos.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de {@link PeliculaService} para la gestión de películas.
 *
 * <p>Permite guardar, buscar, listar, filtrar, eliminar y recalcular el ranking de películas.</p>
 *
 * @author Jose David
 * @see Pelicula
 * @see Calificacion
 */
@Service
public class PeliculaServiceImpl implements PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepo;

    @Autowired
    private CalificacionRepository calificacionRepo;

    /**
     * Guarda o actualiza una película en la base de datos.
     *
     * @param pelicula La película a guardar
     * @return La película guardada
     */
    @Override
    public Pelicula guardar(Pelicula pelicula) {
        return peliculaRepo.save(pelicula);
    }

    /**
     * Busca una película por su ID.
     *
     * @param id ID de la película
     * @return La película encontrada o {@code null} si no existe
     */
    @Override
    public Pelicula buscarPorId(Long id) {
        return peliculaRepo.findById(id).orElse(null);
    }

    /**
     * Lista todas las películas.
     *
     * @return Lista de todas las películas
     */
    @Override
    public List<Pelicula> listarTodas() {
        return peliculaRepo.findAll();
    }

    /**
     * Lista todas las películas ordenadas por ranking promedio descendente.
     *
     * @return Lista de películas ordenadas por ranking
     */
    @Override
    public List<Pelicula> listarPorRanking() {
        return peliculaRepo.findAllByOrderByRankingPromedioDesc();
    }

    /**
     * Filtra películas por un género específico, ordenadas por ranking descendente.
     *
     * @param generoId ID del género
     * @return Lista de películas filtradas
     */
    @Override
    public List<Pelicula> filtrarPorGenero(Long generoId) {
        return peliculaRepo.findByGeneroIdOrderByRankingPromedioDesc(generoId);
    }

    /**
     * Filtra películas por género y subgénero, ordenadas por ranking descendente.
     *
     * @param generoId ID del género
     * @param subgeneroId ID del subgénero
     * @return Lista de películas filtradas
     */
    @Override
    public List<Pelicula> filtrarPorGeneroYSubgenero(Long generoId, Long subgeneroId) {
        return peliculaRepo.findByGeneroIdAndSubgeneroIdOrderByRankingPromedioDesc(generoId, subgeneroId);
    }

    /**
     * Elimina una película por su ID.
     *
     * @param id ID de la película a eliminar
     */
    @Override
    public void eliminar(Long id) {
        peliculaRepo.deleteById(id);
    }

    /**
     * Recalcula el ranking promedio de una película según sus calificaciones.
     *
     * @param peliculaId ID de la película
     */
    @Override
    public void recalcularRanking(Long peliculaId) {
        Pelicula pelicula = peliculaRepo.findById(peliculaId).orElseThrow();

        List<Calificacion> calificaciones = calificacionRepo.findByPeliculaId(peliculaId);

        if (calificaciones.isEmpty()) {
            pelicula.setRankingPromedio(0.0);
        } else {
            double promedio = calificaciones.stream()
                    .mapToDouble(Calificacion::getPuntaje)
                    .average()
                    .orElse(0.0);
            pelicula.setRankingPromedio(promedio);
        }

        peliculaRepo.save(pelicula);
    }
}
