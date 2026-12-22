package ec.edu.uce.js.avanzada;

import ec.edu.uce.js.avanzada.application.GrimorioService;
import ec.edu.uce.js.avanzada.application.MagoService;
import ec.edu.uce.js.avanzada.application.PasaporteService;
import ec.edu.uce.js.avanzada.application.PersonaService;
import ec.edu.uce.js.avanzada.domain.model.Grimorio;
import ec.edu.uce.js.avanzada.domain.model.Mago;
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
    private GrimorioService grimorioService;

    @Inject
    private MagoService magoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("\n Inicio unidad III \n");
/* 
        // Insertar persona sin pasaporte
        Persona persona = new Persona();
        persona.setNombre("Joss");
        persona.setCedula("1728732999");

        this.personaService.guardar(persona);

        // Insertar persona con pasaporte
        Persona persona2 = new Persona();
        persona2.setNombre("avnahi");
        persona2.setCedula("1726063850");

        this.personaService.guardar(persona2);

        Pasaporte pasaporte = new Pasaporte();
        pasaporte.setNumero("123456789");
        pasaporte.setFechaEmision(LocalDate.now());
        pasaporte.setPersona(persona2);

        this.pasaporteService.guardar(pasaporte);

        // Insertar persona con pasaporte
        Persona persona3 = new Persona();
        persona3.setNombre("Felix");
        persona3.setCedula("1726063850");

        //this.personaService.guardar(persona3);

        Pasaporte pasaporte2 = new Pasaporte();
        pasaporte2.setNumero("123456789");
        pasaporte2.setFechaEmision(LocalDate.now());
        pasaporte2.setPersona(persona3);

        this.pasaporteService.guardar(pasaporte2);

        Optional<Persona> persona4 = this.personaService.buscarPorId(3);
        if (persona4.isPresent()) {
            System.out.println("Persona encontrada: " + persona4.get().getNombre());
        } else {
            System.out.println("Persona no encontrada");
        }

        Optional<Pasaporte> pasaporte3 = this.pasaporteService.buscarPorId(1);
        if (pasaporte3.isPresent()) {
            System.out.println("Pasaporte encontrado: " + pasaporte3.get().getNumero());
        } else {
            System.out.println("Pasaporte no encontrado");
        }
*/

        //Insertar mago sin grimorio
        Mago mago = new Mago();
        mago.setNombre("Inor Wan");
        mago.setEdad(1578);
        mago.setReino("Reino de los magos");
        mago.setTipoMagia(1);  

        this.magoService.insertar(mago);

        //Insertar mago con grimorio

        Mago mago2 = new Mago();
        mago2.setNombre("Yoto Hime");
        mago2.setReino("Reino Colosal");
        mago2.setEdad(269);
        mago2.setTipoMagia(1);

        Grimorio grimorio = new Grimorio();
        grimorio.setNumHojas(59);
        grimorio.setNivelMagia(2569);
        grimorio.setColor("Negro");
        grimorio.setMago(mago2);    

        this.grimorioService.guardar(grimorio);

        return 0;
    }

}
