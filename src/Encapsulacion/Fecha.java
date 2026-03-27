package Encapsulacion;

public class Fecha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public boolean esValida() {
        boolean diaCorrecto = (dia >= 1 && dia <= 31);
        boolean mesCorrecto = (mes >= 1 && mes <= 12);
        boolean anioCorrecto = (anio > 0);
        return diaCorrecto && mesCorrecto && anioCorrecto;
    }

    public void mostrar() {
        System.out.print(dia + "/" + mes + "/" + anio);
    }
}
