package ec.edu.uce.js.avanzada.application;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Pedido;
import ec.edu.uce.js.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido) {
        this.pedidoRepository.insertar(pedido);
    }

    public Optional<Pedido> buscarPorId(Integer id) {
        return this.pedidoRepository.buscarPorId(id);
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.actualizar(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.eliminar(id);
    }

}
