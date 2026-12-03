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
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import logico.Alquiler;
import logico.Barco;
import logico.Cliente;
import logico.Puerto;

public class RegAlquiler extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtNombreCliente;
	private JTextField txtCedula;
	private JTextField txtMatricula;
	private JSpinner spnEslora;
	private JSpinner spnAno;
	private JSpinner spnDias;
	private JTextField txtPosicion;
	private JButton btnRegistrar;
	private Alquiler alquilerActual = null;

	public RegAlquiler(Alquiler alquiler) {
		this.alquilerActual = alquiler;
		
		if (alquilerActual == null) {
			setTitle("Registrar Nuevo Alquiler");
		} else {
			setTitle("Modificar Alquiler");
		}
		
		setBounds(100, 100, 500, 450);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		TitledBorder titledBorder = new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Información del Registro", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102));
		titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
		panel.setBorder(titledBorder);
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		Font labelFont = new Font("Segoe UI", Font.BOLD, 12);
		
		JLabel lblCliente = new JLabel("CLIENTE");
		lblCliente.setForeground(new Color(0, 51, 102));
		lblCliente.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblCliente.setBounds(15, 25, 100, 14);
		panel.add(lblCliente);
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setFont(labelFont);
		lblNombre.setBounds(15, 50, 60, 14);
		panel.add(lblNombre);
		
		txtNombreCliente = new JTextField();
		txtNombreCliente.setBounds(70, 47, 160, 22);
		panel.add(txtNombreCliente);
		txtNombreCliente.setColumns(10);
		
		JLabel lblCedula = new JLabel("Cédula:");
		lblCedula.setFont(labelFont);
		lblCedula.setBounds(250, 50, 60, 14);
		panel.add(lblCedula);
		
		txtCedula = new JTextField();
		txtCedula.setBounds(300, 47, 150, 22);
		panel.add(txtCedula);
		txtCedula.setColumns(10);
		
		// --- Datos del Barco ---
		JLabel lblBarco = new JLabel("DATOS DEL BARCO");
		lblBarco.setForeground(new Color(0, 51, 102));
		lblBarco.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblBarco.setBounds(15, 90, 150, 14);
		panel.add(lblBarco);
		
		JLabel lblMatricula = new JLabel("Matrícula:");
		lblMatricula.setFont(labelFont);
		lblMatricula.setBounds(15, 120, 70, 14);
		panel.add(lblMatricula);
		
		txtMatricula = new JTextField();
		txtMatricula.setBounds(85, 117, 145, 22);
		panel.add(txtMatricula);
		txtMatricula.setColumns(10);
		
		JLabel lblEslora = new JLabel("Eslora (m):");
		lblEslora.setFont(labelFont);
		lblEslora.setBounds(250, 120, 70, 14);
		panel.add(lblEslora);
		
		spnEslora = new JSpinner();
		spnEslora.setModel(new SpinnerNumberModel(10, 1, 100, 1));
		spnEslora.setBounds(320, 117, 130, 22);
		panel.add(spnEslora);
		
		JLabel lblAno = new JLabel("Año Fab.:");
		lblAno.setFont(labelFont);
		lblAno.setBounds(15, 160, 70, 14);
		panel.add(lblAno);
		
		spnAno = new JSpinner();
		spnAno.setModel(new SpinnerNumberModel(2020, 1900, 2026, 1));
		spnAno.setBounds(85, 157, 145, 22);
		panel.add(spnAno);
		
		JLabel lblAlquiler = new JLabel("DETALLES DEL ALQUILER");
		lblAlquiler.setForeground(new Color(0, 51, 102));
		lblAlquiler.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblAlquiler.setBounds(15, 200, 200, 14);
		panel.add(lblAlquiler);
		
		JLabel lblDias = new JLabel("Días:");
		lblDias.setFont(labelFont);
		lblDias.setBounds(15, 230, 60, 14);
		panel.add(lblDias);
		
		spnDias = new JSpinner();
		spnDias.setModel(new SpinnerNumberModel(1, 1, 365, 1));
		spnDias.setBounds(60, 227, 100, 22);
		panel.add(spnDias);
		
		JLabel lblPosicion = new JLabel("Posición:");
		lblPosicion.setFont(labelFont);
		lblPosicion.setBounds(200, 230, 60, 14);
		panel.add(lblPosicion);
		
		txtPosicion = new JTextField();
		txtPosicion.setBounds(260, 227, 190, 22);
		panel.add(txtPosicion);
		txtPosicion.setColumns(10);
		
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setFocusPainted(false);
		

		if(alquilerActual != null) {
			btnRegistrar.setText("Actualizar");
			btnRegistrar.setBackground(new Color(52, 152, 219)); 
			cargarDatos();
		} else {
			btnRegistrar.setText("Registrar");
			btnRegistrar.setBackground(new Color(46, 204, 113));
		}
		
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				registrarOModificar();
			}
		});
		btnRegistrar.setActionCommand("OK");
		buttonPane.add(btnRegistrar);
		getRootPane().setDefaultButton(btnRegistrar);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCancelar.setBackground(new Color(231, 76, 60)); 
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFocusPainted(false);
		btnCancelar.setActionCommand("Cancel");
		buttonPane.add(btnCancelar);
	}

	private void cargarDatos() {
		txtNombreCliente.setText(alquilerActual.getCliente().getNombre());
		txtCedula.setText(alquilerActual.getCliente().getCedula());
		txtMatricula.setText(alquilerActual.getBarco().getMatricula());
		spnEslora.setValue(alquilerActual.getBarco().getEslora());
		spnAno.setValue(alquilerActual.getBarco().getAnoFabricacion());
		spnDias.setValue(alquilerActual.getNumeroDias());
		txtPosicion.setText(alquilerActual.getPosicionAmarre());
	}

	private void registrarOModificar() {
		if(txtNombreCliente.getText().isEmpty() || txtMatricula.getText().isEmpty() || txtCedula.getText().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Por favor complete todos los campos de texto.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}

		try {
			if(alquilerActual == null) {
				Cliente cliente = new Cliente(txtNombreCliente.getText(), txtCedula.getText());
				Barco barco = new Barco(txtMatricula.getText(), 
						Integer.parseInt(spnEslora.getValue().toString()), 
						Integer.parseInt(spnAno.getValue().toString()));
				
				Alquiler aux = new Alquiler();
				aux.setCliente(cliente);
				aux.setBarco(barco);
				aux.setNumeroDias(Integer.parseInt(spnDias.getValue().toString()));
				aux.setPosicionAmarre(txtPosicion.getText());
				
				Puerto.getInstance().agregarAlquiler(aux);
				JOptionPane.showMessageDialog(null, "Alquiler registrado con éxito!", "Información", JOptionPane.INFORMATION_MESSAGE);
				clean();
			} else {
				alquilerActual.getCliente().setNombre(txtNombreCliente.getText());
				alquilerActual.getCliente().setCedula(txtCedula.getText());
				alquilerActual.getBarco().setMatricula(txtMatricula.getText());
				alquilerActual.getBarco().setEslora(Integer.parseInt(spnEslora.getValue().toString()));
				alquilerActual.getBarco().setAnoFabricacion(Integer.parseInt(spnAno.getValue().toString()));
				alquilerActual.setNumeroDias(Integer.parseInt(spnDias.getValue().toString()));
				alquilerActual.setPosicionAmarre(txtPosicion.getText());
				
				JOptionPane.showMessageDialog(null, "Alquiler actualizado con éxito!", "Información", JOptionPane.INFORMATION_MESSAGE);
				dispose();
			}
			
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	private void clean() {
		txtNombreCliente.setText("");
		txtCedula.setText("");
		txtMatricula.setText("");
		txtPosicion.setText("");
		spnEslora.setValue(10);
		spnDias.setValue(1);
		spnAno.setValue(2020);
	}
}