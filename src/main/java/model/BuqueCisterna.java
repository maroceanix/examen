package model;

import jakarta.persistence.Entity;

@Entity
public class BuqueCisterna extends Buque {
    private double capacidadM3;
    private String tipoDobleCasco;

    public BuqueCisterna() {}
    public BuqueCisterna(String imo, String nombre, double caladoMax, int capacidadM3, String tipo) {
    	super(imo, nombre, caladoMax);
    	this.capacidadM3=capacidadM3;
    	this.tipoDobleCasco=tipo;
    	
    }

    public double getCapacidadM3() { return capacidadM3; }
    public void setCapacidadM3(double capacidadM3) { this.capacidadM3 = capacidadM3; }
    public String getTipoDobleCasco() { return tipoDobleCasco; }
    public void setTipoDobleCasco(String tipoDobleCasco) { this.tipoDobleCasco = tipoDobleCasco; }
}