package Encapsulacion;

public class Cuenta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String titular;
	private double saldo;
	public Cuenta(String titular, double saldo) {
		super();
		this.titular = titular;
		this.saldo = saldo;
	}
	
	public void depositar(double monto) {
		if (monto > 0) {
			saldo += monto;
			System.out.println("El deposito es de: " + monto);
		}
	}
	public void retirar(double monto) {
		if (monto <= saldo) {
			saldo -= monto;
			System.out.println("El retiro es de " + monto);
		} else {
			System.out.println("Su saldo es insuficiente para poder hacer un retiro.");
		}
	}
	public void mostrarSaldo() {
		System.out.println("El titular es " + titular + " y su saldo Q" + saldo);
	}
}
