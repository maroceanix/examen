package vista;

import java.util.Scanner;

import model.Buque;
import model.BuqueCisterna;
import model.Capitan;
import model.Portacontenedor;

public class VistaControlador implements IVista{

	Scanner sc= new Scanner(System.in);
	
	public VistaControlador() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	@Override
	public int mostrarMenu() {
		System.out.println("-----LÁZARO SHIPPING-----");
		System.out.println("1. Dar de alta un buque (cisterna o portacontenedor)");
		System.out.println("2. Dar de alta un capitán.");
		System.out.println("3. Auditoría de seguridad");
		System.out.println("4. Vincular capitán con un buque"); //si el capitán tiene menos de 5 
		System.out.println("5. Mostrar todos los buques portacontenedores que hayan tenido intervenciones en astillero con presupuesto mayor al introducido");
		System.out.println("6. Dar de baja a un buque para dar de alta a otro");
		System.out.println("0. Salir");
		int opcion= sc.nextInt();
		sc.nextLine();
		return opcion;
	}

	@Override
	public void mostrarMensaje(String msj) {
		System.out.println(msj);
		
	}

	@Override
	public void mostrarError(String msj) {
		System.err.println(msj);
		
	}



	@Override
	public Long obtenerIdBuque() {
		System.out.println("Introduce el id del buque: ");
		Long num=sc.nextLong();
		sc.nextLine();
		return num;
	}



	@Override
	public Long obtenerIdCapitan() {
		System.out.println("Introduce el id del capitán: ");
		Long num=sc.nextLong();
		sc.nextLine();
		return num;	}



	@Override
	public double obtenerPresupuesto() {
		System.out.println("Introduce el presupuesto: ");
		double num=sc.nextDouble();
		sc.nextLine();
		return num;
	}



	@Override
	public Buque obtenerBuqueNuevo() {
		// TODO Auto-generated method stub
		return null;
	}



	@Override
	public int elegirBuque() {
		System.out.println("¿Qué tipo de buque quiere agregar? \n1-> Cisterna \n2-> Posrtacontenedores");
		int num=sc.nextInt();
		return num;
	}



	@Override
	public Portacontenedor nuevoPortacontenedor() {
		Portacontenedor p = new Portacontenedor();
	    System.out.println("Código IMO:");
	    p.setCodigoIMO(sc.nextLine());
	    System.out.println("Nombre:");
	    p.setNombre(sc.nextLine());
	    System.out.println("Calado Máximo:");
	    p.setCaladoMaximo(sc.nextDouble());
	    System.out.println("Máximo TEUs:");
	    p.setMaxTEUs(sc.nextInt());
	    sc.nextLine(); 
	    System.out.println("Tipo de Grúa:");
	    p.setTipoGrua(sc.nextLine());
	    return p;
	}



	@Override
	public BuqueCisterna nuevoCisterna() {
		BuqueCisterna c = new BuqueCisterna();
	    System.out.println("Código IMO:");
	    c.setCodigoIMO(sc.nextLine());
	    System.out.println("Nombre:");
	    c.setNombre(sc.nextLine());
	    System.out.println("Calado Máximo:");
	    c.setCaladoMaximo(sc.nextDouble());
	    System.out.println("Capacidad M3:");
	    c.setCapacidadM3(sc.nextDouble());
	    sc.nextLine(); 
	    System.out.println("Tipo Doble Casco:");
	    c.setTipoDobleCasco(sc.nextLine());
	    return c;
	}
	
	public Capitan nuevoCapitan() {
	    Capitan c = new Capitan();
	    System.out.println("Nombre completo:");
	    c.setNombre(sc.nextLine());
	    System.out.println("Registro Marítimo:");
	    c.setRegistroMaritimo(sc.nextLine());
	    System.out.println("Millas Navegadas:");
	    c.setMillasNavegadas(sc.nextInt());
	    sc.nextLine();
	    return c;
	}

}
