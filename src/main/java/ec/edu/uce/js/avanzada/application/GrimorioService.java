package ec.edu.uce.js.avanzada.application;

import ec.edu.uce.js.avanzada.domain.model.Grimorio;
import ec.edu.uce.js.avanzada.domain.repository.GrimorioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GrimorioService {

    @Inject
    private GrimorioRepository grimorioRepository;

    public void guardar(Grimorio grimorio) {
        this.grimorioRepository.insertar(grimorio);
    }

    public Grimorio buscarPorId(Integer id) {
        return this.grimorioRepository.buscarPorId(id).orElse(null);
    }

    public void actualizar(Grimorio grimorio) {
        this.grimorioRepository.actualizar(grimorio);
    }

    public void eliminar(Integer id) {
        this.grimorioRepository.eliminar(id);
    }

}
