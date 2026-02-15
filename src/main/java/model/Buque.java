package model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Buque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String codigoIMO;

    private String nombre;

    private double caladoMaximo;

    @OneToMany(mappedBy = "buque", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<IntervencionAstillero> intervenciones = new ArrayList<>();

    // Lado inverso de la relación ManyToMany
    @ManyToMany(mappedBy = "buquesCertificados")
    private List<Capitan> capitanesCertificados = new ArrayList<>();

    public Buque() {}
    
    public Buque(String imo, String nombre, double caladoMax) {
    	this.codigoIMO=imo;
    	this.nombre=nombre;
    	this.caladoMaximo=caladoMax;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigoIMO() { return codigoIMO; }
    public void setCodigoIMO(String codigoIMO) { this.codigoIMO = codigoIMO; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getCaladoMaximo() { return caladoMaximo; }
    public void setCaladoMaximo(double caladoMaximo) { this.caladoMaximo = caladoMaximo; }

    public List<IntervencionAstillero> getIntervenciones() { return intervenciones; }
    public void setIntervenciones(List<IntervencionAstillero> intervenciones) { this.intervenciones = intervenciones; }

    public List<Capitan> getCapitanesCertificados() { return capitanesCertificados; }
    public void setCapitanesCertificados(List<Capitan> capitanesCertificados) { this.capitanesCertificados = capitanesCertificados; }
}