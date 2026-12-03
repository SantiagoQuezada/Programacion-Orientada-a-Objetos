package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import logico.Biblioteca;
import logico.Cliente;
import logico.Prestamo;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.temporal.ChronoUnit;

public class ListarPrestamos extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private static JTable table;
	private static Object[] raw;
	private static DefaultTableModel model;
	private Prestamo selected = null;
	private static JButton btnEliminar;
	private JButton btnProrrogar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ListarPrestamos dialog = new ListarPrestamos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ListarPrestamos() {
		setTitle("Listado de Prestámos");
		setResizable(false);
		setBounds(100, 100, 1515, 635);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			JPanel panel = new JPanel();
			panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			contentPanel.add(panel, BorderLayout.CENTER);
			panel.setLayout(new BorderLayout(0, 0));
			{
				JScrollPane scrollPane = new JScrollPane();
				panel.add(scrollPane, BorderLayout.CENTER);
				{
					table = new JTable();
					table.addMouseListener(new MouseAdapter() {
						@Override
						public void mouseClicked(MouseEvent e) {
							int index = -1;
							index = table.getSelectedRow();
							if(index != -1) {
								selected = Biblioteca.getInstance().buscarPrestamoById((int) table.getValueAt(index, 0));
								btnEliminar.setEnabled(true);
								btnProrrogar.setEnabled(true);
							}
						}
					});
					table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
					model = new DefaultTableModel();
					String headers[] = {"ID", "Estado", "Fecha de Solicitud", "Días del Prestámo", "Fecha de Devolución", "Fecha Real de Entrega", "Cliente", "Publicación", "Costo Total de Alquiler", "Prorroga"};
					model.setColumnIdentifiers(headers);
					table.setModel(model);
					scrollPane.setViewportView(table);
				}
			}
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnEliminar = new JButton("Eliminar");
				btnEliminar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(selected != null) {
							if(selected.getCliente() != null && !selected.isActivo()) {
								int option = JOptionPane.showConfirmDialog(null, "Desea realmente devolver el prestamo con Identificador: " + selected.getIdPrestamo(), "Confirmación", JOptionPane.WARNING_MESSAGE);
								if(option == JOptionPane.OK_OPTION) {
									Biblioteca.getInstance().eliminarPrestamo(selected);
									loadPrestamos();
									btnProrrogar.setEnabled(false);
									btnEliminar.setEnabled(false);
								}
							}
							else {
								JOptionPane.showConfirmDialog(null, "No se puede devolver este prestámo");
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
				{
					btnProrrogar = new JButton("Prorrogar");
					btnProrrogar.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							if(selected.isActivo() && !selected.isActivo()) {
								ProrrogarPrestamo prorrogaPrest = new ProrrogarPrestamo(selected);
								prorrogaPrest.setModal(true);
								prorrogaPrest.setVisible(true);
								
								loadPrestamos();
						        btnProrrogar.setEnabled(false);
							}	
						}
					});
					btnProrrogar.setEnabled(false);
					btnProrrogar.setActionCommand("OK");
					buttonPane.add(btnProrrogar);
				}
				btnCancelar.setActionCommand("Cancel");
				buttonPane.add(btnCancelar);
			}
		}
		loadPrestamos();
	}

	public void loadPrestamos() {
		model.setRowCount(0);
		raw = new Object[table.getColumnCount()];
		for (Prestamo temp : Biblioteca.getInstance().getMisPrestamos()) {
			if(temp.isActivo()) {
				raw[0] = temp.getIdPrestamo();
				if(temp.isActivo()) {
					raw[1] = "Activo";
				}
				else{
					raw[1] = "Inactivo";
				}
				raw[2] = temp.getFechaSolicitud();
				int dias = (int) ChronoUnit.DAYS.between(temp.getFechaSolicitud(), temp.getFechaDevolucion());
				raw[3] = dias;
				raw[4] = temp.getFechaDevolucion();
				raw[5] = temp.getFechaRealDeEntrega();
				raw[6] = temp.getCliente().getNombre();
				raw[7] = temp.getPublicacion().getTitulo();
				raw[8] = temp.getCostoTotalAlquiler();
				if(temp.isProrroga()) {
					raw[9] = "Si";
				}else {
					raw[9] = "No";
				}
				
				model.addRow(raw);
			}
		}
	}


}
