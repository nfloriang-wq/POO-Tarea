package Encapsulacion;

public class Persona {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	String nombre;
	String apellido;
	int edad;
	public Persona(String nombre, String apellido, int edad) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
	}
	
	public void mostrar() {
        System.out.println("Datos: " + nombre + " " + apellido + ", Edad: " + edad);
	}
	
}
