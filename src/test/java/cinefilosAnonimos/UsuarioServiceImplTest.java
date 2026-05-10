package cinefilosAnonimos;

import cinefilosAnonimos.model.Usuario;
import cinefilosAnonimos.repository.UsuarioRepository;
import cinefilosAnonimos.service.impl.UsuarioServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceImplTest {

	@Mock
	private UsuarioRepository usuarioRepo;

	@InjectMocks
	private UsuarioServiceImpl usuarioService;

	@Test
	void buscarPorIdRetornaUsuario() {

		Usuario usuario = new Usuario();
		usuario.setId(1L);
		usuario.setNombre("Jose");

		when(usuarioRepo.findById(1L)).thenReturn(Optional.of(usuario));

		Usuario resultado = usuarioService.buscarPorId(1L);

		assertNotNull(resultado);
		assertEquals("Jose", resultado.getNombre());

		verify(usuarioRepo).findById(1L);
	}

	@Test
	void buscarPorIdExepcion() {

		when(usuarioRepo.findById(1L)).thenReturn(Optional.empty());

		Usuario resultado = usuarioService.buscarPorId(1L);

		assertNull(resultado);

		verify(usuarioRepo).findById(1L);
	}

	@Test
	void buscarPorNombreRetornaUsuario() {

		Usuario usuario = new Usuario();
		usuario.setNombre("Carlos");

		when(usuarioRepo.findByNombre("Carlos")).thenReturn(Optional.of(usuario));

		Usuario resultado = usuarioService.buscarPorNombre("Carlos");

		assertNotNull(resultado);
		assertEquals("Carlos", resultado.getNombre());

		verify(usuarioRepo).findByNombre("Carlos");
	}

	@Test
	void buscarPorNombreExepcion() {

		when(usuarioRepo.findByNombre("Pedro")).thenReturn(Optional.empty());

		Usuario resultado = usuarioService.buscarPorNombre("Pedro");

		assertNull(resultado);

		verify(usuarioRepo).findByNombre("Pedro");
	}
}