package logico;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Cliente {
	
	private int id = 0;
	private String numIdentidad;
	private String nombre;
	private String direccion;
	private ArrayList<Prestamo>misPrestamos;
	public static int cantPrestamosActivos;
	private boolean isActivo;
	public Cliente(String numIdentidad, String nombre, String direccion) {
		super();
		this.id = Biblioteca.genIdCliente++;
		this.numIdentidad = numIdentidad;
		this.nombre = nombre;
		this.direccion = direccion;
		misPrestamos = new ArrayList<>();
		cantPrestamosActivos = 0;
		this.isActivo = true;
	}
	public String getNumIdentidad() {
		return numIdentidad;
	}
	public void setNumIdentidad(String numIdentidad) {
		this.numIdentidad = numIdentidad;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public ArrayList<Prestamo> getMisPrestamos() {
		return misPrestamos;
	}
	public void setMisPrestamos(ArrayList<Prestamo> misPrestamos) {
		this.misPrestamos = misPrestamos;
	}
	public int getCantPrestamosActivos() {
		return cantPrestamosActivos;
	}
	public void setCantPrestamosActivos(int cantPrestamosActivos) {
		this.cantPrestamosActivos = cantPrestamosActivos;
	}
	public boolean isActivo() {
		return isActivo;
	}
	public void setActivo(boolean isActivo) {
		this.isActivo = isActivo;
	}
	public int getId() {
		return id;
	}
	
	public Publicacion buscarPublicacionDeClienteByTitulo(String titulo) {
		for(Prestamo p : misPrestamos) {
			if(p.getPublicacion().getTitulo().equalsIgnoreCase(titulo)) {
				return p.getPublicacion(); 
			}
		}
		return null;
	}
	
	/*public boolean prorrogarPrestamo(String idPrestamo, int diasExtra) {
	    boolean hacer = false;
	    Prestamo prest = findPrestamobyId(idPrestamo);
	    if (prest != null && prest.isActivo()) {
	        Calendar aux = Calendar.getInstance();
	        aux.setTime(prest.getFin());
	        aux.add(Calendar.DAY_OF_MONTH, diasExtra);
	        prest.setFin(aux.getTime());
	        prest.setProrroga(true);
	        hacer = true;
	    }
	    return hacer;
	}
	 */
	
	//Prorrogar una publicación
	public boolean prorrogarPrestamoByIdYDias(int idPrestamo, int diasProrroga) {
		boolean realizar = false;
		Prestamo prest = buscarPrestamoById(idPrestamo);
		if(prest != null && prest.isActivo() && !prest.isProrroga()) {
			
			LocalDate fechaDevolver = prest.getFechaDevolucion().plusDays(diasProrroga);
			prest.setFechaDevolucion(fechaDevolver);
			prest.setProrroga(true);
			
			realizar = true;
		}
		return realizar;
	}
	
	private Prestamo buscarPrestamoByPublicacion(Publicacion publi) {
		for(Prestamo prest : misPrestamos) {
			if(prest.getPublicacion().getId() == publi.getId()) {
				return prest;
			}
		}
		return null;
	}
	
	private Prestamo buscarPrestamoById(int idPrestamo) {
		for(Prestamo prest : misPrestamos) {
			if(prest.getIdPrestamo() == idPrestamo) {
				return prest;
			}
		}
		return null;
	}
	//g) Realizar la devolución de un documento. 
	public boolean devolverPublicacionByIdYDiasPrueba(int id, int diasEntregaReal) {
		boolean devolver = false;
		Publicacion publi = buscarPublicacionDeClienteById(id);
		Prestamo prest = buscarPrestamoByPublicacion(publi);
		
		if(publi != null && prest != null) {
			LocalDate fechaRealDevol = prest.getFechaSolicitud().plusDays(diasEntregaReal);
			for(int ind = 0; ind < misPrestamos.size(); ind++) {
				if(misPrestamos.get(ind).getPublicacion().getId() == publi.getId()) {
					misPrestamos.get(ind).setFechaRealDeEntrega(fechaRealDevol);
					float costoFinal = misPrestamos.get(ind).calcularCostoTotal();
					misPrestamos.get(ind).setCostoTotalAlquiler(costoFinal);
					misPrestamos.get(ind).setIsActivo(false);
					//misPrestamos.remove(ind);
					sumarCantUnaPublicacion(publi);
					if(cantPrestamosActivos >= 1) {
						cantPrestamosActivos--;						
					}
					devolver = true;
				}
			}
		}
		return devolver;
	}
	
	public boolean devolverPublicacionByIdYDias(int id, LocalDate fechaEntrega) {
		boolean devolver = false;
		Publicacion publi = buscarPublicacionDeClienteById(id);
		Prestamo prest = buscarPrestamoByPublicacion(publi);
		
		if(publi != null && prest != null) {
			for(int ind = 0; ind < misPrestamos.size(); ind++) {
				if(misPrestamos.get(ind).getPublicacion().getId() == publi.getId()) {
					misPrestamos.get(ind).setFechaRealDeEntrega(fechaEntrega);
					float costoFinal = misPrestamos.get(ind).calcularCostoTotal();
					misPrestamos.get(ind).setCostoTotalAlquiler(costoFinal);
					misPrestamos.get(ind).setIsActivo(false);
					//misPrestamos.remove(ind);
					sumarCantUnaPublicacion(publi);
					if(cantPrestamosActivos >= 1) {
						cantPrestamosActivos--;						
					}
					devolver = true;
				}
			}
		}
		return devolver;
	}
	
	public Publicacion buscarPublicacionDeClienteById(int id) {
		for(Prestamo p : misPrestamos) {
			if(p.getPublicacion().getId() == id) {
				return p.getPublicacion(); 
			}
		}
		return null;
	}
	public void sumarCantUnaPublicacion(Publicacion publi) {
		Biblioteca biblio = Biblioteca.getInstance();
		for(Publicacion p: biblio.getMisPublicaciones()) {
			if(p.getId() == publi.getId()) {
				p.setCantEjemplares(p.getCantEjemplares()+1);
				return;
			}
		}
	}
	
	public void mostrarTitulosPrestamosByCliente(Cliente cli) {
		for(Prestamo p : cli.getMisPrestamos()) {
			System.out.println(p.getPublicacion().getTitulo());
		}		
	}
	
	public String nombreYCedula() {
		return nombre + " (" + numIdentidad + ")";
	}
	
	@Override
	public String toString() {
	    String nombreMostrar = "";
	    if(getNombre() != null && !getNombre().isEmpty()) {
	    	nombreMostrar = getNombre();
	    }
	    else {
	    	nombreMostrar = "Sin Nombre";	
	    }
	    
	    return "ID: " + getId() + " - " + nombreMostrar;
	}
	
}
