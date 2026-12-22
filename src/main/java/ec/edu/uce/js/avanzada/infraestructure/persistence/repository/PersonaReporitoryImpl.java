package ec.edu.uce.js.avanzada.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Persona;
import ec.edu.uce.js.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaReporitoryImpl implements PersonaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Optional<Persona> buscarPorId(Integer id) {
        Persona persona = this.entityManager.find(Persona.class, id);
        return Optional.ofNullable(persona);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Persona> persona = this.buscarPorId(id);
        persona.ifPresent(this.entityManager::remove);
    }

    @Override
    public void actualizar(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void insertar(Persona persona) {
        this.entityManager.persist(persona);
    }
}
