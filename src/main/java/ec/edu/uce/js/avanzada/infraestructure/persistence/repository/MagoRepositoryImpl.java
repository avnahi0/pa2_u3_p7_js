package ec.edu.uce.js.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Mago;
import ec.edu.uce.js.avanzada.domain.repository.MagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MagoRepositoryImpl implements MagoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void insertar(Mago mago) {
        this.entityManager.persist(mago);
    }

    @Override
    public Optional<Mago> buscarPorId(Integer id) {
        Mago mago = this.entityManager.find(Mago.class, id);
        return Optional.ofNullable(mago);
    }

    @Override
    public void actualizar(Mago mago) {
        this.entityManager.merge(mago);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Mago> mago = this.buscarPorId(id);
        mago.ifPresent(this.entityManager::remove);
    }

}
