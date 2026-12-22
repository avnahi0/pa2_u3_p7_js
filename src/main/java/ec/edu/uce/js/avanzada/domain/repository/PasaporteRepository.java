package ec.edu.uce.js.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Pasaporte;

public interface PasaporteRepository {

    public Optional<Pasaporte> buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Pasaporte pasaporte);

    public void insertar(Pasaporte pasaporte);

}
