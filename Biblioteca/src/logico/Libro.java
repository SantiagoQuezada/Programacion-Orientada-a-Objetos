package logico;

public class Libro extends Publicacion{
	protected String editorial;
	protected String autor;
	
	public Libro(String titulo, String materia,String editorial, String autor, int cantEjemplares, float costoDiario) {
		super(Biblioteca.genLibroId++, titulo, materia, cantEjemplares, costoDiario);
		this.editorial = editorial;
		this.autor = autor;
	}
	public String getEditorial() {
		return editorial;
	}
	public String getAutor() {
		return autor;
	}
}
