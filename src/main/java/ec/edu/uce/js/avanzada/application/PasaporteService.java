package ec.edu.uce.js.avanzada.application;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Pasaporte;
import ec.edu.uce.js.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PasaporteService {

    @Inject
    private PasaporteRepository pasaporteRepository;

    public void guardar(Pasaporte pasaporte) {
        this.pasaporteRepository.insertar(pasaporte);
    }

    public Optional<Pasaporte> buscarPorId(Integer id) {
        return this.pasaporteRepository.buscarPorId(id);
    }

    public void actualizar(Pasaporte pasaporte) {
        this.pasaporteRepository.actualizar(pasaporte);
    }

    public void eliminar(Integer id) {
        this.pasaporteRepository.eliminar(id);
    }

}
