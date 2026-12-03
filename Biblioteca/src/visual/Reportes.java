package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import logico.Biblioteca;
import logico.Prestamo;

import java.awt.event.ActionListener;
import java.time.temporal.ChronoUnit;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;

public class Reportes extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	
	// Variables de la tabla alineadas con la lógica de ListarPrestamos
	private static JTable table;
	private static Object[] raw;
	private static DefaultTableModel model;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			Reportes dialog = new Reportes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public Reportes() {
		setTitle("Reportes de Ingresos y Mora");
		setResizable(false);
		setBounds(100, 100, 1515, 957); // Ajusté el ancho para que quepan las 10 columnas como en ListarPrestamos
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(17, 65, 1460, 104);
		contentPanel.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Tipo de publicaci\u00F3n m\u00E1s morosa: ");
		lblNewLabel.setBounds(17, 22, 376, 23);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Tipo de publicaci\u00F3n m\u00E1s pasada de la fecha: ");
		lblNewLabel_1.setBounds(17, 64, 417, 23);
		panel.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(305, 19, 414, 29);
		panel.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setEditable(false);
		textField_1.setColumns(10);
		textField_1.setBounds(409, 61, 310, 29);
		panel.add(textField_1);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(17, 250, 1460, 390);
		contentPanel.add(panel_1);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane = new JScrollPane();
		panel_1.add(scrollPane, BorderLayout.CENTER);
		
		// AQUÍ EMPIEZA LA LÓGICA IMPORTADA DE ListarPrestamos
		table = new JTable();
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		model = new DefaultTableModel();
		String headers[] = {"ID", "Estado", "Fecha de Solicitud", "Días del Prestámo", "Fecha de Devolución", "Fecha Real de Entrega", "Cliente", "Publicación", "Costo Total de Alquiler", "Prorroga"};
		model.setColumnIdentifiers(headers);
		table.setModel(model);
		scrollPane.setViewportView(table);
		// AQUÍ TERMINA LA LÓGICA DE LA TABLA
		
		JLabel lblNewLabel_2 = new JLabel("REPORTE DE INGRESOS");
		lblNewLabel_2.setBounds(17, 208, 310, 23);
		contentPanel.add(lblNewLabel_2);
		
		JPanel panel_2 = new JPanel();
		panel_2.setLayout(null);
		panel_2.setBounds(17, 708, 1460, 150);
		contentPanel.add(panel_2);
		
		JLabel lblIngresosTotales = new JLabel("Ingresos sin mora: ");
		lblIngresosTotales.setBounds(17, 22, 376, 23);
		panel_2.add(lblIngresosTotales);
		
		JLabel lblGananciaPorMora = new JLabel("Ingresos por mora: ");
		lblGananciaPorMora.setBounds(17, 64, 417, 23);
		panel_2.add(lblGananciaPorMora);
		
		textField_2 = new JTextField();
		textField_2.setEditable(false);
		textField_2.setColumns(10);
		textField_2.setBounds(197, 19, 310, 29);
		panel_2.add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setEditable(false);
		textField_3.setColumns(10);
		textField_3.setBounds(197, 64, 310, 29);
		panel_2.add(textField_3);
		
		textField_4 = new JTextField();
		textField_4.setEditable(false);
		textField_4.setColumns(10);
		textField_4.setBounds(197, 103, 310, 29);
		panel_2.add(textField_4);
		
		JLabel lblIngresosTotales_1 = new JLabel("Ingresos Totales: ");
		lblIngresosTotales_1.setBounds(17, 106, 417, 23);
		panel_2.add(lblIngresosTotales_1);
		
		JLabel lblResumen = new JLabel("RESUMEN");
		lblResumen.setBounds(17, 671, 376, 23);
		contentPanel.add(lblResumen);
		
		JLabel lblReporteDeIngresos = new JLabel("DATOS DE MORA PUBLICACIONES");
		lblReporteDeIngresos.setBounds(17, 35, 376, 23);
		contentPanel.add(lblReporteDeIngresos);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnSalir = new JButton("Salir");
				btnSalir.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				btnSalir.setActionCommand("Cancel");
				buttonPane.add(btnSalir);
			}
		}
		
		// Cargar la tabla y (futuramente) los cálculos de los textfields
		loadPrestamos();
	}
	
	public void loadPrestamos() {
		model.setRowCount(0);
		raw = new Object[table.getColumnCount()];
		
		// Nota: Para un reporte de ingresos, quizás te interese mostrar también los inactivos (ya devueltos).
		// Por ahora lo dejé exactamente como tu lógica original.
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