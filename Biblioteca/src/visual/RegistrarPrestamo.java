package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import logico.Biblioteca;
import logico.Cliente;
import logico.Prestamo;
import logico.Publicacion;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;

import java.util.Date;
import java.util.Calendar;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.awt.event.ActionEvent;

public class RegistrarPrestamo extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtId;
	private JTextField txtEstado;
	private JTextField txtProrroga;
	private JComboBox<Cliente> cbxCliente;
	private JComboBox<Publicacion> cbxPublicacion;
	private JSpinner spnDiasPrestamo;
	private JTextField txtCostoTotal;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			RegistrarPrestamo dialog = new RegistrarPrestamo();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public RegistrarPrestamo() {
		setTitle("Registrar Préstamo");
		setResizable(false);
		setBounds(100, 100, 474, 570);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			JPanel panel = new JPanel();
			panel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			contentPanel.add(panel, BorderLayout.CENTER);
			panel.setLayout(null);

			JLabel lblNewLabel = new JLabel("ID");
			lblNewLabel.setBounds(25, 34, 46, 14);
			panel.add(lblNewLabel);

			txtId = new JTextField();
			txtId.setEditable(false);
			txtId.setText("P - " + Biblioteca.genPrestamoId);
			txtId.setBounds(25, 59, 121, 20);
			panel.add(txtId);
			txtId.setColumns(10);

			JLabel lblNombre = new JLabel("Fecha de Solicitud");
			lblNombre.setBounds(25, 101, 121, 14);
			panel.add(lblNombre);

			JLabel lblMateria = new JLabel("Cliente");
			lblMateria.setBounds(25, 221, 46, 14);
			panel.add(lblMateria);

			JLabel lblCantidadDeEjemplares = new JLabel("Costo Total de Alquiler");
			lblCantidadDeEjemplares.setBounds(25, 360, 148, 14);
			panel.add(lblCantidadDeEjemplares);

			JLabel lblEstado = new JLabel("Prorroga");
			lblEstado.setBounds(295, 360, 121, 14);
			panel.add(lblEstado);

			JLabel lblEditorial = new JLabel("Días del Préstamo");
			lblEditorial.setBounds(25, 160, 121, 14);
			panel.add(lblEditorial);

			txtEstado = new JTextField();
			txtEstado.setEditable(false);
			txtEstado.setText("Activo");
			txtEstado.setColumns(10);
			txtEstado.setBounds(295, 59, 121, 20);
			panel.add(txtEstado);

			JLabel lblEstado_1 = new JLabel("Estado");
			lblEstado_1.setBounds(295, 34, 46, 14);
			panel.add(lblEstado_1);

			JLabel lblPublicacin = new JLabel("Publicación");
			lblPublicacin.setBounds(25, 291, 107, 14);
			panel.add(lblPublicacin);

			txtProrroga = new JTextField();
			txtProrroga.setEditable(false);
			txtProrroga.setText("No");
			txtProrroga.setColumns(10);
			txtProrroga.setBounds(295, 385, 121, 20);
			panel.add(txtProrroga);

			// Spinner para días del préstamo (1-30 días)
			spnDiasPrestamo = new JSpinner();
			spnDiasPrestamo.setModel(new SpinnerNumberModel(7, 1, 30, 1));
			spnDiasPrestamo.setBounds(25, 182, 121, 20);
			panel.add(spnDiasPrestamo);


			cbxPublicacion = new JComboBox<>();
			cbxPublicacion.setBounds(25, 314, 379, 29);
			panel.add(cbxPublicacion);

			// ComboBox de clientes con tipo genérico
			cbxCliente = new JComboBox<>();
			cbxCliente.setBounds(25, 243, 379, 29);
			panel.add(cbxCliente);

			txtCostoTotal = new JTextField();
			txtCostoTotal.setEditable(false);
			txtCostoTotal.setColumns(10);
			txtCostoTotal.setBounds(25, 385, 121, 20);
			panel.add(txtCostoTotal);

			JSpinner spnFechaSolicitud = new JSpinner();
			spnFechaSolicitud.setEnabled(false);
			spnFechaSolicitud.setModel(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_YEAR));
			spnFechaSolicitud.setBounds(25, 123, 196, 29);
			panel.add(spnFechaSolicitud);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnRegistrar = new JButton("Registrar");
				btnRegistrar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						registrarPrestamo();
					}
				});
				btnRegistrar.setActionCommand("OK");
				buttonPane.add(btnRegistrar);
				getRootPane().setDefaultButton(btnRegistrar);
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

		// Cargar los datos en los comboBox
		loadClientes();
		loadPublicaciones();

		// ... (cierre de los botones Registrar y Cancelar)

		// 1. PRIMERO cargamos los datos en los comboBox
		loadClientes();
		loadPublicaciones();

		// 2. DESPUÉS de cargar, verificamos si hay algo seleccionado para calcular el costo inicial
		if(cbxPublicacion.getSelectedItem() != null) {
			Float costoInicial = Prestamo.calcularCostoTotalPresentable(
					LocalDate.now(), 
					(int) spnDiasPrestamo.getValue(), 
					(Publicacion) cbxPublicacion.getSelectedItem()
					);
			txtCostoTotal.setText("$" + costoInicial);
		} else {
			txtCostoTotal.setText("$0.0");
		}
	}

	/**
	 * Carga los clientes activos en el comboBox
	 */
	private void loadClientes() {
		cbxCliente.removeAllItems();
		for(Cliente cli : Biblioteca.getInstance().getMisClientes()) {
			if(cli.isActivo() && cli.getCantPrestamosActivos() < 5) {
				cbxCliente.addItem(cli);
			}
		}
	}

	/**
	 * Carga las publicaciones disponibles en el comboBox
	 */
	private void loadPublicaciones() {
		cbxPublicacion.removeAllItems();
		for(Publicacion p : Biblioteca.getInstance().getMisPublicaciones()) {
			if(p.isEstadoDisponible()) {
				cbxPublicacion.addItem(p);
			}
		}
	}

	/**
	 * Registra el préstamo con los datos del formulario
	 */
	private void registrarPrestamo() {

		Publicacion publiSeleccionada = (Publicacion) cbxPublicacion.getSelectedItem();

		if(publiSeleccionada == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar una publicación");
			return;
		}

		int idPublicacion = publiSeleccionada.getId();

		if(cbxCliente.getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar un cliente", "Advertencia", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if(cbxPublicacion.getSelectedItem() == null) {
			JOptionPane.showMessageDialog(null, "Debe seleccionar una publicación", "Advertencia", JOptionPane.WARNING_MESSAGE);
			return;
		}



		// Obtener el cliente seleccionado
		Cliente clienteSeleccionado = (Cliente) cbxCliente.getSelectedItem();

		// Obtener los días del préstamo
		int diasPrestamo = (Integer) spnDiasPrestamo.getValue();

		// Realizar el préstamo
		float costo = Biblioteca.getInstance().realizarPrestamo(
				clienteSeleccionado.getId(), 
				idPublicacion, 
				diasPrestamo
				);

		if(costo > 0) {
			txtCostoTotal.setText("$" + costo);
			JOptionPane.showMessageDialog(null, 
					"Préstamo registrado exitosamente\nCosto: $" + String.format("%.2f", costo), 
					"Información", 
					JOptionPane.INFORMATION_MESSAGE);
			dispose();
		} else {
			JOptionPane.showMessageDialog(null, 
					"No se pudo realizar el préstamo", 
					"Error", 
					JOptionPane.ERROR_MESSAGE);
		}
	}
}