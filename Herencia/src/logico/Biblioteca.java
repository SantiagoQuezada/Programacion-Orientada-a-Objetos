package logico;

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Biblioteca {

	private ArrayList<Publicacion> misPublicaciones;
	private ArrayList<Cliente> misClientes;
	private ArrayList<Prestamo> misPrestaamos;
	
	private static Biblioteca instance = null;

	private Biblioteca() {
		super();
		this.misPublicaciones = new ArrayList<>();
		this.misClientes = new ArrayList<>();
		this.misPrestaamos = new ArrayList<>();
	}

	public static Biblioteca getInstance() {
		if (instance == null) {
			instance = new Biblioteca();
		}
		return instance;
	}

	public ArrayList<Publicacion> getMisPublicaciones() { return misPublicaciones; }
	public ArrayList<Cliente> getMisClientes() { return misClientes; }
	public ArrayList<Prestamo> getMisPrestaamos() { return misPrestaamos; }

	
	public void insertarCliente(Cliente cliente) {
		misClientes.add(cliente);
	}

	public Cliente findCliente(String id) {
		for (Cliente c : misClientes) {
			if (c.getId().equalsIgnoreCase(id)) return c;
		}
		return null;
	}
	
	public Cliente findClienteByCedula(String cedula) {
		for (Cliente c : misClientes) {
			if (c.getCedula().equalsIgnoreCase(cedula)) return c;
		}
		return null;
	}

	public boolean modificarCliente(String id, String nuevaCedula, String nuevoNombre, String nuevaDireccion) {
		Cliente cliente = findCliente(id);
		if (cliente != null && cliente.isActivo()) { 
			cliente.setCedula(nuevaCedula);
			cliente.setNombre(nuevoNombre);
			cliente.setDireccion(nuevaDireccion);
			return true; 
		}
		return false; 
	}

	public boolean eliminarCliente(String id) {
		Cliente cliente = findCliente(id);
		if (cliente != null) {
			cliente.setActivo(false); 
			return true;
		}
		return false;
	}

	public ArrayList<Cliente> getClientesActivos() {
		ArrayList<Cliente> activos = new ArrayList<>();
		for (Cliente c : misClientes) {
			if (c.isActivo()) {
				activos.add(c);
			}
		}
		return activos;
	}

	
	public void insertarPublicacion(Publicacion publicaciones) {
		misPublicaciones.add(publicaciones);
	}

	public Publicacion findPublicacion(String id) {
		for (Publicacion p : misPublicaciones) {
			if (p.getId().equalsIgnoreCase(id)) return p;
		}
		return null;
	}

	public String getTituloById(String id) {
		Publicacion p = findPublicacion(id);
		return (p != null) ? p.getTitulo() : "";
	}

	public boolean eliminarPublicacion(String id) {
		Publicacion p = findPublicacion(id);
		if (p != null) {
			if (p.isEstado()) {
				return false; 
			}
			misPublicaciones.remove(p);
			return true;
		}
		return false;
	}

	public boolean actualizarPublicacion(Publicacion pubActualizada) {
		for (int i = 0; i < misPublicaciones.size(); i++) {
			if (misPublicaciones.get(i).getId().equals(pubActualizada.getId())) {
				misPublicaciones.set(i, pubActualizada);
				return true;
			}
		}
		return false;
	}

	public double doPrestamo(String idPrestamo, String idPublicacion, String idCliente, int dias) {
		double costo = 0;
		Publicacion publi = findPublicacion(idPublicacion);
		Cliente client = findCliente(idCliente);

		if (publi != null && client != null && client.isActivo()) {
			if (!publi.isEstado() && client.getCantPrestamosActivos() < 5) {
				LocalDateTime hoy = LocalDateTime.now();
				LocalDateTime entrega = hoy.plusDays(dias);
				
				Prestamo prest = new Prestamo(idPrestamo, hoy, entrega, publi, client, 100);
				
				misPrestaamos.add(prest);
				client.insertarPrestamo(prest);
				publi.setEjemplares(publi.getEjemplares() - 1);

				if (publi.getEjemplares() == 0) {
					publi.setEstado(true);
				}
				
				costo = prest.getPrecioTotal();
			}
		}
		return costo;
	}

	public double devolverDocumento(String idPublicacion, String idCliente) {
		double totalPagar = 0;

		for (Prestamo p : misPrestaamos) {
			if (p.getPublicacion().getId().equalsIgnoreCase(idPublicacion) 
			 && p.getCliente().getId().equalsIgnoreCase(idCliente) 
			 && p.isEstado()) {
				
				p.setEstado(false);
				p.getCliente().devolverPrestamo(p);
				Publicacion publi = p.getPublicacion();
				publi.setEjemplares(publi.getEjemplares() + 1);
				publi.setEstado(false);
				totalPagar = p.getPrecioTotal() + p.calcularMora();
				return totalPagar;
			}
		}
		return totalPagar;
	}

	public String tipoPubMasProrrogada() {
		int cantLibro = 0, cantRevista = 0, cantArticulo = 0;

		for (Prestamo p : misPrestaamos) {
			if (p.isProrroga()) { 
				if (p.getPublicacion() instanceof Libro) cantLibro++;
				else if (p.getPublicacion() instanceof Revista) cantRevista++;
				else if (p.getPublicacion() instanceof Articulo) cantArticulo++;
			}
		}

		if (cantLibro == 0 && cantRevista == 0 && cantArticulo == 0) return "Ninguno";
		if (cantLibro >= cantRevista && cantLibro >= cantArticulo) return "Libro";
		if (cantRevista >= cantLibro && cantRevista >= cantArticulo) return "Revista";
		return "Artículo";
	}

	public Publicacion publicacionMasProrrogada() {
		Publicacion top = null;
		int max = 0;
		for (Publicacion p : misPublicaciones) {
			int count = 0;
			for (Prestamo prest : misPrestaamos) {
				if (prest.getPublicacion().getId().equals(p.getId()) && prest.isProrroga()) count++;
			}
			if (count > max) { max = count; top = p; }
			else if (count == 1 && top == null) { top = p; max = 1; }
		}
		return top;
	}

	public String tipoPubMasMorosa() {
		long diasLibro = 0, diasRevista = 0, diasArticulo = 0;
		LocalDateTime hoy = LocalDateTime.now();

		for (Prestamo p : misPrestaamos) {
			if (p.isEstado() && hoy.isAfter(p.getFin())) {
				long diasRetraso = ChronoUnit.DAYS.between(p.getFin(), hoy);
				if (p.getPublicacion() instanceof Libro) diasLibro += diasRetraso;
				else if (p.getPublicacion() instanceof Revista) diasRevista += diasRetraso;
				else if (p.getPublicacion() instanceof Articulo) diasArticulo += diasRetraso;
			}
		}

		if (diasLibro == 0 && diasRevista == 0 && diasArticulo == 0) return "Ninguno";
		if (diasLibro >= diasRevista && diasLibro >= diasArticulo) return "Libro";
		if (diasRevista >= diasLibro && diasRevista >= diasArticulo) return "Revista";
		return "Artículo";
	}

	public Publicacion publicacionMasMorosa() {
		Publicacion top = null;
		long maxDias = 0;
		LocalDateTime hoy = LocalDateTime.now();
		for (Publicacion p : misPublicaciones) {
			long diasAtrasoPub = 0;
			for (Prestamo prest : misPrestaamos) {
				if (prest.getPublicacion().getId().equals(p.getId()) && prest.isEstado() && hoy.isAfter(prest.getFin())) {
					diasAtrasoPub += ChronoUnit.DAYS.between(prest.getFin(), hoy);
				}
			}
			if (diasAtrasoPub > maxDias) { maxDias = diasAtrasoPub; top = p; }
		}
		return top;
	}
}