package logico;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {
	
	
	private int idPrestamo = 0;
	private LocalDate fechaSolicitud;
	private LocalDate fechaDevolucion;
	private LocalDate fechaRealDeEntrega;
	private boolean prorroga;
	private Cliente cliente;
	private Publicacion publicacion;
	private boolean estado;
	private float costoTotalAlquiler;
	private float recargoXretraso = 0;
	private long diasRetrasados = 0;
	public Prestamo(LocalDate fechaSolicitud, LocalDate fechaDevolucion, Cliente cliente, Publicacion publicacion) {
		super();
		this.idPrestamo = Biblioteca.genPrestamoId++;
		this.fechaSolicitud = fechaSolicitud;
		this.fechaDevolucion = fechaDevolucion;
		this.fechaRealDeEntrega = null;
		this.prorroga = false;
		this.cliente = cliente;
		this.publicacion = publicacion;
		this.estado = true;
		this.costoTotalAlquiler = 0f;
	}
	public LocalDate getFechaSolicitud() {
		return fechaSolicitud;
	}
	public void setFechaSolicitud(LocalDate fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}
	public LocalDate getFechaDevolucion() {
		return fechaDevolucion;
	}
	public void setFechaDevolucion(LocalDate fechaDevolucion) {
		this.fechaDevolucion = fechaDevolucion;
	}
	public boolean isProrroga() {
		return prorroga;
	}
	public void setProrroga(boolean prorroga) {
		this.prorroga = prorroga;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public Publicacion getPublicacion() {
		return publicacion;
	}
	public void setPublicacion(Publicacion publicacion) {
		this.publicacion = publicacion;
	}
	public boolean isActivo() {
		return estado;
	}
	public void setIsActivo(boolean estado) {
		this.estado = estado;
	}
	public LocalDate getFechaRealDeEntrega() {
		return fechaRealDeEntrega;
	}
	public void setFechaRealDeEntrega(LocalDate fechaRealDeEntrega) {
		this.fechaRealDeEntrega = fechaRealDeEntrega;
	}
	public float getCostoTotalAlquiler() {
		return costoTotalAlquiler;
	}
	public void setCostoTotalAlquiler(float costoTotalAlquiler) {
		this.costoTotalAlquiler = costoTotalAlquiler;
	}
	public float getRecargoXretraso() {
		return recargoXretraso;
	}
	public long getDiasRetrasados() {
		return diasRetrasados;
	}
	
	//Costo total por días de alquiler
	public float calcularCostoTotal(){
		long diasPrestamo = ChronoUnit.DAYS.between(fechaSolicitud, fechaDevolucion);
		float costoDiario = publicacion.getCostoDiario();
		float costoBase = diasPrestamo * costoDiario, costoTotal = costoBase;
		if(fechaRealDeEntrega != null) {
			if(fechaRealDeEntrega.isAfter(fechaDevolucion) && prorroga == false) {
				long diasRetraso = ChronoUnit.DAYS.between(fechaDevolucion, fechaRealDeEntrega);
				float recargoPorRetraso = (float) (diasRetraso * (costoDiario * 1.50f));
				this.diasRetrasados = diasRetraso;
				this.recargoXretraso = recargoPorRetraso;
				costoTotal = costoBase + recargoPorRetraso;
			}
			
		}
		
		this.costoTotalAlquiler = costoTotal;
		return costoTotal;
	}
	public int getIdPrestamo() {
		return idPrestamo;
	}
	public void setIdPrestamo(int idPrestamo) {
		this.idPrestamo = idPrestamo;
	}
	
	public static float calcularCostoTotalPresentable(LocalDate fechaSoli, int diasFechaDev, Publicacion publi){
		LocalDate fechaDevol = fechaSoli.plusDays(diasFechaDev);
		long diasPrestamo = ChronoUnit.DAYS.between(fechaSoli, fechaDevol);
		float costoDiario = publi.getCostoDiario();
		float costoBase = diasPrestamo * costoDiario, costoTotal = costoBase;

		return costoTotal;
	}
	
	public void prorrogarPrestamo(int dias) {
		boolean prorrogado = false;
		
	}
}
