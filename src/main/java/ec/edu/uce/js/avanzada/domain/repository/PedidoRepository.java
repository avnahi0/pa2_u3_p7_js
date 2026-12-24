package ec.edu.uce.js.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.js.avanzada.domain.model.Pedido;

public interface PedidoRepository {

    public Optional<Pedido> buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Pedido pedido);

    public void insertar(Pedido pedido);
    
}
