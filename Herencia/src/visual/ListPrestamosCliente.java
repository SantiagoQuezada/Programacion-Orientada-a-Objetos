package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import java.time.format.DateTimeFormatter;

import logico.Articulo;
import logico.Biblioteca;
import logico.Cliente;
import logico.Libro;
import logico.Prestamo;
import logico.Revista;

public class ListPrestamosCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtCedula;
	private JLabel lblNombreCliente;
	private JComboBox<String> cbxFiltroTipo;
	private JTable table;
	private DefaultTableModel model;
	private JButton btnProrrogar;
	private JButton btnDevolver;
	
	private Cliente clienteActual = null;
	private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

	public ListPrestamosCliente() {
		setTitle("Gestión de Préstamos, Costos y Devoluciones");
		setBounds(100, 100, 1100, 500); 
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
	
		JPanel panelNorte = new JPanel();
		panelNorte.setBackground(Color.WHITE);
		panelNorte.setBorder(new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Búsqueda y Filtros", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102)));
		panelNorte.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
		contentPanel.add(panelNorte, BorderLayout.NORTH);
		
		JLabel lblCedula = new JLabel("Cédula Cliente:");
		lblCedula.setFont(new Font("Segoe UI", Font.BOLD, 13));
		panelNorte.add(lblCedula);
		
		txtCedula = new JTextField();
		txtCedula.setColumns(12);
		panelNorte.add(txtCedula);
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(new Color(52, 152, 219));
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.setFocusPainted(false);
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buscarCliente();
			}
		});
		panelNorte.add(btnBuscar);
		
		lblNombreCliente = new JLabel("| Cliente: [Todos]");
		lblNombreCliente.setFont(new Font("Segoe UI", Font.ITALIC, 13));
		lblNombreCliente.setForeground(new Color(100, 100, 100));
		panelNorte.add(lblNombreCliente);
		
		JLabel lblFiltro = new JLabel("     Filtrar por Tipo:");
		lblFiltro.setFont(new Font("Segoe UI", Font.BOLD, 13));
		panelNorte.add(lblFiltro);
		
		cbxFiltroTipo = new JComboBox<String>(new String[]{"Todos", "Libro", "Revista", "Artículo"});
		cbxFiltroTipo.setBackground(Color.WHITE);
		cbxFiltroTipo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarTabla();
			}
		});
		panelNorte.add(cbxFiltroTipo);


		JPanel panelCentro = new JPanel(new BorderLayout());
		panelCentro.setBackground(Color.WHITE);
		panelCentro.setBorder(new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Préstamos Registrados", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102)));
		contentPanel.add(panelCentro, BorderLayout.CENTER);
		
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
		
		model = new DefaultTableModel(new String[]{"ID Préstamo", "Cliente", "Publicación", "Fecha Inicio", "Fecha Límite", "¿Prorrogado?", "Estado", "Costo Base", "Mora", "TOTAL"}, 0) {
			@Override
			public boolean isCellEditable(int row, int column) { return false; }
		};
		table.setModel(model);
		
		table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
				Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
				
				String estado = table.getValueAt(row, 6).toString(); 
				String moraStr = table.getValueAt(row, 8).toString().replace("$", ""); 
				double mora = 0;
				try { mora = Double.parseDouble(moraStr); } catch (Exception e) {}

				if (estado.equals("ACTIVO") && mora > 0) {
					c.setBackground(isSelected ? new Color(255, 180, 180) : new Color(255, 230, 230)); // Fondo rojizo
					c.setForeground(new Color(192, 57, 43));
				} else {
					c.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);
					c.setForeground(isSelected ? table.getSelectionForeground() : Color.BLACK);
				}
				
				
				if (column >= 6) { setHorizontalAlignment(JLabel.RIGHT); } 
				else { setHorizontalAlignment(JLabel.LEFT); }
				
				return c;
			}
		});
		
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row = table.getSelectedRow();
				if(row != -1) {
					btnProrrogar.setEnabled(true);
					btnDevolver.setEnabled(true); 
				}
			}
		});
		
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.getViewport().setBackground(Color.WHITE);
		panelCentro.add(scrollPane, BorderLayout.CENTER);
		
		
		JPanel buttonPane = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPane.setBackground(new Color(245, 245, 250));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		btnDevolver = new JButton("Registrar Devolución");
		btnDevolver.setEnabled(false);
		btnDevolver.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnDevolver.setBackground(new Color(39, 174, 96)); 
		btnDevolver.setForeground(Color.WHITE);
		btnDevolver.setFocusPainted(false);
		btnDevolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				devolverPrestamo();
			}
		});
		buttonPane.add(btnDevolver);
		
		btnProrrogar = new JButton("Prorrogar (Agregar Días)");
		btnProrrogar.setEnabled(false);
		btnProrrogar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnProrrogar.setBackground(new Color(243, 156, 18)); 
		btnProrrogar.setForeground(Color.WHITE);
		btnProrrogar.setFocusPainted(false);
		btnProrrogar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				prorrogarPrestamo();
			}
		});
		buttonPane.add(btnProrrogar);
		
		JButton btnCerrar = new JButton("Cerrar Ventana");
		btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCerrar.setBackground(new Color(52, 73, 94)); 
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFocusPainted(false);
		btnCerrar.addActionListener(e -> dispose());
		buttonPane.add(btnCerrar);
		
		cargarTabla();
	}
	

	public ListPrestamosCliente(String cedula) {
		this(); 
		txtCedula.setText(cedula);
		buscarCliente(); 
	}
	
	private void buscarCliente() {
		String ced = txtCedula.getText().trim();
		if (ced.isEmpty()) {
			clienteActual = null;
			lblNombreCliente.setText("| Cliente: [Todos]");
			lblNombreCliente.setForeground(new Color(100, 100, 100));
			cargarTabla();
			return;
		}
		
		clienteActual = Biblioteca.getInstance().findClienteByCedula(ced);
		
		if (clienteActual != null) {
			lblNombreCliente.setText("| Cliente: " + clienteActual.getNombre());
			lblNombreCliente.setForeground(new Color(39, 174, 96)); 
			cargarTabla();
		} else {
			lblNombreCliente.setText("| Cliente: [No Encontrado]");
			lblNombreCliente.setForeground(Color.RED);
			model.setRowCount(0);
			btnProrrogar.setEnabled(false);
			btnDevolver.setEnabled(false);
			JOptionPane.showMessageDialog(this, "No se encontró ningún cliente con esa cédula.", "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void cargarTabla() {
		model.setRowCount(0);
		btnProrrogar.setEnabled(false);
		btnDevolver.setEnabled(false);
		
		String filtro = cbxFiltroTipo.getSelectedItem().toString(); 
		
		for (Prestamo p : Biblioteca.getInstance().getMisPrestaamos()) {
			
			if (clienteActual != null && !p.getCliente().getId().equals(clienteActual.getId())) {
				continue;
			}
			
			String tipoReal = "Desconocido";
			if(p.getPublicacion() instanceof Libro) tipoReal = "Libro";
			else if(p.getPublicacion() instanceof Revista) tipoReal = "Revista";
			else if(p.getPublicacion() instanceof Articulo) tipoReal = "Artículo";
			
			if (filtro.equals("Todos") || filtro.equals(tipoReal)) {
				
				String fechaInicioStr = p.getInicio() != null ? p.getInicio().format(dtf) : "N/A";
				String fechaFinStr = p.getFin() != null ? p.getFin().format(dtf) : "N/A";
				String prorrogadoStr = p.isProrroga() ? "SÍ" : "NO";
				String estadoStr = p.isEstado() ? "ACTIVO" : "Devuelto";
				
				double costoBase = p.getPrecioTotal();
				double mora = p.calcularMora();
				double total = costoBase + mora;
				
				model.addRow(new Object[]{
					p.getId(), 
					p.getCliente().getNombre(), 
					p.getPublicacion().getTitulo(), 
					fechaInicioStr,
					fechaFinStr, 
					prorrogadoStr, 
					estadoStr,
					"$" + String.format("%.2f", costoBase),
					"$" + String.format("%.2f", mora),
					"$" + String.format("%.2f", total)
				});
			}
		}
	}
	
	private void devolverPrestamo() {
		int row = table.getSelectedRow();
		if (row == -1) return;
		
		String idPrestamo = model.getValueAt(row, 0).toString();
		Prestamo prestamoSeleccionado = null;
		
		for (Prestamo p : Biblioteca.getInstance().getMisPrestaamos()) {
			if (p.getId().equalsIgnoreCase(idPrestamo)) {
				prestamoSeleccionado = p;
				break;
			}
		}
		
		if (prestamoSeleccionado == null) return;
		
		if (!prestamoSeleccionado.isEstado()) {
			JOptionPane.showMessageDialog(this, "Este préstamo ya ha sido devuelto en el sistema.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		
		double moraCalculada = prestamoSeleccionado.calcularMora();
		if (!prestamoSeleccionado.isProrroga() && moraCalculada > 0) {
			JOptionPane.showMessageDialog(this, "¡ATENCIÓN! Este préstamo ha excedido la fecha límite y no fue prorrogado.\n\nSe aplicará un cargo por mora (retraso) de: $" + String.format("%.2f", moraCalculada), "Alerta de Retraso", JOptionPane.WARNING_MESSAGE);
		}
		
		int confirm = JOptionPane.showConfirmDialog(this, "¿Confirma que el cliente ha devuelto esta publicación?", "Confirmar Devolución", JOptionPane.YES_NO_OPTION);
		
		if (confirm == JOptionPane.YES_OPTION) {
			double pagoTotal = Biblioteca.getInstance().devolverDocumento(prestamoSeleccionado.getPublicacion().getId(), prestamoSeleccionado.getCliente().getId());
			
			JOptionPane.showMessageDialog(this, "¡Devolución exitosa!\n\nSe liberó la publicación y el estado del préstamo es inactivo.\nTotal a cobrar (Costo + Mora): $" + pagoTotal, "Transacción Completada", JOptionPane.INFORMATION_MESSAGE);
			cargarTabla();
		}
	}
	
	private void prorrogarPrestamo() {
		int row = table.getSelectedRow();
		if (row == -1) return;
		
		String idPrestamo = model.getValueAt(row, 0).toString();
		Prestamo prestamoSeleccionado = null;
		
		for (Prestamo p : Biblioteca.getInstance().getMisPrestaamos()) {
			if (p.getId().equalsIgnoreCase(idPrestamo)) {
				prestamoSeleccionado = p;
				break;
			}
		}
		
		if (prestamoSeleccionado == null) return;
		
		if (!prestamoSeleccionado.isEstado()) {
			JOptionPane.showMessageDialog(this, "No se puede prorrogar un préstamo que ya fue devuelto.", "Operación Denegada", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		if (prestamoSeleccionado.isProrroga()) {
			JOptionPane.showMessageDialog(this, "Este préstamo ya ha sido prorrogado anteriormente. Solo se permite una prórroga por alquiler.", "Operación Denegada", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		String mensaje = "La tarifa del sistema es de $100.0 adicionales por cada día extra.\n\n¿Cuántos días desea prorrogar el préstamo?";
		String input = JOptionPane.showInputDialog(this, mensaje, "Prorrogar Alquiler", JOptionPane.QUESTION_MESSAGE);
		
		if (input != null && !input.trim().isEmpty()) {
			try {
				int diasExtra = Integer.parseInt(input.trim());
				if (diasExtra <= 0) throw new Exception();
				
				prestamoSeleccionado.prorrogar(diasExtra);
				
				JOptionPane.showMessageDialog(this, "Prórroga aplicada exitosamente.\n\nEl nuevo costo total recalculado es: $" + prestamoSeleccionado.getPrecioTotal(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
				cargarTabla(); 
				
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(this, "Debe ingresar una cantidad de días válida (número entero positivo).", "Error de Formato", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
}