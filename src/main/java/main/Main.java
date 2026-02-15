package main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import controler.Controller;
import dao.DaoBuque;
import dao.DaoBuqueImplementacion;
import dao.DaoCapitan;
import dao.DaoCapitanImpl;
import vista.IVista;
import vista.VistaControlador;

public class Main {
	private static final Logger logger = LogManager.getLogger(Main.class);
	public static void main(String[] args) {
		DaoBuque db=new DaoBuqueImplementacion();
		DaoCapitan cp= new DaoCapitanImpl();
		IVista i=new VistaControlador();
		
		Controller con=new Controller(db, cp, i);
		con.Initialize();

	}

}
