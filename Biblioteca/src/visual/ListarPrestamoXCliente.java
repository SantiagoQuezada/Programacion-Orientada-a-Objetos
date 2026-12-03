package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logico.Articulo;
import logico.Biblioteca;
import logico.Cliente;
import logico.Libro;
import logico.Prestamo;
import logico.Publicacion;
import logico.Revista;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;

public class ListarPrestamoXCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private static JTable table;
	private static Object[] raw;
	private static DefaultTableModel model;
	private Prestamo selected = null;
	public static JButton btnProrrogar;
	public static JButton btnEliminar;
	private JComboBox<String> cbxTipoPubli;
	private static Cliente cli = null;
	private JButton btnDevolver;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ListarPrestamoXCliente dialog = new ListarPrestamoXCliente(cli);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ListarPrestamoXCliente(Cliente cli) {
		
		if(cli == null) {
			cli = new Cliente("No hay cliente", "No hay cliente", "No hay cliente");
			//cli = Biblioteca.getInstance().getMisClientes().get(0);
		}
		
		setTitle("Lista de Prestámos");
		setResizable(false);
		setBounds(100, 100, 1211, 572);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			JPanel panel = new JPanel();
			contentPanel.add(panel);
			panel.setLayout(null);
			{
				JScrollPane scrollPane = new JScrollPane();
				scrollPane.setBounds(0, 107, 1178, 385);
				panel.add(scrollPane);
				{
					table = new JTable();
					table.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseClicked(MouseEvent e) {
							int index = -1;
							index = table.getSelectedRow();
							if(index != -1) {
								selected = Biblioteca.getInstance().buscarPrestamoById((int) table.getValueAt(index, 0));
								btnProrrogar.setEnabled(true);
								btnDevolver.setEnabled(true);
							}
						}
					});
					table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
					model = new DefaultTableModel();
					String headers[] = {"ID", "Estado", "Fecha de Solicitud","Días del prestámo", "Fecha de Devolución", "Publicación", "Costo Total del Alquiler", "Prorroga"};
					model.setColumnIdentifiers(headers);
					table.setModel(model);
					scrollPane.setViewportView(table);
				}
			}

			cbxTipoPubli = new JComboBox<>();
			cbxTipoPubli.addItem("Todo");
			cbxTipoPubli.addItem("Libro");
			cbxTipoPubli.addItem("Artículo");
			cbxTipoPubli.addItem("Revista");

			cbxTipoPubli.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					String seleccion = (String) cbxTipoPubli.getSelectedItem();
					filtrarPorTipo(seleccion);
				}
			});

			cbxTipoPubli.setBounds(1003, 19, 175, 29);
			panel.add(cbxTipoPubli);
			
			JLabel lblNewLabel = new JLabel("Listado de Prestamos del Cliente: " + cli.getNombre() + cli.getId());
			lblNewLabel.setBounds(33, 22, 281, 23);
			panel.add(lblNewLabel);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnProrrogar = new JButton("Prorrogar");
				btnProrrogar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(selected != null) {
							if(selected.isActivo() && selected.isProrroga() == false) {
								int option = JOptionPane.showConfirmDialog(null, 
										"¿Desea realmente prrogar el prestámo con ID: " + selected.getIdPrestamo() + "?", 
										"Confirmación",
										JOptionPane.WARNING_MESSAGE);
								if(option == JOptionPane.YES_OPTION) {
									ProrrogarPrestamo prorrogaPrest = new ProrrogarPrestamo(selected);
									prorrogaPrest.setModal(true);
									prorrogaPrest.setVisible(true);

									String filtroActual = (String) cbxTipoPubli.getSelectedItem();
									filtrarPorTipo(filtroActual);
									btnProrrogar.setEnabled(false);
								}
							}
							else {
								JOptionPane.showMessageDialog(null, 
										"No se puede prorrogar este préstamo porque ya está prorrogado", 
										"Advertencia", 
										JOptionPane.WARNING_MESSAGE);
							}
						}
					}
				});
				{
					btnDevolver = new JButton("Devolver");
					btnDevolver.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							//LocalDate fechaEntregaReal = LocalDate.now();
							selected.getCliente().devolverPublicacionByIdYDiasPrueba(selected.getPublicacion().getId(), 5);
							if(selected.getRecargoXretraso() > 0) {
								JOptionPane.showMessageDialog(null, 
										"El cliente se ha pasado de la fecha de devolución acordada por " + selected.getDiasRetrasados() + " días. Deberá pagar: " + selected.getRecargoXretraso() + " extra"
												,"Advertencia", 
												JOptionPane.WARNING_MESSAGE);
							}
							Biblioteca.getInstance().eliminarPrestamo(selected);
							loadPrestamosXCliente();
							btnDevolver.setEnabled(false);
							btnProrrogar.setEnabled(false);
						}
					});
					btnDevolver.setEnabled(false);
					btnDevolver.setActionCommand("OK");
					buttonPane.add(btnDevolver);
				}
				btnProrrogar.setEnabled(false);
				btnProrrogar.setActionCommand("OK");
				buttonPane.add(btnProrrogar);
				getRootPane().setDefaultButton(btnProrrogar);
			}
			{
				JButton btnCancelar = new JButton("Cancelar");
				btnCancelar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				btnCancelar.setActionCommand("Cancel");
				buttonPane.add(btnCancelar);
			}
		}

		filtrarPorTipo("Todo");
	}


	private void filtrarPorTipo(String tipo) {
		model.setRowCount(0);
		raw = new Object[table.getColumnCount()];

		for (Prestamo temp : Biblioteca.getInstance().getMisPrestamos()) {
			boolean mostrar = false;
			String tipoPublicacion = "";

			if(tipo.equals("Todo")) {
				mostrar = true;
			} else if(tipo.equals("Libro") && temp.getPublicacion() instanceof Libro) {
				mostrar = true;
			} else if(tipo.equals("Artículo") && temp.getPublicacion() instanceof Articulo) {
				mostrar = true;
			} else if(tipo.equals("Revista") && temp.getPublicacion() instanceof Revista) {
				mostrar = true;
			}

			if(mostrar && temp.isActivo()) {
				raw[0] = temp.getIdPrestamo();
				if(temp.isActivo()) {
					raw[1] = "Activo";
				}else{
					raw[1] = "Inactivo";
				}
				raw[2] = temp.getFechaSolicitud();
				int dias = (int) ChronoUnit.DAYS.between(temp.getFechaSolicitud(), temp.getFechaDevolucion());
				raw[3] = dias;
				raw[4] = temp.getFechaDevolucion();

				if(temp.getPublicacion() instanceof Libro) {
					tipoPublicacion = "Libro";
				} else if(temp.getPublicacion() instanceof Articulo) {
					tipoPublicacion = "Artículo";
				} else if(temp.getPublicacion() instanceof Revista) {
					tipoPublicacion = "Revista";
				}

				raw[5] = tipoPublicacion;
				raw[6] = temp.getCostoTotalAlquiler();
				if(temp.isProrroga() == false) {
					raw[7] = "No";
				}else {
					raw[7] = "Si";
				}

				model.addRow(raw);
			}
		}
	}

	public void loadPublicaciones() {
		String filtroActual = (String) cbxTipoPubli.getSelectedItem();
		filtrarPorTipo(filtroActual);
	}

		//String headers[] = {"ID", "Fecha de Solicitud","Días del prestámo", "Fecha de Devolución", "Publicación", "Costo Total del Alquiler", "Prorroga"};
		public static void loadPrestamosXCliente() {
			model.setRowCount(0);
			raw = new Object[table.getColumnCount()];
			for (Prestamo temp : Biblioteca.getInstance().getMisPrestamos()) {
				if(temp.isActivo()) {
					raw[0] = temp.getIdPrestamo();
					raw[1] = temp.getFechaSolicitud();
					int dias = (int) ChronoUnit.DAYS.between(temp.getFechaSolicitud(), temp.getFechaDevolucion());
					raw[2] = dias;
					raw[3] = temp.getFechaDevolucion();
					raw[4] = temp.getPublicacion().getTitulo();
					raw[5] = temp.getCostoTotalAlquiler();
					if(temp.isProrroga()) {
						raw[6] = "Si";
					}else {
						raw[6] = "No";
					}
					
					model.addRow(raw);
				}
			}
		}
	
	public void setCliente(Cliente c) {
		this.cli = c;
	}
	
	
}