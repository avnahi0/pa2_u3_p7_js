package ec.edu.uce.js.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Grimorio;

public interface GrimorioRepository {

    public void insertar(Grimorio grimorio);

    public Optional<Grimorio> buscarPorId(Integer id);

    public void actualizar(Grimorio grimorio);

    public void eliminar(Integer id);

}
