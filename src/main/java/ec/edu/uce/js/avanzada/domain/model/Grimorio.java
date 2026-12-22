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

// CLASE HIJA
@Table(name = "grimorios")
@Entity
public class Grimorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "grim_id")
    private Integer id;

    @Column(name = "grim_numero_hojas")
    private Integer numHojas;

    @Column(name = "grim_nivel_magia")
    private Integer nivelMagia;

    @Column(name = "grim_color")
    private String color;

    @Column(name = "grim_fecha_obtencion")
    private LocalDate fechaObtencion;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "grim_mago_id")
    private Mago mago;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNumHojas() {
        return numHojas;
    }

    public void setNumHojas(Integer numHojas) {
        this.numHojas = numHojas;
    }

    public Integer getNivelMagia() {
        return nivelMagia;
    }

    public void setNivelMagia(Integer nivelMagia) {
        this.nivelMagia = nivelMagia;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public LocalDate getFechaObtencion() {
        return fechaObtencion;
    }

    public void setFechaObtencion(LocalDate fechaObtencion) {
        this.fechaObtencion = fechaObtencion;
    }

    public Mago getMago() {
        return mago;
    }

    public void setMago(Mago mago) {
        this.mago = mago;
    }

    @Override
    public String toString() {
        return "Grimorio [id = " + id + ", numHojas = " + numHojas + ", nivelMagia = " + nivelMagia + ", color = "
                + color
                + ", fechaObtencion = " + fechaObtencion + ", mago = " + mago + "]";
    }

}
