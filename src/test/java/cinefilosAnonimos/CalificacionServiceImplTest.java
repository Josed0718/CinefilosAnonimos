package cinefilosAnonimos;

import cinefilosAnonimos.model.Calificacion;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.CalificacionRepository;
import cinefilosAnonimos.repository.PeliculaRepository;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.PeliculaService;
import cinefilosAnonimos.service.impl.CalificacionServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalificacionServiceImplTest {

	@Mock
	private CalificacionRepository calificacionRepo;

	@Mock
	private UsuarioRepository usuarioRepo;

	@Mock
	private PeliculaRepository peliculaRepo;

	@Mock
	private PeliculaService peliculaService;

	@InjectMocks
	private CalificacionServiceImpl calificacionService;

	@Test
	void calificarGuardaCalificacion() {

		Usuario usuario = new Usuario();
		usuario.setId(1L);

		Pelicula pelicula = new Pelicula();
		pelicula.setId(1L);

		when(usuarioRepo.findById(1L)).thenReturn(Optional.of(usuario));

		when(peliculaRepo.findById(1L)).thenReturn(Optional.of(pelicula));

		when(calificacionRepo.findByUsuarioIdAndPeliculaId(1L, 1L)).thenReturn(Optional.empty());

		calificacionService.calificar(1L, 1L, 4.5f);

		verify(calificacionRepo).save(any(Calificacion.class));
		verify(peliculaService).recalcularRanking(1L);
	}

	@Test
	void calificarActualizaCalificacion() {

		Usuario usuario = new Usuario();
		usuario.setId(1L);

		Pelicula pelicula = new Pelicula();
		pelicula.setId(1L);

		Calificacion existente = new Calificacion();
		existente.setPuntaje(2f);

		when(usuarioRepo.findById(1L)).thenReturn(Optional.of(usuario));

		when(peliculaRepo.findById(1L)).thenReturn(Optional.of(pelicula));

		when(calificacionRepo.findByUsuarioIdAndPeliculaId(1L, 1L)).thenReturn(Optional.of(existente));

		calificacionService.calificar(1L, 1L, 5f);

		assertEquals(5f, existente.getPuntaje());

		verify(calificacionRepo).save(existente);
		verify(peliculaService).recalcularRanking(1L);
	}

	@Test
	void buscarPorUsuarioYPelicula() {

		Calificacion calificacion = new Calificacion();
		calificacion.setPuntaje(4f);

		when(calificacionRepo.findByUsuarioIdAndPeliculaId(1L, 1L)).thenReturn(Optional.of(calificacion));

		Optional<Calificacion> resultado = calificacionService.buscarPorUsuarioYPelicula(1L, 1L);

		assertTrue(resultado.isPresent());
		assertEquals(4f, resultado.get().getPuntaje());

		verify(calificacionRepo).findByUsuarioIdAndPeliculaId(1L, 1L);
	}

	@Test
	void buscarPorUsuarioYPeliculaVacio() {

		when(calificacionRepo.findByUsuarioIdAndPeliculaId(1L, 1L)).thenReturn(Optional.empty());

		Optional<Calificacion> resultado = calificacionService.buscarPorUsuarioYPelicula(1L, 1L);

		assertFalse(resultado.isPresent());

		verify(calificacionRepo).findByUsuarioIdAndPeliculaId(1L, 1L);
	}
}