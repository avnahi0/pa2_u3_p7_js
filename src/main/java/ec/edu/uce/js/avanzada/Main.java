package ec.edu.uce.js.avanzada;

import java.time.LocalDate;
import java.util.Optional;

import ec.edu.uce.js.avanzada.application.PasaporteService;
import ec.edu.uce.js.avanzada.application.PersonaService;
import ec.edu.uce.js.avanzada.domain.model.Pasaporte;
import ec.edu.uce.js.avanzada.domain.model.Persona;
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
 
        */

        Optional<Persona> persona4 = this.personaService.buscarPorId(3);
        if (persona4.isPresent()) {
            System.out.println("Persona encontrada");
        } else {
            System.out.println("Persona no encontrada \n");
        }

        Optional<Pasaporte> pasaporte3 = this.pasaporteService.buscarPorId(1);
        if (pasaporte3.isPresent()) {
            System.out.println("Pasaporte encontrado");
        } else {
            System.out.println("Pasaporte no encontrado \n");
        }
 
        //Persona persona5 = pasaporte3.get().getPersona();
        //System.out.println("Persona asociada al pasaporte: " + persona5);
    
        System.out.println(pasaporte3.get().getNumero());
        System.out.println(pasaporte3.get().getFechaEmision());


        System.out.println("\n");
        return 0;
    }

}
