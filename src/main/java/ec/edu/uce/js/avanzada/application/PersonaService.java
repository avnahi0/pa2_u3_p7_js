package ec.edu.uce.js.avanzada.application;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Persona;
import ec.edu.uce.js.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository;

    public void guardar(Persona persona) {
        this.personaRepository.insertar(persona);
    }

    public Optional<Persona> buscarPorId(Integer id) {
        return this.personaRepository.buscarPorId(id);
    }

    public void actualizar(Persona persona) {
        this.personaRepository.actualizar(persona);
    }

    public void eliminar(Integer id) {
        this.personaRepository.eliminar(id);
    }

}
