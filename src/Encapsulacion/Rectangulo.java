package Encapsulacion;

public class Rectangulo {
	 double base;
	    double altura;

	    public Rectangulo(double base, double altura) {
	        this.base = base;
	        this.altura = altura;
	    }

	    public double area() {
	        return base * altura;
	    }

	    public double perimetro() {
	        return 2 * (base + altura);
	    }

	    public void info(String nombre) {
	        System.out.println(nombre);
	        System.out.println("Base: " + base);
	        System.out.println("Altura: " + altura);
	        System.out.println("Area: " + area());
	        System.out.println("Perimetro: " + perimetro());
	    }
}
