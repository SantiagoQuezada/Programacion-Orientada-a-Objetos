package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import logico.Biblioteca;
import logico.Cliente;
import logico.Publicacion;

public class RegPrestamo extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtIdPrestamo;
	private JTextField txtFechaSolicitud;
	private JTextField txtCedula;
	private JTextField txtNombreCliente;
	private JTextField txtEstado;
	private JTextField txtProrroga;
	private JLabel lblCosto;
	private JComboBox<String> cbxPublicaciones;
	private JSpinner spnDias;
	
	private Cliente clienteEncontrado = null; 

	public RegPrestamo() {
		setTitle("Registro Integral de Préstamo");
		setBounds(100, 100, 520, 480);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		TitledBorder titledBorder = new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Formulario de Solicitud", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102));
		titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
		panel.setBorder(titledBorder);
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		Font fontLabel = new Font("Segoe UI", Font.BOLD, 13);
		
		
		JLabel lblId = new JLabel("ID Préstamo:");
		lblId.setFont(fontLabel);
		lblId.setBounds(30, 30, 110, 25);
		panel.add(lblId);
		txtIdPrestamo = new JTextField();
		txtIdPrestamo.setBounds(150, 30, 140, 25);
		txtIdPrestamo.setEditable(false);
		txtIdPrestamo.setBackground(new Color(230, 230, 230));
		panel.add(txtIdPrestamo);
		
		
		JLabel lblFecha = new JLabel("Fecha Solicitud:");
		lblFecha.setFont(fontLabel);
		lblFecha.setBounds(30, 70, 110, 25);
		panel.add(lblFecha);
		txtFechaSolicitud = new JTextField(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
		txtFechaSolicitud.setBounds(150, 70, 140, 25);
		txtFechaSolicitud.setEditable(false);
		txtFechaSolicitud.setBackground(new Color(230, 230, 230));
		panel.add(txtFechaSolicitud);
		
	
		JLabel lblCedula = new JLabel("Cédula Cliente:");
		lblCedula.setFont(fontLabel);
		lblCedula.setBounds(30, 110, 110, 25);
		panel.add(lblCedula);
		txtCedula = new JTextField();
		txtCedula.setBounds(150, 110, 140, 25);
		panel.add(txtCedula);
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBackground(new Color(52, 152, 219));
		btnBuscar.setForeground(Color.WHITE);
		btnBuscar.setFocusPainted(false);
		btnBuscar.setBounds(300, 110, 80, 25);
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buscarCliente();
			}
		});
		panel.add(btnBuscar);
		
		txtNombreCliente = new JTextField("Esperando búsqueda...");
		txtNombreCliente.setBounds(150, 145, 230, 25);
		txtNombreCliente.setEditable(false);
		panel.add(txtNombreCliente);
		
		
		JLabel lblPubli = new JLabel("Publicación:");
		lblPubli.setFont(fontLabel);
		lblPubli.setBounds(30, 190, 110, 25);
		panel.add(lblPubli);
		cbxPublicaciones = new JComboBox<String>();
		cbxPublicaciones.setBounds(150, 190, 230, 25);
		cbxPublicaciones.setBackground(Color.WHITE);
		panel.add(cbxPublicaciones);
		
	
		JLabel lblDias = new JLabel("Días Solicitados:");
		lblDias.setFont(fontLabel);
		lblDias.setBounds(30, 230, 110, 25);
		panel.add(lblDias);
		spnDias = new JSpinner(new SpinnerNumberModel(1, 1, 30, 1));
		spnDias.setBounds(150, 230, 80, 25);
		panel.add(spnDias);
		
		lblCosto = new JLabel("Costo Total: $100.0");
		lblCosto.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblCosto.setForeground(new Color(39, 174, 96));
		lblCosto.setBounds(240, 230, 160, 25);
		panel.add(lblCosto);
			spnDias.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				int dias = (int) spnDias.getValue();
				lblCosto.setText("Costo Total: $" + (dias * 100.0));
			}
		});
		

		JLabel lblEstado = new JLabel("Estado Inicial:");
		lblEstado.setFont(fontLabel);
		lblEstado.setBounds(30, 270, 110, 25);
		panel.add(lblEstado);
		txtEstado = new JTextField("ACTIVO");
		txtEstado.setBounds(150, 270, 80, 25);
		txtEstado.setEditable(false);
		txtEstado.setBackground(new Color(230, 250, 230)); 
		panel.add(txtEstado);
		
		JLabel lblProrroga = new JLabel("Prórroga:");
		lblProrroga.setFont(fontLabel);
		lblProrroga.setBounds(30, 310, 110, 25);
		panel.add(lblProrroga);
		txtProrroga = new JTextField("NO");
		txtProrroga.setBounds(150, 310, 80, 25);
		txtProrroga.setEditable(false);
		txtProrroga.setBackground(new Color(250, 230, 230)); 
		panel.add(txtProrroga);
		
	
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		JButton btnRegistrar = new JButton("Confirmar Alquiler");
		btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnRegistrar.setBackground(new Color(46, 204, 113));
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				realizarPrestamo();
			}
		});
		buttonPane.add(btnRegistrar);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCancelar.setBackground(new Color(231, 76, 60));
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFocusPainted(false);
		btnCancelar.addActionListener(e -> dispose());
		buttonPane.add(btnCancelar);
		
		generarSiguienteId();
		cargarPublicaciones();
	}
	
	private void generarSiguienteId() {
		int cant = Biblioteca.getInstance().getMisPrestaamos().size() + 1;
		txtIdPrestamo.setText("PRE-" + String.format("%03d", cant));
	}
	
	private void cargarPublicaciones() {
		for (Publicacion p : Biblioteca.getInstance().getMisPublicaciones()) {
			if (!p.isEstado() && p.getEjemplares() > 0) {
				cbxPublicaciones.addItem(p.getId() + " - " + p.getTitulo());
			}
		}
	}
	
	private void buscarCliente() {
		String ced = txtCedula.getText().trim();
		if (ced.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Escriba una cédula para buscar.", "Aviso", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		Cliente c = Biblioteca.getInstance().findClienteByCedula(ced);
		if (c != null) {
			if (!c.isActivo()) {
				JOptionPane.showMessageDialog(this, "El cliente con esta cédula se encuentra INACTIVO en el sistema.", "No permitido", JOptionPane.ERROR_MESSAGE);
				clienteEncontrado = null;
				txtNombreCliente.setText("Cliente Inactivo.");
			} else {
				clienteEncontrado = c;
				txtNombreCliente.setText(c.getNombre() + " (Permitido)");
			}
		} else {
			JOptionPane.showMessageDialog(this, "No existe ningún cliente registrado con esa cédula.", "Error", JOptionPane.ERROR_MESSAGE);
			clienteEncontrado = null;
			txtNombreCliente.setText("Esperando búsqueda...");
		}
	}

	private void realizarPrestamo() {
		if (clienteEncontrado == null) {
			JOptionPane.showMessageDialog(this, "Debe buscar y validar la cédula de un cliente primero.", "Falta información", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		if (cbxPublicaciones.getItemCount() == 0) {
			JOptionPane.showMessageDialog(this, "No hay publicaciones disponibles para alquilar.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		String idPrestamo = txtIdPrestamo.getText();
		String idCli = clienteEncontrado.getId(); 
		String idPub = cbxPublicaciones.getSelectedItem().toString().split(" - ")[0];
		int dias = (int) spnDias.getValue();
		
		double costo = Biblioteca.getInstance().doPrestamo(idPrestamo, idPub, idCli, dias);
		
		if (costo > 0) {
			JOptionPane.showMessageDialog(this, "¡Préstamo realizado exitosamente!\n" + lblCosto.getText(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
			dispose();
		} else {
			JOptionPane.showMessageDialog(this, "No se pudo realizar. Verifique si el cliente tiene 5 préstamos activos.", "Fallo", JOptionPane.WARNING_MESSAGE);
		}
	}
}