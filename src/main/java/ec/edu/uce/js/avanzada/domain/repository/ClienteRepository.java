package ec.edu.uce.js.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Cliente;

public interface ClienteRepository {

    public Optional<Cliente> buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Cliente cliente);

    public void insertar(Cliente cliente);

}
