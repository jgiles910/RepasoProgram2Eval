package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

import dao.EmpleadosDAO;
import modelo.Empleados;

public class EmpleadosController {

    private EmpleadosDAO empleadosDAO;
    private Scanner sc;

    public EmpleadosController() {
        empleadosDAO = new EmpleadosDAO();
        sc = new Scanner(System.in);
    }

    // ====== MENU PRINCIPAL ======
    public void menu() throws Exception {

        int opcion;

        do {
            System.out.println("\n===== MENU EMPLEADOS =====");
            System.out.println("1. Empleados con sueldo mayor");
            System.out.println("2. Empleados entre salario minimo y maximo");
            System.out.println("3. Empleados por departamento");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {

                case 1:
                    sueldoMayor();
                    break;

                case 2:
                    sueldoMinMax();
                    break;

                case 3:
                    empleadosDepartamento();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 0);
    }

    // ====== OPCION 1 ======
    private void sueldoMayor() throws SQLException {

        System.out.print("Introduce sueldo minimo: ");
        int sueldo = Integer.parseInt(sc.nextLine());

        ArrayList<Empleados> lista = empleadosDAO.empleadosSueldoMayor(sueldo);

        System.out.println("\n--- EMPLEADOS CON SUELDO MAYOR A " + sueldo + " ---");
        mostrar(lista);
    }

    // ====== OPCION 2 ======
    private void sueldoMinMax() throws SQLException {

        System.out.print("Introduce salario minimo: ");
        double min = sc.nextDouble();

        System.out.print("Introduce salario maximo: ");
        double max = sc.nextDouble();

        ArrayList<Empleados> lista = empleadosDAO.getSalarioMinimoMaximo(min, max);

        System.out.println("\n--- EMPLEADOS ENTRE " + min + " Y " + max + " ---");
        mostrar(lista);
    }

    // ====== OPCION 3 ======
    private void empleadosDepartamento() throws SQLException {
   
        System.out.print("Introduce departamento: ");
       
        String dep = sc.nextLine();

        ArrayList<Empleados> lista = empleadosDAO.getPorDepartamento(dep);

        System.out.println("\n--- EMPLEADOS DEL DEPARTAMENTO " + dep + " ---");
        mostrar(lista);
    }

    // ====== MOSTRAR LISTA ======
    private void mostrar(ArrayList<Empleados> lista) {

        for (Empleados e : lista) {
            System.out.println(e); // usa toString()
        }
    }
}