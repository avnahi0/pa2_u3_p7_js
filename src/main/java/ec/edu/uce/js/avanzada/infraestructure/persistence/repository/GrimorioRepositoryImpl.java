package ec.edu.uce.js.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Grimorio;
import ec.edu.uce.js.avanzada.domain.repository.GrimorioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class GrimorioRepositoryImpl implements GrimorioRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Optional<Grimorio> buscarPorId(Integer id) {
        Grimorio grimorio = this.entityManager.find(Grimorio.class, id);
        return Optional.ofNullable(grimorio);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Grimorio> grimorio = this.buscarPorId(id);
        grimorio.ifPresent(this.entityManager::remove);
    }

    @Override
    public void actualizar(Grimorio grimorio) {
        this.entityManager.merge(grimorio);
    }

    @Override
    public void insertar(Grimorio grimorio) {
        this.entityManager.persist(grimorio);
    }

}
