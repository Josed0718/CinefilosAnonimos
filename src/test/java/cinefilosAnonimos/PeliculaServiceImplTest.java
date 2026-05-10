package cinefilosAnonimos;

import cinefilosAnonimos.model.Calificacion;
import cinefilosAnonimos.model.Pelicula;
import cinefilosAnonimos.repository.CalificacionRepository;
import cinefilosAnonimos.repository.PeliculaRepository;
import cinefilosAnonimos.service.impl.PeliculaServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PeliculaServiceImplTest {

	@Mock
	private PeliculaRepository peliculaRepo;

	@Mock
	private CalificacionRepository calificacionRepo;

	@InjectMocks
	private PeliculaServiceImpl peliculaService;

	@Test
	void guardarPelicula() {

		Pelicula pelicula = new Pelicula();
		pelicula.setTitulo("Batman");

		when(peliculaRepo.save(pelicula)).thenReturn(pelicula);

		Pelicula resultado = peliculaService.guardar(pelicula);

		assertNotNull(resultado);
		assertEquals("Batman", resultado.getTitulo());

		verify(peliculaRepo).save(pelicula);
	}

	@Test
	void buscarPorIdRetornaPelicula() {

		Pelicula pelicula = new Pelicula();
		pelicula.setId(1L);

		when(peliculaRepo.findById(1L)).thenReturn(Optional.of(pelicula));

		Pelicula resultado = peliculaService.buscarPorId(1L);

		assertNotNull(resultado);

		verify(peliculaRepo).findById(1L);
	}

	@Test
	void listarTodas() {

		List<Pelicula> peliculas = Arrays.asList(new Pelicula(), new Pelicula());

		when(peliculaRepo.findAll()).thenReturn(peliculas);

		List<Pelicula> resultado = peliculaService.listarTodas();

		assertEquals(2, resultado.size());

		verify(peliculaRepo).findAll();
	}

	@Test
	void eliminarEliminaPelicula() {

		peliculaService.eliminar(1L);

		verify(peliculaRepo).deleteById(1L);
	}

	@Test
	void recalcularRankingActualizaPromedio() {

		Pelicula pelicula = new Pelicula();
		pelicula.setId(1L);

		Calificacion c1 = new Calificacion();
		c1.setPuntaje(4);

		Calificacion c2 = new Calificacion();
		c2.setPuntaje(5);

		List<Calificacion> calificaciones = Arrays.asList(c1, c2);

		when(peliculaRepo.findById(1L)).thenReturn(Optional.of(pelicula));

		when(calificacionRepo.findByPeliculaId(1L)).thenReturn(calificaciones);

		peliculaService.recalcularRanking(1L);

		assertEquals(4.5, pelicula.getRankingPromedio());

		verify(peliculaRepo).save(pelicula);
	}

	@Test
	void recalcularRankingSiNoHayCalificaciones() {

		Pelicula pelicula = new Pelicula();
		pelicula.setId(1L);

		when(peliculaRepo.findById(1L)).thenReturn(Optional.of(pelicula));

		when(calificacionRepo.findByPeliculaId(1L)).thenReturn(Collections.emptyList());

		peliculaService.recalcularRanking(1L);

		assertEquals(0.0, pelicula.getRankingPromedio());

		verify(peliculaRepo).save(pelicula);
	}
}
