package Encapsulacion;

public class Calculadora {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private double numero1;
	private double numero2;
	public Calculadora(double numero1, double numero2) {
		super();
		this.numero1 = numero1;
		this.numero2 = numero2;
	}
	
	public double sumar() {
		return numero1 + numero2;
	}
	public double restar() {
		return numero1 - numero2;
	}
	public double multiplicar() {
		return numero1 * numero2;
	}
	public double dividir() {
        if (numero2 == 0) {
            System.out.println("Error: No se puede dividir entre cero.");
            return 0; 
        }
        return numero1 / numero2;
    }
	
}
