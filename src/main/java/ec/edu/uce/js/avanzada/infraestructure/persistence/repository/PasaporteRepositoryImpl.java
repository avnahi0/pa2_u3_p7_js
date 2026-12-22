package ec.edu.uce.js.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Pasaporte;
import ec.edu.uce.js.avanzada.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Optional<Pasaporte> buscarPorId(Integer id) {
        Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id);
        return Optional.ofNullable(pasaporte);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Pasaporte> pasaporte = this.buscarPorId(id);
        pasaporte.ifPresent(this.entityManager::remove);
    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void insertar(Pasaporte pasaporte) {
        this.entityManager.persist(pasaporte);
    }

}
