package Encapsulacion;

public class Libro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private String titulo;
	private String Autor;
	private int paginas;
	public Libro(String titulo, String autor, int paginas) {
		super();
		this.titulo = titulo;
		Autor = autor;
		this.paginas = paginas;
	}
	
	public boolean esLargo() {
		return paginas > 300;
	}
	
	public void info() {
		System.out.println("Libro: " + titulo + " | Autor: " + Autor + " (" + paginas + " pags)");
	}
		
	}
	
