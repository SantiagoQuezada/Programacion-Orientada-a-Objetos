package logico;

public class Libro extends Publicacion {
	
	private String autor;
	private String editorial;

	public Libro(String id, String titulo, int ejemplares, boolean estado, String materia,
			String autor, String editorial) {
		super(id, titulo, ejemplares, estado, materia);
		this.autor = autor;
		this.editorial = editorial;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getEditorial() {
		return editorial;
	}

	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}
}