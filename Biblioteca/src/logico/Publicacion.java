package logico;

public abstract class Publicacion {
	
	private int id;
	private String titulo;
	private String materia;
	private int cantEjemplares;
	private boolean estado;
	private float costoDiario;
	public Publicacion(int id, String titulo, String materia, int cantEjemplares, float costoDiario) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.materia = materia;
		this.cantEjemplares = cantEjemplares;
		this.estado = true;
		this.costoDiario = costoDiario;
	}
	public int getId() {
		return id;
	}
	public String getTitulo() {
		return titulo;
	}
	public String getMateria() {
		return materia;
	}
	public int getCantEjemplares() {
		return cantEjemplares;
	}
	public void setCantEjemplares(int cantEjemplares) {
		this.cantEjemplares = cantEjemplares;
	}
	public boolean isEstadoDisponible() {
		return estado;
	}
	public void setIsEstadoDisponible(boolean estado) {
		this.estado = estado;
	}
	public float getCostoDiario() {
		return costoDiario;
	}
	
	@Override
	public String toString() {
	    // Esto le dirá a Java que muestre el Título y el ID en el ComboBox
	    return getTitulo() + " (ID: " + getId() + ")"; 
	}

}
