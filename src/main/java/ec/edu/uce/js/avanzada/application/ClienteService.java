package ec.edu.uce.js.avanzada.application;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Cliente;
import ec.edu.uce.js.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public void guardar(Cliente cliente) {
        this.clienteRepository.insertar(cliente);
    }

    public Optional<Cliente> buscarPorId(Integer id) {
        return this.clienteRepository.buscarPorId(id);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.actualizar(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.eliminar(id);
    }


}
