package cinefilosAnonimos;

import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.LikeComentario;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.ComentarioRepository;
import cinefilosAnonimos.repository.LikeComentarioRepository;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.impl.LikeComentarioServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class LikeComentarioServiceImplTest {

	@Mock
	private LikeComentarioRepository likeRepo;

	@Mock
	private ComentarioRepository comentarioRepo;

	@Mock
	private UsuarioRepository usuarioRepo;

	@InjectMocks
	private LikeComentarioServiceImpl likeService;

	@Test
	void darLikeGuardaLikeYActualizaContador() {

		Usuario usuario = new Usuario();
		usuario.setId(1L);

		Comentario comentario = new Comentario();
		comentario.setId(1L);
		comentario.setLikesCount(0L);

		when(likeRepo.findByUsuarioIdAndComentarioId(1L, 1L)).thenReturn(Optional.empty());

		when(usuarioRepo.findById(1L)).thenReturn(Optional.of(usuario));

		when(comentarioRepo.findById(1L)).thenReturn(Optional.of(comentario));

		likeService.darLike(1L, 1L);

		assertEquals(1, comentario.getLikesCount());

		verify(likeRepo).save(any(LikeComentario.class));
		verify(comentarioRepo).save(comentario);
	}

	@Test
	void darLikeExepcion() {

		LikeComentario like = new LikeComentario();

		when(likeRepo.findByUsuarioIdAndComentarioId(1L, 1L)).thenReturn(Optional.of(like));

		likeService.darLike(1L, 1L);

		verify(likeRepo, never()).save(any());
		verify(comentarioRepo, never()).save(any());
	}

	@Test
	void quitarLikeEliminaLikeYActualizaContador() {

		LikeComentario like = new LikeComentario();

		Comentario comentario = new Comentario();
		comentario.setId(1L);
		comentario.setLikesCount(5L);

		when(likeRepo.findByUsuarioIdAndComentarioId(1L, 1L)).thenReturn(Optional.of(like));

		when(comentarioRepo.findById(1L)).thenReturn(Optional.of(comentario));

		likeService.quitarLike(1L, 1L);

		assertEquals(4, comentario.getLikesCount());

		verify(likeRepo).delete(like);
		verify(comentarioRepo).save(comentario);
	}

	@Test
	void quitarLikeSiNoExisteLike() {

		when(likeRepo.findByUsuarioIdAndComentarioId(1L, 1L)).thenReturn(Optional.empty());

		likeService.quitarLike(1L, 1L);

		verify(likeRepo, never()).delete(any());
		verify(comentarioRepo, never()).save(any());
	}
}