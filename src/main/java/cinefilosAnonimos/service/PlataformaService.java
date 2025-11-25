package cinefilosAnonimos.service;

import cinefilosAnonimos.model.Plataforma;
import cinefilosAnonimos.repository.PlataformaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio para la gestión de {@link Plataforma}.
 *
 * <p>Proporciona métodos para listar, buscar, guardar y filtrar plataformas.
 * Esta clase es utilizada principalmente por
 * {@link cinefilosAnonimos.controller.AdminController}.</p>
 * 
 * @author Jose David Garcia Campos
 * @see Plataforma
 */
@Service
public class PlataformaService {

    private final PlataformaRepository plataformaRepository;

    public PlataformaService(PlataformaRepository plataformaRepository) {
        this.plataformaRepository = plataformaRepository;
    }

    /**
     * Lista todas las plataformas existentes.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#adminPanel(org.springframework.ui.Model)}.</p>
     *
     * @return lista de {@link Plataforma}
     */
    public List<Plataforma> listar() {
        return plataformaRepository.findAll();
    }

    /**
     * Busca una plataforma por su ID.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#registrar(cinefilosAnonimos.model.Pelicula, Long, Long, java.util.List)}.</p>
     *
     * @param id ID de la plataforma
     * @return la {@link Plataforma} encontrada
     * @throws RuntimeException si no se encuentra la plataforma
     */
    public Plataforma buscarPorId(Long id) {
        return plataformaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plataforma no encontrada"));
    }

    /**
     * Guarda una plataforma en la base de datos.
     *
     * <p>Metodo creado para implementacion en futuras versiones</p>
     *
     * @param plataforma Plataforma a guardar
     * @return la {@link Plataforma} guardada
     */
    public Plataforma guardar(Plataforma plataforma) {
        return plataformaRepository.save(plataforma);
    }

    /**
     * Busca varias plataformas por sus IDs.
     *
     * <p>Se utiliza en {@link cinefilosAnonimos.controller.AdminController#registrar(cinefilosAnonimos.model.Pelicula, Long, Long, java.util.List)} 
     * para asignar plataformas a una película.</p>
     *
     * @param ids Lista de IDs de plataformas
     * @return lista de {@link Plataforma} encontradas
     */
    public List<Plataforma> buscarPorIds(List<Long> ids) {
        return plataformaRepository.findAllById(ids);
    }
}
