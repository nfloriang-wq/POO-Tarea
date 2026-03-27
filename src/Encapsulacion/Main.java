package Encapsulacion;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    programaPersona();

	    programaRectangulo();
	    
	    programaProducto();
	    
	    programaCuenta();
	    
	    Libro();
	    
	    Calculos();

		fechas();
	}
		//Programa Persona
		public static void programaPersona() {
			System.out.println("--- Programa Personas ---");
		    Persona p1 = new Persona("Miguel", "Florian", 18);
		    Persona p2 = new Persona("Brandon", "Colocho", 17);
		    Persona p3 = new Persona("Elda", "Gudiel", 45);

		    p1.mostrar();
		    p2.mostrar();
		    p3.mostrar();
		    System.out.println("\n");
		}
		//Programa Rectángulo
		public static void programaRectangulo(){
			System.out.println("--- Programa de Rectangulos ---");
			Rectangulo r1 = new Rectangulo(7.5, 5.0);
			Rectangulo r2 = new Rectangulo(5.5, 8.5);

			r1.info("Rectangulo 1:");
			r2.info("Rectangulo 2:");
			
			if (r1.area() > r2.area()) {
	            System.out.println("El Rectangulo 1 es el de mayor area.");
	        } else if (r2.area() > r1.area()) {
	            System.out.println("El Rectangulo 2 es el de mayor area.");
	        } else {
	            System.out.println("Ambos rectangulos tienen la misma area.");
	        }
			System.out.println("\n");
		}
		//Programa Producto
		public static void programaProducto() {
			System.out.println("--- Programa de Productos ---");
			Producto p1 = new Producto("M108", "Laptop Dell Latitude", 5000);
			Producto p2 = new Producto("E157", "TEL Xiaomy 13", 2500);
			p1.mostrar();
			p2.mostrar();
			System.out.println("--- Descuentos en productos ---");
			p1.aplicarDescuento(20.00);
			p2.aplicarDescuento(15.00);
			System.out.println("--- Nuevos Precios ---");
			p1.mostrar();
			p2.mostrar();
			System.out.println("\n");
		}
		//Programa Cuenta
		public static void programaCuenta() {
			System.out.println("--- Programa de Cuenta ---");
			Cuenta miCuenta = new Cuenta("Miguel", 800.00);
			
			miCuenta.mostrarSaldo();
			miCuenta.depositar(200.00);
			miCuenta.mostrarSaldo();
			miCuenta.retirar(500.00);
			miCuenta.mostrarSaldo();
			miCuenta.depositar(15.00);
			miCuenta.mostrarSaldo();
			System.out.println("\n");
		}
		//Programa Libro
		 public static void Libro() {
			 System.out.println("--- Programa Libros ---");
		        Libro l1 = new Libro("Iron Man Extremis", "Warren Ellis y Adi Granov", 168);
		        Libro l2 = new Libro("El secreto origen de Tony Stark", "Kieron Gillen", 272);
                Libro l3 = new Libro("Ultimate Iron Man", "Orson Scott Card", 128);
		        
		        verLibro(l1);
		        verLibro(l2);
		        verLibro(l3);
		        System.out.println("\n");
		    }

		    public static void verLibro(Libro lb) {
		        lb.info();
		        if (lb.esLargo()) {
		            System.out.println("-> Es un libro largo (más de 300 páginas).");
		        } else {
		            System.out.println("-> Es un libro corto.");
		            System.out.println("\n");
		        }
		    }
		    //Programa Calculadora
		    public static void Calculos() {
		    	System.out.println("--- Programa calculadora ---");
		    	Calculadora op = new Calculadora (10, 0);
		    	System.out.println("Suma " + op.sumar());
		    	System.out.println("Resta " + op.restar());
		    	System.out.println("Multiplicación " + op.multiplicar());
		    	System.out.println("Division " + op.dividir());
		    	System.out.println("\n");
		    } 
		    //Programa Fecha
		    public static void fechas() {
		    	System.out.println("--- Programa fechas ---");
		        Fecha f = new Fecha(24, 8, 2007);
		        Fecha f2 = new Fecha(16, 11, 2012);
		        Fecha f3 = new Fecha(25, 10, 0);
		        
		        verificar(f);
		        verificar(f2);
		        verificar(f3);
		        
		    }

		    public static void verificar(Fecha f) {
		        f.mostrar();
		        if (f.esValida()) {
		            System.out.println(" -> Fecha válida.");
		        } else {
		            System.out.println(" -> Fecha fuera de rango.");
		        }
		    }
}