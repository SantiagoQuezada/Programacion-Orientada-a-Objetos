package logico;

public class Alquiler {

	Cliente cliente;
	Barco barco;
	int numeroDias;
	String posicionAmarre;
	
	
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public Barco getBarco() {
		return barco;
	}
	public void setBarco(Barco barco) {
		this.barco = barco;
	}
	public int getNumeroDias() {
		return numeroDias;
	}
	public void setNumeroDias(int numeroDias) {
		this.numeroDias = numeroDias;
	}
	public String getPosicionAmarre() {
		return posicionAmarre;
	}
	public void setPosicionAmarre(String posicionAmarre) {
		this.posicionAmarre = posicionAmarre;
	}
	
	
	public double calcularAlquiler() {
	
		double valorFijo = 57.25;
		return numeroDias * (barco.getEslora() * 10) * valorFijo;
	}
	
}
