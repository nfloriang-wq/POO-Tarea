package Encapsulacion;

public class Producto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String codigo;
    private String nombre;
    private double precio;

    // Constructor
    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public void aplicarDescuento(double porcentaje) {
        double descuento = precio * (porcentaje / 100);
        precio = precio - descuento;
        System.out.println("Descuento del " + porcentaje + "% aplicado a: " + nombre);
    }

    public void mostrar() {
        System.out.println("Cod: " + codigo + " | " + nombre + " | Precio final: Q" + precio);
    }
}
