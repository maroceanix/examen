package dao;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.persistence.EntityManager;
import model.Capitan;
import util.JPAUtil;

public class DaoCapitanImpl implements DaoCapitan{
	private static final Logger logger=LoggerFactory.getLogger(DaoCapitanImpl.class);

	@Override
	public boolean guardar(Capitan capitan) {
		try(EntityManager em=JPAUtil.getEntityManagerFactory().createEntityManager()) {
			em.getTransaction().begin();
			em.persist(capitan);
			em.getTransaction().commit();
			return true;
		} catch (Exception e) {
			logger.error("No se pudo guardar el capitán");
			return false;
		}
		
	}

	@Override
	public Capitan buscarPorId(Long id) {
		try (EntityManager em= JPAUtil.getEntityManagerFactory().createEntityManager()){
			em.getTransaction().begin();
			Capitan cap=em.find(Capitan.class, id);
			if(cap!= null) {
				return cap;
			}else {
				
				return null;
			}
			
		} catch (Exception e) {
			logger.error("No se ha podido encontrar el capitán");
			return null;
		}
		
	}

	@Override
	public boolean actualizar(Capitan capitan) {
		try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            // merge sincroniza los cambios realizados en el objeto (como nuevos buques)
            em.merge(capitan);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            logger.error("Error al actualizar capitán: " + e.getMessage());
            return false;
        }
		
	}

	@Override
	public List<Capitan> listarTodos() {
		try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createQuery("FROM Capitan", Capitan.class).getResultList();
        }
	}
	
}
