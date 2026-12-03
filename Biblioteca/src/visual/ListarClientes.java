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

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ListarClientes extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private static JTable table;
	private static Object[] raw;
	private static DefaultTableModel model;
	private Cliente selected = null;
	public static JButton btnActualizar;
	public static JButton btnEliminar;
	public static JButton btnVerPrestamos;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ListarClientes dialog = new ListarClientes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ListarClientes() {
		setTitle("Listado de Clientes");
		setResizable(false);
		setBounds(100, 100, 993, 635);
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
								selected = Biblioteca.getInstance().buscarClienteById((int) table.getValueAt(index, 0));
								btnActualizar.setEnabled(true);
								btnEliminar.setEnabled(true);
								btnVerPrestamos.setEnabled(true);
							}
						}
					});
					table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
					model = new DefaultTableModel();
					String headers[] = {"Identificador", "Cédula", "Nombre", "Dirección"};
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
				btnActualizar = new JButton("Actualizar");
				btnActualizar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(selected != null)
						{
							RegistrarCliente update = new RegistrarCliente(selected);
							update.setModal(true);
							update.setVisible(true);
						}
					}
				});
				{
					btnEliminar = new JButton("Eliminar");
					btnEliminar.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							if(selected != null) {
								int option = JOptionPane.showConfirmDialog(null, "Desea realmente eliminar al cliente con Identificador: " + selected.getId(), "Confirmación", JOptionPane.WARNING_MESSAGE);
								if(option == JOptionPane.OK_OPTION) {
									Biblioteca.getInstance().eliminarCliente(selected);
									loadClientes();
									btnActualizar.setEnabled(false);
									btnEliminar.setEnabled(false);
								}
							}
							else {
								int option = JOptionPane.showConfirmDialog(null, "No está entrando en eliminar");
							}
						}
					});
					{
						btnVerPrestamos = new JButton("Ver Pr\u00E9stamos");
						btnVerPrestamos.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								ListarPrestamoXCliente listPresCli = new ListarPrestamoXCliente(selected);
								listPresCli.setModal(true);
								listPresCli.setVisible(true);
							}
						});
						btnVerPrestamos.setEnabled(false);
						btnVerPrestamos.setActionCommand("OK");
						buttonPane.add(btnVerPrestamos);
					}
					btnEliminar.setEnabled(false);
					btnEliminar.setActionCommand("OK");
					buttonPane.add(btnEliminar);
					getRootPane().setDefaultButton(btnEliminar);
				}
				btnActualizar.setEnabled(false);
				btnActualizar.setActionCommand("OK");
				buttonPane.add(btnActualizar);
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
		loadClientes();
	}

	public static void loadClientes() {
		model.setRowCount(0);
		raw = new Object[table.getColumnCount()];
		for (Cliente temp : Biblioteca.getInstance().getMisClientes()) {
			if(temp.isActivo()) {
				raw[0] = temp.getId();
				raw[1] = temp.getNumIdentidad();
				raw[2] = temp.getNombre();
				raw[3] = temp.getDireccion();
				model.addRow(raw);
			}
		}
	}

	
}
