package logico;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Biblioteca{


	public static Biblioteca biblio = null;
	private ArrayList<Publicacion>misPublicaciones;
	private ArrayList<Cliente>misClientes;
	private ArrayList<Prestamo>misPrestamos;

	public static int genIdCliente = 1;
	public static int genLibroId = 100001;
	public static int genRevistaId = 200001;
	public static int genArticuloId = 300001;
	public static int genPrestamoId = 1;

	private Biblioteca() {
		super();
		this.misPublicaciones = new ArrayList<>();
		this.misClientes = new ArrayList<>();
		this.misPrestamos = new ArrayList<>();
	}
	public static Biblioteca getInstance(){
		if(biblio == null) {
			biblio = new Biblioteca();
		}
		return biblio;
	}
	public ArrayList<Publicacion> getMisPublicaciones() {
		return misPublicaciones;
	}
	public void setMisPublicaciones(ArrayList<Publicacion> misPublicaciones) {
		this.misPublicaciones = misPublicaciones;
	}
	public ArrayList<Cliente> getMisClientes() {
		return misClientes;
	}
	public void setMisClientes(ArrayList<Cliente> misClientes) {
		this.misClientes = misClientes;
	}
	public ArrayList<Prestamo> getMisPrestamos() {
		return misPrestamos;
	}
	public void setMisPrestamos(ArrayList<Prestamo> misPrestamos) {
		this.misPrestamos = misPrestamos;
	}

	//c) Insertar una publicación
	public void insertarPublicacion(Publicacion publi) {
		misPublicaciones.add(publi);
	}

	//d) Buscar titulo de una publicación por su ID
	public String buscarTituloPublicacionById(int id) {
		String titulo = "";	
		for(int ind = 0; ind < misPublicaciones.size(); ind++) {
			if(misPublicaciones.get(ind).getId() == id) {
				titulo = misPublicaciones.get(ind).getTitulo();
				return titulo;
			}
		}
		return null;
	}

	//e) Calcular la cantidad de documentos de una materia dada
	public int contarPublicacionesByMateria(String materia) {
		int cant = 0;
		for(Publicacion publi: misPublicaciones) {
			if(publi.getMateria().equalsIgnoreCase(materia)) {
				cant++;
			}
		}
		return cant;
	}

	/*
	public float doPrestamo(String idPublicacion, String idCliente, int fin) {
	    float monto = 0f;
	    Publicacion publi = findPublicacion(idPublicacion);
	    Cliente client = findCliente(idCliente);

	    if (publi != null && client != null) {
	        if (!publi.isEstado() && client.getCantPrestamosActivos() < 5) {
	            Calendar aux = Calendar.getInstance();
	            aux.add(Calendar.DAY_OF_MONTH, fin);
	            Date entrega = aux.getTime();

	            genPrestamoId++;
	            Prestamo prest = new Prestamo(entrega, publi, client, String.format("%06d", genPrestamoId));

	            monto = publi.calcularMonto(fin);

	            prest.setPrecioTotal(monto);

	            prestamos.add(prest);
	            client.insertarPrestamo(prest);

	            publi.setEjemplares(publi.getEjemplares() - 1);
	            if (publi.getEjemplares() == 0) {
	                publi.setEstado(true);
	            }
	        }
	    }
	    return monto;
	}
	 */

	//f) Realizar un préstamo de un documento. FALTA
	public float realizarPrestamo(int id, int idPublicacion, int diasPrestamo) {
		float monto = 0f;
		Cliente cli = buscarClienteById(id);
		Publicacion publi = buscarPublicacionById(idPublicacion);
		LocalDate fechaSolicitud = LocalDate.now();
		LocalDate fechaDevolver = fechaSolicitud.plusDays(diasPrestamo);

		if(cli != null && publi != null ) {
			if(cli.getCantPrestamosActivos() < 5 && publi.isEstadoDisponible()) {

				Prestamo prest = new Prestamo(fechaSolicitud, fechaDevolver, cli, publi);
				monto = prest.calcularCostoTotal();

				misPrestamos.add(prest);

				cli.getMisPrestamos().add(prest);
				cli.setCantPrestamosActivos(cli.getCantPrestamosActivos()+1); 

				publi.setCantEjemplares(publi.getCantEjemplares()-1);

				if(publi.getCantEjemplares() == 0) {
					publi.setIsEstadoDisponible(false);
				}
			}
		}
		return monto;
	}

	public Publicacion buscarPublicacionById(int idPublicacion) {
		for(Publicacion publi : misPublicaciones) {
			if(publi.getId() == idPublicacion) {
				return publi;
			}
		}

		return null;
	}
	public Cliente buscarClienteByNumIdentidad(String numIdentidad) {
		for(Cliente c: biblio.getMisClientes()) {
			if(c.getNumIdentidad().equalsIgnoreCase(numIdentidad)) {
				return c;
			}
		}
		return null;
	}

	public Cliente buscarClienteById(int id) {
		for(Cliente c: biblio.getMisClientes()) {
			if(c.getId() == id) {
				return c;
			}
		}
		return null;
	}

	//g) Realizar la devolución de un documento. 
	//HECHA EN CLIENTE

	//h) Conocer la cantidad de documentos de cada tipo que se le ha prestado a un cliente.
	public void cantTipoPublicacionPrestCliente(Cliente cli) {
		int cantLibros = 0, cantArticulos = 0, cantRevistas = 0;
		for(Prestamo prest : cli.getMisPrestamos()) {
			if(prest.getPublicacion() instanceof Libro) {
				cantLibros++;
			}
			else if(prest.getPublicacion() instanceof Articulo) {
				cantArticulos++;
			}
			else if(prest.getPublicacion() instanceof Revista) {
				cantRevistas++;
			}
		}
		System.out.println("Cantidad de Libros prestados al cliente: " + cli.getNombre() + " = " + cantLibros);
		System.out.println("Cantidad de Revistas prestadas al cliente: " + cli.getNombre() + " = " + cantRevistas);
		System.out.println("Cantidad de Articulos prestados al cliente: " + cli.getNombre() + " = " + cantArticulos);

	}

	//i) Determinar la cantidad de revistas de una materia dada que posee la biblioteca
	public int contarRevistasByMateria(String materia) {
		int cant = 0;
		for(Publicacion publi: misPublicaciones) {
			if(publi instanceof Revista) {
				Revista revista = (Revista) publi;
				if(revista.getMateria().equalsIgnoreCase(materia)) {
					cant++;
				}
			}
		}
		return cant;
	}

	//j) Dado un libro o un artículo determinar si quedan ejemplares disponibles en la biblioteca.
	public int contarEjemplaresByLibroOArticulo(Publicacion publi) {
		int cantEjemplares = -1;
		for(int ind = 0; ind < misPublicaciones.size(); ind++)
		{
			if(biblio.getMisPublicaciones().get(ind).equals(publi)) {
				cantEjemplares = biblio.getMisPublicaciones().get(ind).getCantEjemplares();
			}
		}
		return cantEjemplares;
	}

	//Publicacion más prorrogada
	public String publiMasProrrogada() {
		String publiMasProrrogada = null;
		long cantProrrogaLibro = 0;
		long cantProrrogaArt = 0;
		long cantProrrogaRev = 0;
		//long mayorProrroga = 0;

		for(Prestamo prest : misPrestamos) {
			if(prest.getFechaRealDeEntrega() != null) 
			{
				if(prest.getPublicacion() instanceof Libro) {
					if(prest.isProrroga()) {
						cantProrrogaLibro++;
					}
				}
				if(prest.getPublicacion() instanceof Articulo) {
					if(prest.isProrroga()) {
						cantProrrogaArt++;
					}
				}
				if(prest.getPublicacion() instanceof Revista) {
					if(prest.isProrroga()) {
						cantProrrogaRev++;
					}
				}
			}
		}

		if(cantProrrogaLibro == 0 && cantProrrogaArt == 0 && cantProrrogaRev == 0) {
			publiMasProrrogada = "No hay retrasos en las publicaciones";
		}
		else if(cantProrrogaLibro >= cantProrrogaArt && cantProrrogaLibro >= cantProrrogaRev) {
			//mayorProrroga = diasRetrasoLibro;
			publiMasProrrogada = "Libro";
		}
		else if(cantProrrogaArt >= cantProrrogaLibro && cantProrrogaArt >= cantProrrogaRev) {
			//mayorProrroga = diasRetrasoArt;
			publiMasProrrogada = "Artículo";
		}
		else{
			//mayorProrroga = diasRetrasoRev;
			publiMasProrrogada = "Revista";
		}

		return publiMasProrrogada;
	}

	//Qué tipo de publicación que se ha pasado más de la fecha
	public String publiMasMorosa() {
		String publiMasMorosa = null;
		long diasRetrasoLibro = 0;
		long diasRetrasoArt = 0;
		long diasRetrasoRev = 0;
		//long mayorRetrasoDias = 0;

		for(Prestamo prest : misPrestamos) {
			if(prest.getFechaRealDeEntrega() != null) 
			{
				if(prest.getPublicacion() instanceof Libro) {
					if(prest.getFechaRealDeEntrega().isAfter(prest.getFechaDevolucion())) {
						long diasRetrasoL = ChronoUnit.DAYS.between(prest.getFechaDevolucion(), prest.getFechaRealDeEntrega());
						if(diasRetrasoL > diasRetrasoLibro) {
							diasRetrasoLibro = diasRetrasoL;
						}
					}
				}
				if(prest.getPublicacion() instanceof Articulo) {
					if(prest.getFechaRealDeEntrega().isAfter(prest.getFechaDevolucion())) {
						long diasRetrasoA = ChronoUnit.DAYS.between(prest.getFechaDevolucion(), prest.getFechaRealDeEntrega());
						if(diasRetrasoA > diasRetrasoArt) {
							diasRetrasoArt = diasRetrasoA;
						}
					}
				}
				if(prest.getPublicacion() instanceof Revista) {
					if(prest.getFechaRealDeEntrega().isAfter(prest.getFechaDevolucion())) {
						long diasRetrasoR = ChronoUnit.DAYS.between(prest.getFechaDevolucion(), prest.getFechaRealDeEntrega());
						if(diasRetrasoR > diasRetrasoRev) {
							diasRetrasoRev = diasRetrasoR;
						}
					}
				}
			}
		}

		if(diasRetrasoLibro == 0 && diasRetrasoArt == 0 && diasRetrasoRev == 0) {
			publiMasMorosa = "No hay retrasos en las publicaciones";
		}
		else if(diasRetrasoLibro >= diasRetrasoArt && diasRetrasoLibro >= diasRetrasoRev) {
			//mayorRetrasoDias = diasRetrasoLibro;
			publiMasMorosa = "Libro";
		}
		else if(diasRetrasoArt >= diasRetrasoLibro && diasRetrasoArt >= diasRetrasoRev) {
			//mayorRetrasoDias = diasRetrasoArt;
			publiMasMorosa = "Artículo";
		}
		else{
			//mayorRetrasoDias = diasRetrasoRev;
			publiMasMorosa = "Revista";
		}

		return publiMasMorosa;
	}
	public void eliminarCliente(Cliente selected) {
		selected.setActivo(false);
		for(Prestamo prest : selected.getMisPrestamos()) {
			prest.setIsActivo(false);
		}		
	}

	public Libro buscarLibroById(int idLibro) {
		for(Publicacion publi : misPublicaciones) {
			if(publi.getId() == idLibro) {
				return (Libro)publi;
			}
		}

		return null;
	}

	public Articulo buscarArticuloById(int idArticulo) {
		for(Publicacion publi : misPublicaciones) {
			if(publi.getId() == idArticulo) {
				return (Articulo)publi;
			}
		}
		return null;
	}

	public Revista buscarRevistaById(int idRevista) {
		for(Publicacion publi : misPublicaciones) {
			if(publi.getId() == idRevista) {
				return (Revista)publi;
			}
		}
		return null;
	}
	public boolean eliminarPrestamo(Prestamo selected) {
		boolean eliminar = true;
		for(Prestamo prest : misPrestamos) {
			if(prest.getIdPrestamo() == selected.getIdPrestamo()) {
				if(prest.isActivo()) {
					prest.setIsActivo(false);
				}
				else {
					eliminar = false;
				}
			}
		}
		return eliminar;
	}
	public boolean eliminarArticulo(Articulo selected) {
		boolean eliminar = true;
		for(Prestamo prest : misPrestamos) {
			if(prest.getPublicacion().getId() == selected.getId()) {
				eliminar = false;
			}
			else {
				misPublicaciones.remove(selected);
				eliminar = true;
			}
		}
		return eliminar;
	}
	public boolean eliminarRevista(Revista selected) {
		boolean eliminar = true;
		for(Prestamo prest : misPrestamos) {
			if(prest.getPublicacion().getId() == selected.getId()) {
				eliminar = false;
			}
			else {
				misPublicaciones.remove(selected);
				eliminar = true;
			}
		}
		return eliminar;
	}
	public boolean eliminarLibro(Libro selected) {
		boolean eliminar = true;
		for(Prestamo prest : misPrestamos) {
			if(prest.getPublicacion().getId() == selected.getId()) {
				eliminar = false;
			}
			else {
				misPublicaciones.remove(selected);
				eliminar = true;
			}
		}
		return eliminar;
	}
	public Prestamo buscarPrestamoById(int idPrestamo) {
		Prestamo p = null;
		for(Prestamo prest : misPrestamos) {
			if(prest.getIdPrestamo() == idPrestamo) {
				p = prest;
			}
		}
		return p;
	}

	public int buscarIndexClienteById(int id) {
		int aux = -1;
		boolean encontrado = false;
		int i = 0;
		while(!encontrado && i < misClientes.size()) {
			if(misClientes.get(i).getId() == id) {
				encontrado = true;
				aux = i;
			}
			i++;
		}
		return aux;
	}

	public void actualizarCliente(Cliente miCliente) {
		// TODO Auto-generated method stub
		int index = buscarIndexClienteById(miCliente.getId());
		if(index != -1) {
			misClientes.set(index, miCliente);
		}
	}
	public boolean eliminarPublicacion(Publicacion selected) {
		// TODO Auto-generated method stub
		boolean eliminar = true;
		for(Publicacion publi : misPublicaciones) {
			if(publi.getId() == selected.getId()) {
				if(!publi.isEstadoDisponible()) {
					misPublicaciones.remove(selected);
				}
				else {
					eliminar = false;
				}
			}
		}
		return eliminar;
	}

	private int buscarIndexPublicacionById(int id) {
		int aux = -1;
		boolean encontrado = false;
		int i = 0;
		while(!encontrado && i < misPublicaciones.size()) {
			if(misPublicaciones.get(i).getId() == id) {
				encontrado = true;
				aux = i;
			}
			i++;
		}
		return aux;
	}

	public void actualizarPublicacion(Publicacion miPubli) {
		// TODO Auto-generated method stub
		int index = buscarIndexPublicacionById(miPubli.getId());
		if(index == -1)
		{
			misPublicaciones.set(index, miPubli);
		}
	}


}
