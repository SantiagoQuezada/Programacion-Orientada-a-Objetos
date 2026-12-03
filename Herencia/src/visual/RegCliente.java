package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import logico.Biblioteca;
import logico.Cliente;

public class RegCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtId;
	private JTextField txtCedula;
	private JTextField txtNombre;
	private JTextField txtDireccion;
	private JButton btnRegistrar;
	
	private Cliente clienteActual = null;

	public RegCliente(Cliente cliente) {
		this.clienteActual = cliente;
		
		setTitle(clienteActual == null ? "Registrar Nuevo Cliente" : "Modificar Cliente");
		setBounds(100, 100, 450, 320);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		TitledBorder titledBorder = new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Información del Cliente", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102));
		titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
		panel.setBorder(titledBorder);
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
		
		JLabel lblId = new JLabel("ID Interno:");
		lblId.setFont(labelFont);
		lblId.setBounds(30, 40, 80, 20);
		panel.add(lblId);
		
		txtId = new JTextField();
		txtId.setBounds(120, 39, 260, 24);
		txtId.setEditable(false); 
		panel.add(txtId);
		
		JLabel lblCedula = new JLabel("Cédula:");
		lblCedula.setFont(labelFont);
		lblCedula.setBounds(30, 85, 80, 20);
		panel.add(lblCedula);
		
		txtCedula = new JTextField();
		txtCedula.setBounds(120, 84, 260, 24);
		panel.add(txtCedula);
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setFont(labelFont);
		lblNombre.setBounds(30, 130, 80, 20);
		panel.add(lblNombre);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(120, 129, 260, 24);
		panel.add(txtNombre);
		
		JLabel lblDireccion = new JLabel("Dirección:");
		lblDireccion.setFont(labelFont);
		lblDireccion.setBounds(30, 175, 80, 20);
		panel.add(lblDireccion);
		
		txtDireccion = new JTextField();
		txtDireccion.setBounds(120, 174, 260, 24);
		panel.add(txtDireccion);
		
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		btnRegistrar = new JButton(clienteActual == null ? "Registrar" : "Actualizar");
		btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnRegistrar.setBackground(clienteActual == null ? new Color(46, 204, 113) : new Color(52, 152, 219));
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				registrarOModificar();
			}
		});
		buttonPane.add(btnRegistrar);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(e -> dispose());
		btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCancelar.setBackground(new Color(231, 76, 60));
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFocusPainted(false);
		buttonPane.add(btnCancelar);
		
		if(clienteActual != null) {
			cargarDatos();
		} else {
			generarSiguienteId();
		}
	}
	
	private void generarSiguienteId() {
		int cant = Biblioteca.getInstance().getMisClientes().size() + 1;
		txtId.setText("CLI-" + String.format("%03d", cant));
	}

	private void cargarDatos() {
		txtId.setText(clienteActual.getId());
		txtCedula.setText(clienteActual.getCedula());
		txtNombre.setText(clienteActual.getNombre());
		txtDireccion.setText(clienteActual.getDireccion());
	}

	private void registrarOModificar() {
		String id = txtId.getText().trim();
		String cedula = txtCedula.getText().trim();
		String nombre = txtNombre.getText().trim();
		String direccion = txtDireccion.getText().trim();
		
		if(cedula.isEmpty() || nombre.isEmpty() || direccion.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Debe completar la cédula, el nombre y la dirección.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		try {
			if(clienteActual == null) {
				Cliente aux = new Cliente(id, cedula, nombre, direccion);
				Biblioteca.getInstance().insertarCliente(aux);
				JOptionPane.showMessageDialog(null, "Cliente registrado exitosamente.", "Información", JOptionPane.INFORMATION_MESSAGE);
				clean(); 
				generarSiguienteId();
			} else {
				Biblioteca.getInstance().modificarCliente(id, cedula, nombre, direccion);
				JOptionPane.showMessageDialog(null, "Cliente actualizado exitosamente.", "Información", JOptionPane.INFORMATION_MESSAGE);
				dispose(); 
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void clean() {
		txtCedula.setText("");
		txtNombre.setText("");
		txtDireccion.setText("");
	}
}