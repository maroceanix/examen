package controler;

import java.util.List;

import dao.DaoBuque;
import dao.DaoCapitan;
import model.Buque;
import model.Capitan;
import model.Portacontenedor;
import vista.IVista;
import vista.VistaControlador;

public class Controller {
	private DaoBuque daob;
	private DaoCapitan daoc;
	private IVista i;
	
	public Controller(DaoBuque db, DaoCapitan dc, IVista i){
		this.daob=db;
		this.daoc=dc;
		this.i=i;
	}
	
	public void Initialize() {
		int result;
		do {
			result=i.mostrarMenu();
			switch (result) {
			case 1:
				altaBuque();
				break;
			case 2:
				altaCapitan();
				break;
			case 3:
				auditoriaSeguridad();
				break;
			case 4:
				certificacion();
				break;
			case 5:
				mostrarPortacontenedoresCosteMayor();
				break;
			case 6:
				darDeBajaBuqueAgregarOtro();
				break;
			default:
				i.mostrarError("Número inválido");
				break;
			}
			
		} while (result!=0);
	}

	private void darDeBajaBuqueAgregarOtro() {
		i.mostrarMensaje("Proceso de Renovación Atómica: ");
	    Long idBaja =i.obtenerIdBuque();
	    
	    int tipo = i.elegirBuque();
	    Buque nuevo = (tipo == 1) ? i.nuevoCisterna() : i.nuevoPortacontenedor();
	    
	    // Llamamos al método único del DAO
	    if (daob.renovarFlota(idBaja, nuevo)) {
	        i.mostrarMensaje("La flota se ha actualizado correctamente.");
	    } else {
	        i.mostrarError("No se ha podido realizar la renovación. La flota permanece intacta.");
	    }
		
	}

	private void mostrarPortacontenedoresCosteMayor() {
		double presupuesto = i.obtenerPresupuesto();
	    
	   
	    List<Portacontenedor> buquesCriticos = daob.buscarPortacontenedoresPorCosteIntervencion(presupuesto);
	    
	  
	    if (buquesCriticos != null && !buquesCriticos.isEmpty()) {
	        i.mostrarMensaje("--- PORTACONTENEDORES QUE SUPERAN EL PRESUPUESTO (" + presupuesto + "€) ---");
	        
	        for (Portacontenedor p : buquesCriticos) {
	        	p.toString();
	        }
	        i.mostrarMensaje("Total encontrados: " + buquesCriticos.size());
	    } else {
	       
	        i.mostrarMensaje("No se encontraron portacontenedores con intervenciones superiores a " + presupuesto + "€.");
	    }
		
	}

	private void certificacion() {
		Long idC =  i.obtenerIdCapitan();
	    Long idB = i.obtenerIdBuque();
	    
	    Capitan c = daoc.buscarPorId(idC);
	    Buque b = daob.buscarPorId(idB);
	    
	    if (c != null && b != null) {
	       
	        if (c.getBuquesCertificados().size() < 5) {
	            c.añadirCertificacion(b); 
	          
	            if (daoc.actualizar(c)) {
	                i.mostrarMensaje("Certificación vinculada con éxito.");
	            } else {
	                i.mostrarError("Fallo técnico al actualizar la certificación.");
	            }
	        } else {
	            i.mostrarError("Regla de negocio: El capitán ya tiene 5 buques.");
	        }
	    } else {
	        i.mostrarError("Capitán o Buque no encontrados.");
	    }		
	}

	private void auditoriaSeguridad() {
		Long id = (long) i.obtenerIdBuque();
	    Buque b = daob.buscarPorId(id);
	    
	    if (b != null) {
	        double riesgo = b.getCaladoMaximo() / 10.0;
	        i.mostrarMensaje("Índice de riesgo: " + riesgo);
	    } else {
	        i.mostrarError("No existe buque con ese ID.");
	    }
		
	}

	private void altaCapitan() {
		
	    Capitan c = i.nuevoCapitan(); 
	    if (daoc.guardar(c)) {
	        i.mostrarMensaje("Capitán registrado correctamente.");
	    } else {
	        i.mostrarError("No se pudo dar de alta al capitán.");
	    }
		
	}

	private void altaBuque() {
		int num=i.elegirBuque();
		Buque b=null;
		if(num==1) {
			b=i.nuevoCisterna();
		}else if(num==2) {
			b=i.nuevoPortacontenedor();
		}else {
			i.mostrarError("Número incorrecto.");
		}
	}
}
