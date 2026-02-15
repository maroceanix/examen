package dao;

import java.util.List;

import model.Capitan;

public interface DaoCapitan {
	
	boolean guardar(Capitan capitan);
    
    // REQUISITO: Gestión de certificaciones
    // (Necesario para cargar al capitán, ver cuántos buques tiene y añadir uno nuevo)
    Capitan buscarPorId(Long id);
    
    // REQUISITO: Actualizar tras vincular buque
    boolean actualizar(Capitan capitan);

    List<Capitan> listarTodos();
	
}
