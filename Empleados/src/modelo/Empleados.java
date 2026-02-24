package modelo;

public class Empleados {

	private int id;
	private String nombre;
	private String apellido1;
	private String departamento;
	private double salario;

	public Empleados() {
		
	}

	public Empleados(int id, String nombre, String apellido1, String departamento, double salario) {
		
		this.id = id;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.departamento = departamento;
		this.salario = salario;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido1() {
		return apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	@Override
	public String toString() {
		return "Empleados [id=" + id + ", nombre=" + nombre + ", apellido1=" + apellido1 + ", departamento="
				+ departamento + ", salario=" + salario + "]";
	}
	
}
