package ec.edu.uce.js.avanzada;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.js.avanzada.application.ClienteService;
import ec.edu.uce.js.avanzada.application.PasaporteService;
import ec.edu.uce.js.avanzada.application.PedidoService;
import ec.edu.uce.js.avanzada.application.PersonaService;
import ec.edu.uce.js.avanzada.domain.model.Cliente;
import ec.edu.uce.js.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private PedidoService pedidoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("\n Inicio unidad III \n");

        /*
         * //Insertar cliente sin pedidos
         * Cliente cliente = new Cliente();
         * cliente.setNombre("Joss");
         * cliente.setCedula("1723456789");
         * 
         * this.clienteService.guardar(cliente);
         */
        // Insertar cliente con pedidos
        Cliente cliente2 = new Cliente();
        cliente2.setNombre("avnahi");
        cliente2.setCedula("172354815");

        Pedido pedido1 = new Pedido();
        pedido1.setNumero("NUM 001");
        pedido1.setFecha(LocalDate.now());
        pedido1.setCliente(cliente2);

        Pedido pedido2 = new Pedido();
        pedido2.setNumero("NUM 002");
        pedido2.setFecha(LocalDate.now());
        pedido2.setCliente(cliente2);

        Pedido pedido3 = new Pedido();
        pedido3.setNumero("NUM 003");
        pedido3.setFecha(LocalDate.now());
        pedido3.setCliente(cliente2);

        cliente2.setPedidos(List.of(pedido1, pedido2, pedido3));

        this.clienteService.guardar(cliente2);

        System.out.println(cliente2.getPedidos());

        System.out.println("\n");
        return 0;
    }

}
