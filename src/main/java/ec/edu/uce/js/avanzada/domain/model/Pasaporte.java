package ec.edu.uce.js.avanzada.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

//ENTIDAD HIJA
@Table(name = "pasaportes")
@Entity
public class Pasaporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pasa_id")
    private Integer id;

    @Column(name = "pasa_numero")
    private String numero;

    @Column(name = "pasa_fecha_emision")
    private LocalDate fechaEmision;

    //@OneToOne
    //@OneToOne(cascade = CascadeType.PERSIST) // En casacada se va a afectar a la entidad padre, si se elimina el hijo se elimina el padre
    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST}) // En casacada se va a afectar a la entidad padre, si se elimina el hijo se elimina el padre
    @JoinColumn(name = "pasa_id_persona") // Nombre de la columna que hace referencia a la entidad padre
    private Persona persona; // Relacion con la entidad padre

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    @Override
    public String toString() {
        return "Pasaporte [id = " + id + ", numero = " + numero + ", fechaEmision = " + fechaEmision + "]";
    }

}
