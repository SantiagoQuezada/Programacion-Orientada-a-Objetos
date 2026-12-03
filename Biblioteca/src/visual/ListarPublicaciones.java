package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logico.Articulo;
import logico.Biblioteca;
import logico.Libro;
import logico.Prestamo;
import logico.Publicacion;
import logico.Revista;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;

public class ListarPublicaciones extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private static JTable table;
	private static Object[] raw;
	private static DefaultTableModel model;
	private Publicacion selected = null;
	public static JButton btnEliminar;
	private JComboBox<String> cbxTipoPubli;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ListarPublicaciones dialog = new ListarPublicaciones();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ListarPublicaciones() {
		setTitle("Listado de Publicaciones");
		setResizable(false);
		setBounds(100, 100, 937, 572);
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
				scrollPane.setBounds(0, 107, 921, 385);
				panel.add(scrollPane);
				{
					table = new JTable();
					table.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseClicked(MouseEvent e) {
							int index = -1;
							index = table.getSelectedRow();
							if(index != -1) {
								selected = Biblioteca.getInstance().buscarPublicacionById((int) table.getValueAt(index, 0));
								btnEliminar.setEnabled(true);
							}
						}
					});
					table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
					model = new DefaultTableModel();
					String headers[] = {"ID", "Estado","Título", "CantEjemplares", "Materia", "Tipo", "Costo Diario"};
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

			cbxTipoPubli.setBounds(729, 19, 175, 29);
			panel.add(cbxTipoPubli);

			JLabel lblNewLabel = new JLabel("Lista de Publicaciones");
			lblNewLabel.setBounds(33, 22, 281, 23);
			panel.add(lblNewLabel);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnEliminar = new JButton("Eliminar");
				btnEliminar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(selected != null) {
							if(!selected.isEstadoDisponible()) {
								int option = JOptionPane.showConfirmDialog(null, 
										"¿Desea realmente eliminar la publicación con ID: " + selected.getId() + "?", 
										"Confirmación",
										JOptionPane.WARNING_MESSAGE);
								if(option == JOptionPane.YES_OPTION) {
									Biblioteca.getInstance().eliminarPublicacion(selected);

									String filtroActual = (String) cbxTipoPubli.getSelectedItem();
									filtrarPorTipo(filtroActual);
									btnEliminar.setEnabled(false);
								}
							}
							else {
								JOptionPane.showMessageDialog(null, 
										"No se puede eliminar esta publicación porque está disponible", 
										"Advertencia", 
										JOptionPane.WARNING_MESSAGE);
							}
						}
					}
				});
				btnEliminar.setEnabled(false);
				btnEliminar.setActionCommand("OK");
				buttonPane.add(btnEliminar);
				getRootPane().setDefaultButton(btnEliminar);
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

		for (Publicacion temp : Biblioteca.getInstance().getMisPublicaciones()) {
			boolean mostrar = false;
			String tipoPublicacion = "";

			if(tipo.equals("Todo")) {
				mostrar = true;
			} else if(tipo.equals("Libro") && temp instanceof Libro) {
				mostrar = true;
			} else if(tipo.equals("Artículo") && temp instanceof Articulo) {
				mostrar = true;
			} else if(tipo.equals("Revista") && temp instanceof Revista) {
				mostrar = true;
			}

			if(mostrar && temp.isEstadoDisponible()) {
				raw[0] = temp.getId();
				if(temp.isEstadoDisponible()) {
					raw[1] = "Activo";
				}else{
					raw[1] = "Inactivo";
				}
				raw[2] = temp.getTitulo();
				raw[3] = temp.getCantEjemplares();
				raw[4] = temp.getMateria();

				if(temp instanceof Libro) {
					tipoPublicacion = "Libro";
				} else if(temp instanceof Articulo) {
					tipoPublicacion = "Artículo";
				} else if(temp instanceof Revista) {
					tipoPublicacion = "Revista";
				}

				raw[5] = tipoPublicacion;
				raw[6] = temp.getCostoDiario();

				model.addRow(raw);
			}
		}
	}

	public void loadPublicaciones() {
		String filtroActual = (String) cbxTipoPubli.getSelectedItem();
		filtrarPorTipo(filtroActual);
	}

	public void loadPublis(Publicacion publi) {
		model.setRowCount(0);
		raw = new Object[table.getColumnCount()];
		for(Publicacion temp : Biblioteca.getInstance().getMisPublicaciones()) {
			if(temp instanceof Libro) {
				Libro libro = Biblioteca.getInstance().buscarLibroById(temp.getId());
				raw[0] = libro.getId();
				if(temp.isEstadoDisponible()) {
					raw[1] = "Activo";
				}else{
					raw[1] = "Inactivo";
				}
				raw[2] = libro.getTitulo();
				raw[3] = libro.getCantEjemplares();
				raw[4] = libro.getMateria();
				raw[5] = "Libro";
				raw[6] = libro.getCostoDiario();

				model.addRow(raw);
			}
			if(temp instanceof Articulo) {
				Articulo articulo = Biblioteca.getInstance().buscarArticuloById(temp.getId());
				raw[0] = articulo.getId();
				if(temp.isEstadoDisponible()) {
					raw[1] = "Activo";
				}else{
					raw[1] = "Inactivo";
				}
				raw[2] = articulo.getTitulo();
				raw[3] = articulo.getCantEjemplares();
				raw[4] = articulo.getMateria();
				raw[5] = "Libro";
				raw[6] = articulo.getCostoDiario();

				model.addRow(raw);
			}
			if(temp instanceof Revista) {
				Revista revista = Biblioteca.getInstance().buscarRevistaById(temp.getId());
				raw[0] = revista.getId();
				raw[2] = revista.getTitulo();
				raw[3] = revista.getCantEjemplares();
				raw[4] = revista.getMateria();
				raw[5] = "Libro";
				raw[6] = revista.getCostoDiario();

				model.addRow(raw);
			}

		}
	}
	
	
}