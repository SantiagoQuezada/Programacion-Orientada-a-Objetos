package logico;

import java.util.ArrayList;

public class Puerto {

	private ArrayList<Alquiler> listaAlquileres;
	public static Puerto puerto = null;

	private Puerto() {
		super();
		this.listaAlquileres = new ArrayList<>();
	}

	public static Puerto getInstance() {
		if (puerto == null) {
			puerto = new Puerto();
		}
		return puerto;
	}

	public ArrayList<Alquiler> getListaAlquileres() {
		return listaAlquileres;
	}

	public void setListaAlquileres(ArrayList<Alquiler> listaAlquileres) {
		this.listaAlquileres = listaAlquileres;
	}
	
	public void agregarAlquiler (Alquiler alquiler)
	{
		listaAlquileres.add(alquiler);
	}
	
	public void eliminarAlquiler(Alquiler alquiler) {
		listaAlquileres.remove(alquiler);
	}
	
	public Alquiler getAlquiler(int index) {
		if(index>=0 && index < listaAlquileres.size()) {
			return listaAlquileres.get(index);
		}
		return null;
	}
	
	public double calcularTotalIngresos() {
		double total = 0;
		for (Alquiler a: listaAlquileres) {
			total += a.calcularAlquiler();
		}
		return total;
	}
}