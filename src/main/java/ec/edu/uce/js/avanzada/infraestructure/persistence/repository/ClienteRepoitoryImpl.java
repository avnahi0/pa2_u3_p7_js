package ec.edu.uce.js.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Cliente;
import ec.edu.uce.js.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteRepoitoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Optional<Cliente> buscarPorId(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Cliente> cliente = this.buscarPorId(id);
        cliente.ifPresent(this.entityManager::remove);
    }

    @Override
    public void actualizar(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void insertar(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

}
