package cinefilosAnonimos.service.impl;

import cinefilosAnonimos.model.Calificacion;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.CalificacionRepository;
import cinefilosAnonimos.repository.PeliculaRepository;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.CalificacionService;
import cinefilosAnonimos.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Implementación de {@link CalificacionService} para gestionar calificaciones de películas.
 * 
 * <p>Permite calificar una película por un usuario y buscar calificaciones existentes.</p>
 * 
 * <p>Se encarga de recalcular el ranking promedio de la película tras cada calificación.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Calificacion
 * @see Pelicula
 * @see Usuario
 */
@Service
public class CalificacionServiceImpl implements CalificacionService {

    @Autowired
    private CalificacionRepository calificacionRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private PeliculaRepository peliculaRepo;

    @Autowired
    private PeliculaService peliculaService;

    /**
     * Califica una película por un usuario.
     * 
     * <p>Si el usuario ya ha calificado la película, se actualiza la calificación existente.
     * Luego se recalcula el ranking promedio de la película.</p>
     *
     * @param usuarioId ID del usuario que califica
     * @param peliculaId ID de la película a calificar
     * @param puntaje puntaje otorgado
     */
    @Override
    public void calificar(Long usuarioId, Long peliculaId, float puntaje) {
        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        Pelicula pelicula = peliculaRepo.findById(peliculaId).orElseThrow();

        Calificacion cal = calificacionRepo
                .findByUsuarioIdAndPeliculaId(usuarioId, peliculaId)
                .orElse(new Calificacion());

        cal.setUsuario(usuario);
        cal.setPelicula(pelicula);
        cal.setPuntaje(puntaje);
        cal.setFecha(LocalDateTime.now());

        calificacionRepo.save(cal);

        peliculaService.recalcularRanking(peliculaId);
    }

    /**
     * Busca la calificación de una película realizada por un usuario específico.
     *
     * @param usuarioId ID del usuario
     * @param peliculaId ID de la película
     * @return {@link Optional} con la calificación si existe
     */
    @Override
    public Optional<Calificacion> buscarPorUsuarioYPelicula(Long usuarioId, Long peliculaId) {
        return calificacionRepo.findByUsuarioIdAndPeliculaId(usuarioId, peliculaId);
    }
}
