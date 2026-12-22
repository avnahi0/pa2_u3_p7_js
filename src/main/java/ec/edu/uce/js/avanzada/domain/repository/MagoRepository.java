package ec.edu.uce.js.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Mago;

public interface MagoRepository {

    public void insertar(Mago mago);

    public Optional<Mago> buscarPorId(Integer id);

    public void actualizar(Mago mago);

    public void eliminar(Integer id);


}
