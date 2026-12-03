package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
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
import logico.Prestamo;

public class ListPrestamos extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTable table;
	private DefaultTableModel model;
	private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	public ListPrestamos() {
		setTitle("Historial de Préstamos");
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
		TitledBorder titledBorder = new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Registros de Préstamos", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102));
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
		
		model = new DefaultTableModel(new String[]{"Cliente", "Publicación", "Fecha Inicio", "Fecha Límite", "Costo Base", "Estado"}, 0) {
			@Override
			public boolean isCellEditable(int row, int column) { return false; }
		};
		table.setModel(model);
		scrollPane.setViewportView(table);
		
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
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
		ArrayList<Prestamo> prestamos = Biblioteca.getInstance().getMisPrestaamos();
		
		for (Prestamo p : prestamos) {
			String estadoStr = p.isEstado() ? "Activo (No Devuelto)" : "Devuelto";
			
			String fFin = "N/A";
			if(p.getFin() != null) {
				fFin = sdf.format(p.getFin());
			}
			
			model.addRow(new Object[]{
				p.getCliente().getNombre(), 
				p.getPublicacion().getTitulo(), 
				"Fecha de Creación", 
				fFin, 
				"$" + p.getPrecioTotal(), 
				estadoStr
			});
		}
	}
}