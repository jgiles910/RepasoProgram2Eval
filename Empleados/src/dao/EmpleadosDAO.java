package dao;

import java.beans.Statement;
import java.io.File;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import modelo.Empleados;

/**
 * - Clase para recoger empleados en una lista de la base de datos empleados.
 * <p> El proposito de la clase es crear varios metodos que serviran al usuario hacer consultas a la base de datos Empleados 
 * 
 * <pre> listaEmpleados = dao.getSalarioMinimoMaximo(12000, 60000);
 * 				....
 * </pre>
 * @see modelo.Empleados
 * @author giles
 * @since hoy
 * @version 1.0
 */
public class EmpleadosDAO {

	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/empresa";//
		String usuario = "root";
		String clave = "";
		Connection con = null;
		try {
			con = DriverManager.getConnection(url, usuario, clave);
			System.out.println("Conectado a la base de datos");
		} catch (SQLException e) {
			System.err.println("Error al conectar: " + e.getMessage());
		}
		return con;
	}
	public ArrayList<Empleados> empleadosSueldoMayor(int sueldoIntroducido) throws SQLException{
		
		
		ArrayList<Empleados> listaEmpleados = new ArrayList<Empleados>();
			
		String sql = "Select * from empleados where salary > ? "  ;
		
		try( Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql);){
			
			ps.setInt(1, sueldoIntroducido);
			
			try(ResultSet rs = ps.executeQuery() ){
				
				while(rs.next()) {
				listaEmpleados.add(
					new Empleados (rs.getInt("id"), rs.getString("first_name"),rs.getString("last_name"), rs.getString("department"), rs.getDouble("salary"))	
					);
				}
			}
		}
	
		return listaEmpleados;
	}
	

	// Teniendo en cuenta el mínimo máximo que se introduzca por teclado, introducir en un ArrayList los empleados que cumplan ese criterio. Visualizar dicho ArrayList.
	/**
	 * Buscar empleados cuyo salario cumpla las condiciones de la consulta minimo y maximo introducida por el usuario.
	 * 
	 * @param salarioMin Parametro salario minimo
	 * @param salarioMax	Parametro salario maximo
	 * @return listaEmpleados Devuelve la lista de empleados
	 * @throws SQLException devuelve un error SQL en caso de darse
	 */
	public ArrayList<Empleados> getSalarioMinimoMaximo (double salarioMin, double salarioMax) throws SQLException{
		
		ArrayList<Empleados> listaEmpleados = new ArrayList<Empleados>();
		
		String sql = "Select * from empleados where salary between ? and ?  ";
		
		try(Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql);){
				
				ps.setDouble(1, salarioMin);
				ps.setDouble(2, salarioMax);
				
				try(ResultSet rs = ps.executeQuery()){
						while( rs.next()) {
							listaEmpleados.add( new Empleados(rs.getInt("id"), rs.getString("first_name"),rs.getString("last_name"), rs.getString("department"), rs.getDouble("salary"))
								);
						}
				}
		}
		
		return listaEmpleados;
	}
	
	//get empleados por departamento 

	public ArrayList<Empleados> getPorDepartamento (String departamento) throws SQLException{
		
		ArrayList<Empleados> listaEmpleados = new ArrayList<Empleados>();
		
		String sql = "select * from empleados where department = ?";
		
		try(Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement(sql))  {
			ps.setString(1, departamento);
				try(ResultSet rs = ps.executeQuery()) {
					while(rs.next()) {
						listaEmpleados.add(new Empleados(rs.getInt("id"), rs.getString("first_name"),rs.getString("last_name"), rs.getString("department"), rs.getDouble("salary")));
					}
				}
			}	
				return listaEmpleados;
	}
	
	
	// ejemplo escritura en fichero local
	 public void escribirCSV(String ruta, ArrayList<Empleados> lista) throws Exception {

	        // Crear el fichero
	        File fichero = new File(ruta);

	        // Crear PrintWriter para escribir
	        PrintWriter pw = new PrintWriter(fichero);

	        // Escribir cabecera
	        pw.println("id,first_name,last_name,department,salary");

	        // Recorrer la lista usando for con get(i)
	        for (int i = 0; i < lista.size(); i++) {
	            pw.println(
	                lista.get(i).getId() + "," +
	                lista.get(i).getNombre() + "," +
	                lista.get(i).getApellido1() + "," +
	                lista.get(i).getDepartamento() + "," +
	                lista.get(i).getSalario()
	            );
	        }

	        // Cerrar el fichero
	        pw.close();
	    }
	 
	 // ejemplo consulta simple
	    public ArrayList<Empleados> getTodosEmpleados() throws Exception {

	        ArrayList<Empleados> lista = new ArrayList<>();

	        String sql = "SELECT * FROM empleados";

	        // TODO: tu método getConnection() devuelve la conexión JDBC
	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {

	            while (rs.next()) {
	                lista.add(new Empleados(
	                    rs.getInt("id"),
	                    rs.getString("first_name"),
	                    rs.getString("last_name"),
	                    rs.getString("department"),
	                    rs.getDouble("salary")
	                ));
	            }

	        } // Conexión, PreparedStatement y ResultSet se cierran automáticamente

	        return lista;
	    }
	    
	    // Método para borrar un empleado según su id
	    public void deleteEmpleado(int id) throws Exception {
	    	// metodo es void.
	        String sql = "DELETE FROM empleados WHERE id=?";

	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	        	
	            ps.setInt(1, id);   // pasamos el id como parámetro
	            ps.executeUpdate(); // ejecuta el DELETE
	          //NO hay resultSet, no devuelve nada, simplemente se ejecuta
	            
	        } // Conexión y PreparedStatement se cierran automáticamente
	    }
	    
	    // Método para actualizar los datos de un empleado
	    public void updateEmpleado(Empleados e) throws Exception {

	        String sql = "UPDATE empleados SET first_name=?, last_name=?, department=?, salary=? WHERE id=?";

	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, e.getNombre());
	            ps.setString(2, e.getApellido1());
	            ps.setString(3, e.getDepartamento());
	            ps.setDouble(4, e.getSalario());
	            ps.setInt(5, e.getId());

	            ps.executeUpdate(); // ejecuta el UPDATE

	        } // Conexión y PreparedStatement se cierran automáticamente
	    }
}
