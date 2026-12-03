package logico;

public class Revista extends Publicacion {

	private int anio;
	private int numero;

	public Revista(String id, String titulo, int ejemplares, boolean estado, String materia,
			int anio, int numero) {
		super(id, titulo, ejemplares, estado, materia);
		this.anio = anio;
		this.numero = numero;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}
}