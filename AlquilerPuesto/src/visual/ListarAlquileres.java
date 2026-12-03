package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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

import logico.Alquiler;
import logico.Puerto;

public class ListarAlquileres extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private DefaultTableModel model;
	private Object[] row;
	private Alquiler selected = null;
	private JButton btnEliminar;
	private JButton btnModificar;

	public ListarAlquileres() {
		setTitle("Listado de Alquileres Activos");
		setBounds(100, 100, 750, 480); 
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
					selected = Puerto.getInstance().getAlquiler(index);
				} else {
					btnEliminar.setEnabled(false);
					btnModificar.setEnabled(false);
					selected = null;
				}
			}
		});
		
		model = new DefaultTableModel();
		String[] headers = {"Cliente", "Cédula", "Barco", "Días", "Posición", "Monto Total"};
		model.setColumnIdentifiers(headers);
		table.setModel(model);
		scrollPane.setViewportView(table);
		
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
	
		btnModificar = new JButton("Modificar");
		btnModificar.setEnabled(false);
		btnModificar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnModificar.setBackground(new Color(52, 152, 219)); // AZUL
		btnModificar.setForeground(Color.WHITE);
		btnModificar.setFocusPainted(false);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (selected != null) {
					RegAlquiler reg = new RegAlquiler(selected);
					reg.setModal(true);
					reg.setVisible(true);
					loadAlquileres();
					btnModificar.setEnabled(false);
					btnEliminar.setEnabled(false);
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
							"¿Desea eliminar el alquiler de: " + selected.getCliente().getNombre() + "?",
							"Confirmación", JOptionPane.YES_NO_OPTION);
					
					if(option == JOptionPane.YES_OPTION) {
						Puerto.getInstance().eliminarAlquiler(selected);
						loadAlquileres();
						btnEliminar.setEnabled(false);
						btnModificar.setEnabled(false);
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
		
		loadAlquileres();
	}

	private void loadAlquileres() {
		model.setRowCount(0);
		row = new Object[table.getColumnCount()];
		
		for (Alquiler aux : Puerto.getInstance().getListaAlquileres()) {
			row[0] = aux.getCliente().getNombre();
			row[1] = aux.getCliente().getCedula();
			row[2] = aux.getBarco().getMatricula();
			row[3] = aux.getNumeroDias();
			row[4] = aux.getPosicionAmarre();
			row[5] = String.format("$ %.2f", aux.calcularAlquiler());
			
			model.addRow(row);
		}
	}
}