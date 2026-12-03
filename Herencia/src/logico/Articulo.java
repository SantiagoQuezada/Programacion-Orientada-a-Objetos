package logico;

public class Articulo extends Publicacion{

	private String arbitro;
	private String autor; 

	public Articulo(String id, String titulo, int ejemplares, boolean estado, String materia,
			String arbitro, String autor) {
		super(id, titulo, ejemplares, estado, materia);
		this.arbitro = arbitro;
		this.autor = autor;
	}

	public String getArbitro() {
		return arbitro;
	}

	public void setArbitro(String arbitro) {
		this.arbitro = arbitro;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}
}