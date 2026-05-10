package cinefilosAnonimos;

import cinefilosAnonimos.model.SubGenero;
import cinefilosAnonimos.repository.SubGeneroRepository;
import cinefilosAnonimos.service.impl.SubgeneroServiceImpl;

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
class SubgeneroServiceImplTest {

	@Mock
	private SubGeneroRepository subgeneroRepository;

	@InjectMocks
	private SubgeneroServiceImpl subgeneroService;

	@Test
	void listarPorGeneroListaSubgeneros() {

		SubGenero sub1 = new SubGenero();
		sub1.setId(1L);
		sub1.setNombre("Psicológico");

		SubGenero sub2 = new SubGenero();
		sub2.setId(2L);
		sub2.setNombre("Slasher");

		List<SubGenero> lista = Arrays.asList(sub1, sub2);

		when(subgeneroRepository.findByGeneroId(1L)).thenReturn(lista);

		List<SubGenero> resultado = subgeneroService.listarPorGenero(1L);

		assertNotNull(resultado);
		assertEquals(2, resultado.size());

		verify(subgeneroRepository).findByGeneroId(1L);
	}

	@Test
	void buscarPorIdRetornaSubGenero() {

		SubGenero subGenero = new SubGenero();
		subGenero.setId(1L);
		subGenero.setNombre("Thriller");

		when(subgeneroRepository.findById(1L)).thenReturn(Optional.of(subGenero));

		SubGenero resultado = subgeneroService.buscarPorId(1L);

		assertNotNull(resultado);
		assertEquals("Thriller", resultado.getNombre());

		verify(subgeneroRepository).findById(1L);
	}

	@Test
	void buscarPorIdExcepcion() {

		when(subgeneroRepository.findById(1L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> subgeneroService.buscarPorId(1L));

		assertEquals("Subgénero no encontrado", exception.getMessage());

		verify(subgeneroRepository).findById(1L);
	}
}