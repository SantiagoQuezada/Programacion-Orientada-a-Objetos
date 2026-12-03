package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import logico.Biblioteca;
import logico.Cliente;

public class ListClientes extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private DefaultTableModel model;
	private Object[] row;
	private Cliente selected = null;
	private JButton btnEliminar;
	private JButton btnModificar;
	private JButton btnLeer;
	private JButton btnVerPrestamos; 

	public ListClientes() {
		setTitle("Listado de Clientes Activos");
		setBounds(100, 100, 800, 480); 
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		TitledBorder titledBorder = new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Registros Actuales", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102));
		titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
		panel.setBorder(titledBorder);
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.getViewport().setBackground(Color.WHITE);
		panel.add(scrollPane, BorderLayout.CENTER);
		
		
		table = new JTable();
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		table.setRowHeight(30); 
		table.setGridColor(new Color(230, 230, 230)); 
		table.setShowVerticalLines(false); 
		table.setSelectionBackground(new Color(232, 242, 254)); 
		table.setSelectionForeground(Color.BLACK);
		
		JTableHeader header = table.getTableHeader();
		header.setFont(new Font("Segoe UI", Font.BOLD, 13));
		header.setBackground(new Color(0, 51, 102)); 
		header.setForeground(Color.WHITE); 
		header.setOpaque(true);
		
	
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index = table.getSelectedRow();
				if(index != -1) {
					btnEliminar.setEnabled(true);
					btnModificar.setEnabled(true);
					btnLeer.setEnabled(true);
					btnVerPrestamos.setEnabled(true); 
					
					
					String idSeleccionado = model.getValueAt(index, 0).toString();
					selected = Biblioteca.getInstance().findCliente(idSeleccionado);
				} else {
					btnEliminar.setEnabled(false);
					btnModificar.setEnabled(false);
					btnLeer.setEnabled(false);
					btnVerPrestamos.setEnabled(false); 
					selected = null;
				}
			}
		});
		
		model = new DefaultTableModel() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		String[] headers = {"ID Interno", "Cédula", "Nombre", "Dirección", "Préstamos Activos"};
		model.setColumnIdentifiers(headers);
		table.setModel(model);
		scrollPane.setViewportView(table);
		
		
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		
		btnVerPrestamos = new JButton("Ver Préstamos");
		btnVerPrestamos.setEnabled(false);
		btnVerPrestamos.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnVerPrestamos.setBackground(new Color(46, 204, 113)); 
		btnVerPrestamos.setForeground(Color.WHITE);
		btnVerPrestamos.setFocusPainted(false);
		btnVerPrestamos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selected != null) {
			
					ListPrestamosCliente lpc = new ListPrestamosCliente(selected.getCedula());
					lpc.setModal(true);
					lpc.setVisible(true);
				}
			}
		});
		buttonPane.add(btnVerPrestamos);
		
		btnLeer = new JButton("Leer Detalle");
		btnLeer.setEnabled(false);
		btnLeer.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnLeer.setBackground(new Color(155, 89, 182)); 
		btnLeer.setForeground(Color.WHITE);
		btnLeer.setFocusPainted(false);
		btnLeer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(selected != null) {
					String detalle = "--- DATOS DEL CLIENTE ---\n\n"
							+ "ID Interno: " + selected.getId() + "\n"
							+ "Cédula: " + selected.getCedula() + "\n"
							+ "Nombre: " + selected.getNombre() + "\n"
							+ "Dirección: " + selected.getDireccion() + "\n"
							+ "Préstamos Activos: " + selected.getCantPrestamosActivos();
					JOptionPane.showMessageDialog(null, detalle, "Leer Cliente", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		buttonPane.add(btnLeer);
		
		
		btnModificar = new JButton("Modificar");
		btnModificar.setEnabled(false);
		btnModificar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnModificar.setBackground(new Color(52, 152, 219)); 
		btnModificar.setForeground(Color.WHITE);
		btnModificar.setFocusPainted(false);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selected != null) {
				
					RegCliente reg = new RegCliente(selected);
					reg.setModal(true);
					reg.setVisible(true);
					
					loadClients();
					btnModificar.setEnabled(false);
					btnEliminar.setEnabled(false);
					btnLeer.setEnabled(false);
					btnVerPrestamos.setEnabled(false);
				}
			}
		});
		buttonPane.add(btnModificar);
		
	
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setEnabled(false);
		btnEliminar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnEliminar.setBackground(new Color(231, 76, 60)); 
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFocusPainted(false);
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(selected != null) {
					int option = JOptionPane.showConfirmDialog(null, 
							"¿Desea eliminar lógicamente al cliente: " + selected.getNombre() + "?",
							"Confirmación", JOptionPane.YES_NO_OPTION);
					
					if(option == JOptionPane.YES_OPTION) {
						Biblioteca.getInstance().eliminarCliente(selected.getId());
						loadClients();
						btnEliminar.setEnabled(false);
						btnModificar.setEnabled(false);
						btnLeer.setEnabled(false);
						btnVerPrestamos.setEnabled(false);
						selected = null;
					}
				}
			}
		});
		buttonPane.add(btnEliminar);
		
	
		JButton btnCancelar = new JButton("Cerrar");
		btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCancelar.setBackground(new Color(52, 73, 94)); 
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFocusPainted(false);
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		buttonPane.add(btnCancelar);
		
		loadClients();
	}

	private void loadClients() {
		model.setRowCount(0);
		row = new Object[table.getColumnCount()];
		
		ArrayList<Cliente> clientes = Biblioteca.getInstance().getClientesActivos();
		
		for (Cliente c : clientes) {
			row[0] = c.getId();
			row[1] = c.getCedula();
			row[2] = c.getNombre();
			row[3] = c.getDireccion();
			row[4] = c.getCantPrestamosActivos();
			model.addRow(row);
		}
	}
}