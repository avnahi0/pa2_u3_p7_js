package ec.edu.uce.js.avanzada.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// CLASE PADRE
@Table(name = "magos")
@Entity
public class Mago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mago_id")
    private Integer id;

    @Column(name = "mago_nombre")
    private String nombre;

    @Column(name = "mago_edad")
    private Integer edad;

    @Column(name = "mago_tipo_magia")
    private Integer tipoMagia;

    @Column(name = "mago_reino")
    private String reino;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Integer getTipoMagia() {
        return tipoMagia;
    }

    public void setTipoMagia(Integer tipoMagia) {
        this.tipoMagia = tipoMagia;
    }

    public String getReino() {
        return reino;
    }

    public void setReino(String reino) {
        this.reino = reino;
    }

    @Override
    public String toString() {
        return "Mago [id = " + id + ", nombre = " + nombre + ", edad = " + edad + ", tipoMagia = " + tipoMagia + ", reino = "
                + reino + "]";
    }

}
