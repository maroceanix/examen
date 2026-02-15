package model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Capitan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(unique = true, nullable = false)
    private String registroMaritimo;

    private int millasNavegadas;

    // Lado propietario de la relación ManyToMany
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "capitan_buque",
        joinColumns = @JoinColumn(name = "capitan_id"),
        inverseJoinColumns = @JoinColumn(name = "buque_id")
    )
    private List<Buque> buquesCertificados = new ArrayList<>();

    public Capitan() {}

    // Método de utilidad para sincronizar ambos lados de la relación
    public void añadirCertificacion(Buque buque) {
        this.buquesCertificados.add(buque);
        buque.getCapitanesCertificados().add(this);
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRegistroMaritimo() { return registroMaritimo; }
    public void setRegistroMaritimo(String registroMaritimo) { this.registroMaritimo = registroMaritimo; }

    public int getMillasNavegadas() { return millasNavegadas; }
    public void setMillasNavegadas(int millasNavegadas) { this.millasNavegadas = millasNavegadas; }

    public List<Buque> getBuquesCertificados() { return buquesCertificados; }
    public void setBuquesCertificados(List<Buque> buquesCertificados) { this.buquesCertificados = buquesCertificados; }
}