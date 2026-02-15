package dao;

import java.util.List;

import model.Buque;
import model.Portacontenedor;

public interface DaoBuque {
	boolean guardarBuque(Buque b);
	
	boolean eliminarBuque(Long id);
	
	Buque buscarPorId(Long id);
	
	boolean renovarFlota(Long idAntiguo, Buque nuevoBuque);
	
	List<Buque> listarTodos();
	
	List<Portacontenedor> buscarPortacontenedoresPorCosteIntervencion(double presupuestoMinimo);
}
