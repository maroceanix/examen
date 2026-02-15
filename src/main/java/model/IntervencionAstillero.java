package model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class IntervencionAstillero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaEntrada;
    private String motivo;
    private double coste;

    @ManyToOne
    @JoinColumn(name = "buque_id")
    private Buque buque;

    public IntervencionAstillero() {}

    // Getters y Setters
    public Long getId() { return id; }
    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public void setFechaEntrada(LocalDate fechaEntrada) { this.fechaEntrada = fechaEntrada; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public double getCoste() { return coste; }
    public void setCoste(double coste) { this.coste = coste; }
    public Buque getBuque() { return buque; }
    public void setBuque(Buque buque) { this.buque = buque; }
}