package cinefilosAnonimos;

import cinefilosAnonimos.model.Genero;
import cinefilosAnonimos.repository.GeneroRepository;
import cinefilosAnonimos.service.impl.GeneroServiceImpl;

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
class GeneroServiceImplTest {

	@Mock
	private GeneroRepository generoRepository;

	@InjectMocks
	private GeneroServiceImpl generoService;

	@Test
	void listarTodos() {

		Genero genero1 = new Genero();
		genero1.setId(1L);
		genero1.setNombre("Acción");

		Genero genero2 = new Genero();
		genero2.setId(2L);
		genero2.setNombre("Terror");

		List<Genero> generos = Arrays.asList(genero1, genero2);

		when(generoRepository.findAll()).thenReturn(generos);

		List<Genero> resultado = generoService.listarTodos();

		assertNotNull(resultado);
		assertEquals(2, resultado.size());

		verify(generoRepository).findAll();
	}

	@Test
	void buscarPorIdRetornaGenero() {

		Genero genero = new Genero();
		genero.setId(1L);
		genero.setNombre("Drama");

		when(generoRepository.findById(1L)).thenReturn(Optional.of(genero));

		Genero resultado = generoService.buscarPorId(1L);

		assertNotNull(resultado);
		assertEquals("Drama", resultado.getNombre());

		verify(generoRepository).findById(1L);
	}

	@Test
	void buscarPorIdExcepcion() {

		when(generoRepository.findById(1L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> generoService.buscarPorId(1L));

		assertEquals("Género no encontrado", exception.getMessage());

		verify(generoRepository).findById(1L);
	}
}