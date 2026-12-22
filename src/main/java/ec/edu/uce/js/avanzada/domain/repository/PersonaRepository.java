package ec.edu.uce.js.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Persona;

public interface PersonaRepository {

    public Optional<Persona> buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Persona persona);

    public void insertar(Persona persona);

}
