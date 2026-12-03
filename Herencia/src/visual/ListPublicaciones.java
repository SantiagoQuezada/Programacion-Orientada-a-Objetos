package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

import logico.Articulo;
import logico.Biblioteca;
import logico.Libro;
import logico.Publicacion;
import logico.Revista;

public class ListPublicaciones extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private DefaultTableModel model;
	private JButton btnEliminar; 

	public ListPublicaciones() {
		setTitle("Listado de Publicaciones");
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
		
		model = new DefaultTableModel(new String[]{"ID", "Título", "Materia", "Tipo", "Ejemplares", "Estado"}, 0) {
			@Override
			public boolean isCellEditable(int row, int column) { return false; }
		};
		table.setModel(model);
		
	
		table.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseClicked(java.awt.event.MouseEvent e) {
				if (table.getSelectedRow() != -1) {
					btnEliminar.setEnabled(true);
				} else {
					btnEliminar.setEnabled(false);
				}
			}
		});
		
		scrollPane.setViewportView(table);
		
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setEnabled(false);
		btnEliminar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnEliminar.setBackground(new Color(231, 76, 60)); 
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setFocusPainted(false);
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int row = table.getSelectedRow();
				if (row != -1) {
					String id = model.getValueAt(row, 0).toString();
					int confirm = JOptionPane.showConfirmDialog(null, "¿Desea eliminar permanentemente esta publicación?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
					
					if (confirm == JOptionPane.YES_OPTION) {
						boolean borrado = Biblioteca.getInstance().eliminarPublicacion(id);
						if (borrado) {
							JOptionPane.showMessageDialog(null, "Publicación eliminada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
							cargarDatos();
							btnEliminar.setEnabled(false);
						} else {
							JOptionPane.showMessageDialog(null, "No se puede eliminar la publicación. Es posible que esté alquilada o agotada actualmente.", "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			}
		});
		buttonPane.add(btnEliminar);
		
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCerrar.setBackground(new Color(52, 73, 94)); 
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFocusPainted(false);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		buttonPane.add(btnCerrar);
		
		cargarDatos();
	}
	
	private void cargarDatos() {
		model.setRowCount(0);
		ArrayList<Publicacion> pubs = Biblioteca.getInstance().getMisPublicaciones();
		
		for (Publicacion p : pubs) {
			String tipo = "";
			if (p instanceof Libro) tipo = "Libro";
			else if (p instanceof Revista) tipo = "Revista";
			else if (p instanceof Articulo) tipo = "Artículo";
			
			String estadoStr = p.isEstado() ? "Agotado / Prestado" : "Disponible";
			
			model.addRow(new Object[]{
				p.getId(), p.getTitulo(), p.getMateria(), tipo, p.getEjemplares(), estadoStr
			});
		}
	}
}