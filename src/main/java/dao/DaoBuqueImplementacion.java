package dao;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.persistence.EntityManager;
import model.Buque;
import model.Portacontenedor;
import util.JPAUtil;

public class DaoBuqueImplementacion implements DaoBuque{
	private static final Logger logger=LoggerFactory.getLogger(DaoBuqueImplementacion.class);

	@Override
	public boolean guardarBuque(Buque b) {

		try (EntityManager em= JPAUtil.getEntityManagerFactory().createEntityManager()){
			em.getTransaction().begin();
			logger.info("Intentando agregar el buque con IMO: "+b.getCodigoIMO()+" en la bd.");
			em.persist(b);
			em.getTransaction().commit();
			return true;
			
		} catch (Exception e) {
			logger.error("No se pudo guardar el buque.");
			return false;
		}
		
	}

	@Override
	public boolean eliminarBuque(Long id) {
		try (EntityManager em= JPAUtil.getEntityManagerFactory().createEntityManager()){
			em.getTransaction().begin();
			Buque buque=em.find(Buque.class, id);
			if(buque!=null) {
				em.remove(buque);
				em.getTransaction().commit();
				logger.info("Buque eliminado exitosamente.");
				return true;
			}else {
				logger.error("No se encontró el buque con id: "+id);
				return false;
			}
			
		} catch (Exception e) {
			logger.error("No se pudo eliminar el buque.");	
			return false;
			}
		
	}

	@Override
	public Buque buscarPorId(Long id) {
		try(EntityManager em=JPAUtil.getEntityManagerFactory().createEntityManager()){
			em.getTransaction().begin();
			Buque buque=em.find(Buque.class, id);
			if(buque!= null) {
				return buque;
			}
			else return null;
			
		} catch (Exception e) {
			logger.error("No existe un buque con ese id");
			return null;
		}
		
	}

	@Override
	public List<Buque> listarTodos() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Portacontenedor> buscarPortacontenedoresPorCosteIntervencion(double presupuestoMinimo) {
		try (EntityManager em= JPAUtil.getEntityManagerFactory().createEntityManager()){
	        String jpql = "SELECT DISTINCT p FROM Portacontenedor p " +
	                      "JOIN p.intervenciones i " +
	                      "WHERE i.coste > :presupuesto";

	        return em.createQuery(jpql, Portacontenedor.class)
	                 .setParameter("presupuesto", presupuestoMinimo)
	                 .getResultList();
			
		} catch (Exception e) {
			logger.error("No se pudo acceder a los datos");
			return null;
		}
		
	}

	@Override
	public boolean renovarFlota(Long idAntiguo, Buque nuevoBuque) {
		try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
	        em.getTransaction().begin();
	        try {
	            // 1. Intentar dar de alta el nuevo
	            em.persist(nuevoBuque);
	            
	            // 2. Intentar buscar y borrar el antiguo
	            Buque antiguo = em.find(Buque.class, idAntiguo);
	            if (antiguo != null) {
	                em.remove(antiguo);
	                
	                // Si llegamos aquí, ambos pasos han ido bien
	                em.getTransaction().commit();
	                logger.info("Renovación de flota exitosa: Alta y Baja procesadas.");
	                return true;
	            } else {
	                logger.error("No se pudo renovar: El buque antiguo no existe.");
	                em.getTransaction().rollback();
	                return false;
	            }
	        } catch (Exception e) {
	            logger.error("Error en la transacción de renovación: " + e.getMessage());
	            return false;
	        }
	    } catch (Exception e) {
	        logger.error("Error de conexión al renovar flota.");
	        return false;
	    }
	}

}
