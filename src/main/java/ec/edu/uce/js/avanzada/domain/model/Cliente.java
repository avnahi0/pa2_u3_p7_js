package ec.edu.uce.js.avanzada.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

//ENTIDAD PADRE
@Table(name = "clientes")
@Entity
public class Cliente {

    @Id
    @Column(name = "clie_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "clie_nombre")
    private String nombre;

    @Column(name = "clie_cedula")
    private String cedula;

    // UN CLIENTE TIENE MUCHOS PEDIDOS (UNO A MUCHOS)
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.PERSIST) // mappedBy indica cual es el atributo que gestiona la relacion en la entidad hija (Pedido)
    private List<Pedido> pedidos;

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

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String toString() {
        return "Cliente [id = " + id + ", nombre = " + nombre + ", cedula = " + cedula + "]";
    }

}
