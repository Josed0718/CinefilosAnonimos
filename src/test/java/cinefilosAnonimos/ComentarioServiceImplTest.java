package cinefilosAnonimos;

import cinefilosAnonimos.dto.ComentarioDTO;
import cinefilosAnonimos.model.Comentario;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.ComentarioRepository;
import cinefilosAnonimos.repository.PeliculaRepository;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.impl.ComentarioServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ComentarioServiceImplTest {

	@Mock
	private ComentarioRepository comentarioRepository;

	@Mock
	private UsuarioRepository usuarioRepository;

	@Mock
	private PeliculaRepository peliculaRepository;

	@InjectMocks
	private ComentarioServiceImpl comentarioService;

	@Test
	void crearComentario() {

		Usuario usuario = new Usuario();
		usuario.setId(1L);

		Pelicula pelicula = new Pelicula();
		pelicula.setId(1L);

		ComentarioDTO dto = new ComentarioDTO();
		dto.setTexto("Muy buena película");

		Comentario comentario = new Comentario();
		comentario.setTexto(dto.getTexto());

		when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

		when(peliculaRepository.findById(1L)).thenReturn(Optional.of(pelicula));

		when(comentarioRepository.save(any(Comentario.class))).thenReturn(comentario);

		when(comentarioRepository.countByUsuarioId(1L)).thenReturn(3L);

		Comentario resultado = comentarioService.crearComentario(1L, 1L, dto);

		assertNotNull(resultado);
		assertEquals("Muy buena película", resultado.getTexto());

		verify(comentarioRepository).save(any(Comentario.class));
		verify(usuarioRepository).save(usuario);
	}

	@Test
	void crearComentarioAsignaRangos() {

		Usuario usuario = new Usuario();
		usuario.setId(1L);

		Pelicula pelicula = new Pelicula();
		pelicula.setId(1L);

		ComentarioDTO dto = new ComentarioDTO();
		dto.setTexto("Comentario");

		when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

		when(peliculaRepository.findById(1L)).thenReturn(Optional.of(pelicula));

		when(comentarioRepository.save(any(Comentario.class))).thenReturn(new Comentario());

		when(comentarioRepository.countByUsuarioId(1L)).thenReturn(6L);

		comentarioService.crearComentario(1L, 1L, dto);

		assertEquals("Cinéfilo Básico", usuario.getRango());

		verify(usuarioRepository).save(usuario);
	}

	@Test
	void editarComentario() {

		Comentario comentario = new Comentario();
		comentario.setTexto("Viejo comentario");

		ComentarioDTO dto = new ComentarioDTO();
		dto.setTexto("Nuevo comentario");

		when(comentarioRepository.findById(1L)).thenReturn(Optional.of(comentario));

		when(comentarioRepository.save(comentario)).thenReturn(comentario);

		Comentario resultado = comentarioService.editarComentario(1L, dto);

		assertEquals("Nuevo comentario", resultado.getTexto());

		verify(comentarioRepository).save(comentario);
	}

	@Test
	void eliminarComentario() {

		comentarioService.eliminarComentario(1L);

		verify(comentarioRepository).deleteById(1L);
	}

	@Test
	void listarTodos() {

		List<Comentario> comentarios = Arrays.asList(new Comentario(), new Comentario());

		when(comentarioRepository.findAll()).thenReturn(comentarios);

		List<Comentario> resultado = comentarioService.listarTodos();

		assertEquals(2, resultado.size());

		verify(comentarioRepository).findAll();
	}

	@Test
	void buscarPeliculaIdPorComentario() {

		Pelicula pelicula = new Pelicula();
		pelicula.setId(10L);

		Comentario comentario = new Comentario();
		comentario.setPelicula(pelicula);

		when(comentarioRepository.findById(1L)).thenReturn(Optional.of(comentario));

		Long resultado = comentarioService.buscarPeliculaIdPorComentario(1L);

		assertEquals(10L, resultado);

		verify(comentarioRepository).findById(1L);
	}

	@Test
	void buscarPeliculaIdPorComentarioExcepcion() {

		when(comentarioRepository.findById(1L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class,
				() -> comentarioService.buscarPeliculaIdPorComentario(1L));

		assertEquals("Comentario no encontrado", exception.getMessage());
	}
}