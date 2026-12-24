package ec.edu.uce.js.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Pedido;
import ec.edu.uce.js.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Optional<Pedido> buscarPorId(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Pedido> pedido = this.buscarPorId(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public void actualizar(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void insertar(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

}