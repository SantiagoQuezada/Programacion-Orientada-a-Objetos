package logico;

public class Revista extends Publicacion{
	protected int anio;
	protected int numero;
	public Revista(String titulo, String materia, int anio, int numero, int cantEjemplares ,float costoDiario) {
		super(Biblioteca.genRevistaId++, titulo, materia, cantEjemplares, costoDiario);
		this.anio = anio;
		this.numero = numero;
	}
	public int getAnio() {
		return anio;
	}
	public int getNumero() {
		return numero;
	}
}
