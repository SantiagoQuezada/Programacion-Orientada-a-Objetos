package logico;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Prestamo {

	private String id; 
	private LocalDateTime inicio; 
	private LocalDateTime fin;   
	private Publicacion publicacion;
	private Cliente cliente;
	private boolean estado; 
	private boolean prorroga;
	private double costoPorDia;
	private double precioTotal;

	public Prestamo(String id, LocalDateTime inicio, LocalDateTime fin, Publicacion publicacion, Cliente cliente, int costoPorDia) {
		super();
		this.id = id;
		this.inicio = inicio;
		this.fin = fin;
		this.publicacion = publicacion;
		this.cliente = cliente;
		this.estado = true;
		this.prorroga = false;
		this.costoPorDia = costoPorDia;
		this.precioTotal = calcularPrecio();
	}

	public double calcularPrecio() {

		long dias = ChronoUnit.DAYS.between(inicio, fin);
		if(dias == 0) dias = 1;
		return dias * costoPorDia;
	}

	public void prorrogar(int diasExtra) {
		if (!prorroga) {
			fin = fin.plusDays(diasExtra);
			prorroga = true;
			precioTotal = calcularPrecio();
		}
	}

	public double calcularMora() {
		double mora = 0;
		LocalDateTime hoy = LocalDateTime.now();
		if (hoy.isAfter(fin) && !prorroga && estado) {
			long diasRetraso = ChronoUnit.DAYS.between(fin, hoy);
			if (diasRetraso > 0) {
				mora = diasRetraso * (costoPorDia * 1.5);
			}
		}
		return mora;
	}

	public String getId() { return id; }
	public double getPrecioTotal() { return precioTotal; }
	public LocalDateTime getFin() { return fin; }
	public LocalDateTime getInicio() { return inicio; }
	public Publicacion getPublicacion() { return publicacion; }
	public Cliente getCliente() { return cliente; }
	public boolean isEstado() { return estado; }
	public void setEstado(boolean estado) { this.estado = estado; }
	public boolean isProrroga() { return prorroga; }
}