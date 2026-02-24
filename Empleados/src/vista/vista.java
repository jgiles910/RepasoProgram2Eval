package vista;

import java.util.ArrayList;

import controller.EmpleadosController;
import dao.EmpleadosDAO;
import modelo.Empleados;

public class vista {
	public static void main(String[] args) throws Exception {
	
		 EmpleadosController controller = new EmpleadosController();
	        controller.menu();
	}
}