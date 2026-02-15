package model;

import jakarta.persistence.Entity;

@Entity
public class Portacontenedor extends Buque {
    private int maxTEUs;
    private String tipoGrua;

    public Portacontenedor() {}
    public Portacontenedor(String imo, String nombre, double caladoMax, int max, String tipo) {
    	super(imo, nombre, caladoMax);
    	this.maxTEUs=max;
    	this.tipoGrua=tipo;
    	
    }
    public int getMaxTEUs() { return maxTEUs; }
    public void setMaxTEUs(int maxTEUs) { this.maxTEUs = maxTEUs; }
    public String getTipoGrua() { return tipoGrua; }
    public void setTipoGrua(String tipoGrua) { this.tipoGrua = tipoGrua; }
}