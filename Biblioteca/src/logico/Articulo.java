package logico;

public class Articulo extends Publicacion{
	private String arbitro;
	private String autor;

	public Articulo(String titulo, String materia, String arbitro, String autor, int cantEjemplares, float costoDiario) {
		super(Biblioteca.genArticuloId++, titulo, materia, cantEjemplares, costoDiario);
		this.arbitro = arbitro;
		this.autor = autor;
	}

	public String getArbitro() {
		return arbitro;
	}

	public String getAutor() {
		return autor;
	}
}
