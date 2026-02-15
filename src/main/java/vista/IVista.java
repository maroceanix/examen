package vista;

import model.Buque;
import model.BuqueCisterna;
import model.Capitan;
import model.Portacontenedor;

public interface IVista {
	int mostrarMenu();
	
	void mostrarMensaje(String msj);
	
	void mostrarError(String msj);
	
	Long obtenerIdBuque();
	
	Long obtenerIdCapitan();
	
	Buque obtenerBuqueNuevo();
	
	double obtenerPresupuesto();
	
	int elegirBuque();
	
	Portacontenedor nuevoPortacontenedor();
	
	BuqueCisterna nuevoCisterna();
	
	Capitan nuevoCapitan();
	
	
}
