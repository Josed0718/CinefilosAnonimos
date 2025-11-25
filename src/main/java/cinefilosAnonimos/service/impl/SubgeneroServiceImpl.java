package cinefilosAnonimos.service.impl;

import cinefilosAnonimos.model.SubGenero;
import cinefilosAnonimos.repository.SubGeneroRepository;
import cinefilosAnonimos.service.SubgeneroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación de {@link SubgeneroService} para la gestión de subgéneros.
 *
 * <p>Permite listar subgéneros por género y buscar un subgénero por su ID.</p>
 * 
 * @author Jose David
 * @see SubGenero
 */
@Service
public class SubgeneroServiceImpl implements SubgeneroService {

    @Autowired
    private SubGeneroRepository subgeneroRepository;

    /**
     * Lista todos los subgéneros asociados a un género específico.
     *
     * @param generoId ID del género
     * @return Lista de subgéneros
     */
    @Override
    public List<SubGenero> listarPorGenero(Long generoId) {
        return subgeneroRepository.findByGeneroId(generoId);
    }

    /**
     * Busca un subgénero por su ID.
     *
     * @param id ID del subgénero
     * @return El subgénero encontrado
     * @throws RuntimeException si no se encuentra el subgénero
     */
    @Override
    public SubGenero buscarPorId(Long id) {
        return subgeneroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subgénero no encontrado"));
    }
}
