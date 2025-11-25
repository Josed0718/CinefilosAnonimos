package cinefilosAnonimos.service.impl;

import cinefilosAnonimos.model.Genero;
import cinefilosAnonimos.repository.GeneroRepository;
import cinefilosAnonimos.service.GeneroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de {@link GeneroService} para la gestión de géneros de películas.
 * 
 * <p>Permite listar todos los géneros y buscar un género específico por su ID.</p>
 * 
 * <p>Se encarga de lanzar excepciones si no se encuentra un género solicitado.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Genero
 */
@Service
public class GeneroServiceImpl implements GeneroService {

    @Autowired
    private GeneroRepository generoRepository;

    /**
     * Lista todos los géneros disponibles en el sistema.
     *
     * @return lista de {@link Genero}
     */
    @Override
    public List<Genero> listarTodos() {
        return generoRepository.findAll();
    }

    /**
     * Busca un género por su ID.
     *
     * @param id ID del género a buscar
     * @return el {@link Genero} correspondiente
     * @throws RuntimeException si no se encuentra el género
     */
    @Override
    public Genero buscarPorId(Long id) {
        return generoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));
    }
}
