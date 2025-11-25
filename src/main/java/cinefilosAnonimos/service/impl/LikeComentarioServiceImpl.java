package cinefilosAnonimos.service.impl;

import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.LikeComentario;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.ComentarioRepository;
import cinefilosAnonimos.repository.LikeComentarioRepository;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.LikeComentarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementación de {@link LikeComentarioService} para la gestión de likes en comentarios.
 * 
 * <p>Permite que un usuario pueda dar o quitar like a un comentario, 
 * actualizando también el contador de likes del comentario correspondiente.</p>
 * 
 * <p>No lanza excepción si el like ya existe al darlo o si no existe al quitarlo.</p>
 * 
 * @author Jose David Garcia Campos
 * @see LikeComentario
 * @see Comentario
 * @see Usuario
 */
@Service
public class LikeComentarioServiceImpl implements LikeComentarioService {

    @Autowired
    private LikeComentarioRepository likeRepo;

    @Autowired
    private ComentarioRepository comentarioRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    /**
     * Permite a un usuario dar like a un comentario.
     * Si el like ya existe, no realiza ninguna acción.
     *
     * @param usuarioId   ID del usuario que da el like
     * @param comentarioId ID del comentario al que se le da like
     */
    @Override
    public void darLike(Long usuarioId, Long comentarioId) {

        if (likeRepo.findByUsuarioIdAndComentarioId(usuarioId, comentarioId).isPresent()) {
            return;
        }

        Usuario usuario = usuarioRepo.findById(usuarioId).orElseThrow();
        Comentario comentario = comentarioRepo.findById(comentarioId).orElseThrow();

        LikeComentario like = new LikeComentario();
        like.setUsuario(usuario);
        like.setComentario(comentario);
        likeRepo.save(like);

        comentario.setLikesCount(comentario.getLikesCount() + 1);
        comentarioRepo.save(comentario);
    }

    /**
     * Permite a un usuario quitar su like de un comentario.
     * Si no existe el like, no realiza ninguna acción.
     *
     * @param usuarioId    ID del usuario que quita el like
     * @param comentarioId ID del comentario del que se quita el like
     */
    @Override
    public void quitarLike(Long usuarioId, Long comentarioId) {

        LikeComentario like = likeRepo.findByUsuarioIdAndComentarioId(usuarioId, comentarioId)
                .orElse(null);

        if (like == null) return;

        likeRepo.delete(like);

        Comentario comentario = comentarioRepo.findById(comentarioId).orElseThrow();
        comentario.setLikesCount(comentario.getLikesCount() - 1);
        comentarioRepo.save(comentario);
    }
}
