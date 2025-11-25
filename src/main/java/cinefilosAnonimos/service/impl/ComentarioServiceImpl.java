package cinefilosAnonimos.service.impl;

import cinefilosAnonimos.dto.ComentarioDTO;
import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.ComentarioRepository;
import cinefilosAnonimos.repository.PeliculaRepository;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.ComentarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Implementación de {@link ComentarioService} para gestionar comentarios de usuarios.
 * 
 * <p>Permite crear, editar, eliminar y listar comentarios, además de calcular rangos
 * de usuario según su actividad de comentarios.</p>
 * 
 * <p>El método {@link #editarComentario(Long, ComentarioDTO)} actualmente no está en uso
 * pero se incluye para futuras versiones.</p>
 * 
 * <p>El servicio actualiza el rango del usuario automáticamente al crear comentarios.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Comentario
 * @see Usuario
 * @see Pelicula
 */
@Service
public class ComentarioServiceImpl implements ComentarioService {

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PeliculaRepository peliculaRepository;

    /**
     * Crea un comentario para una película por un usuario.
     * 
     * <p>Actualiza el rango del usuario según la cantidad de comentarios realizados.</p>
     *
     * @param usuarioId ID del usuario que comenta
     * @param peliculaId ID de la película comentada
     * @param dto datos del comentario
     * @return el {@link Comentario} guardado
     */
    @Override
    public Comentario crearComentario(Long usuarioId, Long peliculaId, ComentarioDTO dto) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Pelicula pelicula = peliculaRepository.findById(peliculaId)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));

        Comentario comentario = new Comentario();
        comentario.setTexto(dto.getTexto());
        comentario.setFechaCreacion(LocalDateTime.now());
        comentario.setUsuario(usuario);
        comentario.setPelicula(pelicula);
        comentario.setLikesCount(0L);

        Comentario guardado = comentarioRepository.save(comentario);

        // ---- SISTEMA DE RANGOS ----
        long totalComentarios = comentarioRepository.countByUsuarioId(usuario.getId());

        String nuevoRango;
        if (totalComentarios >= 10) {
            nuevoRango = "Cinéfilo Avanzado";
        } else if (totalComentarios >= 5) {
            nuevoRango = "Cinéfilo Básico";
        } else {
            nuevoRango = "Nuevo Usuario";
        }

        usuario.setRango(nuevoRango);
        usuarioRepository.save(usuario);

        return guardado;
    }

    /**
     * Edita un comentario existente.
     * 
     * <p>Actualmente no se utiliza en la aplicación, pero está disponible para futuras versiones.</p>
     *
     * @param comentarioId ID del comentario a editar
     * @param dto datos actualizados del comentario
     * @return el {@link Comentario} actualizado
     */
    @Override
    public Comentario editarComentario(Long comentarioId, ComentarioDTO dto) {
        Comentario comentario = comentarioRepository.findById(comentarioId)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado"));

        comentario.setTexto(dto.getTexto());

        return comentarioRepository.save(comentario);
    }

    /**
     * Elimina un comentario por su ID.
     *
     * @param comentarioId ID del comentario a eliminar
     */
    @Override
    public void eliminarComentario(Long comentarioId) {
        comentarioRepository.deleteById(comentarioId);
    }

    /**
     * Lista comentarios de una película ordenados por cantidad de likes descendente.
     *
     * @param peliculaId ID de la película
     * @return lista de {@link Comentario} ordenados
     */
    @Override
    public List<Comentario> listarComentariosPorPeliculaOrdenados(Long peliculaId) {
        return comentarioRepository.findByPeliculaIdOrderByLikesCountDesc(peliculaId);
    }

    /**
     * Obtiene el ID de la película asociada a un comentario.
     *
     * @param comentarioId ID del comentario
     * @return ID de la película
     */
    @Override
    public Long buscarPeliculaIdPorComentario(Long comentarioId) {
        return comentarioRepository.findById(comentarioId)
                .map(c -> c.getPelicula().getId())
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado"));
    }

    /**
     * Lista todos los comentarios realizados por un usuario.
     *
     * @param idUsuario ID del usuario
     * @return lista de {@link Comentario}
     */
    @Override
    public List<Comentario> listarPorUsuario(Long idUsuario) {
        return comentarioRepository.findByUsuarioId(idUsuario);
    }

    /**
     * Lista todos los comentarios en el sistema.
     *
     * @return lista de {@link Comentario}
     */
    @Override
    public List<Comentario> listarTodos() {
        return comentarioRepository.findAll();
    }
}
