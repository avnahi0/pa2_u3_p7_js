package ec.edu.uce.js.avanzada.application;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Mago;
import ec.edu.uce.js.avanzada.domain.repository.MagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MagoService {

    @Inject
    private MagoRepository magoRepository;

    public void insertar(Mago mago) {
        this.magoRepository.insertar(mago);
    }

    public Optional<Mago> buscar(Integer id) {
        return this.magoRepository.buscarPorId(id);
    }

    public void actualizar(Mago mago) {
        this.magoRepository.actualizar(mago);
    }

    public void eliminar(Integer id) {
        this.magoRepository.eliminar(id);
    }

}
