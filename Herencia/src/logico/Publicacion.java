package logico;

public class Publicacion {
	
	protected String id;
	protected String titulo;
	protected int ejemplares; 
	protected boolean estado; 
	protected String materia;
	
	public Publicacion(String id, String titulo, int ejemplares, boolean estado, String materia) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.ejemplares = ejemplares;
		this.estado = false;
		this.materia = materia;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

	public boolean isEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	public String getMateria() {
		return materia;
	}

	public void setMateria(String materia) {
		this.materia = materia;
	}
}