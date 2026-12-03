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

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RegistrarCliente extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtCedulaCliente;
	private JTextField txtDireccionCliente;
	private JTextField txtNombreCliente;
	private JTextField txtId;
	private Cliente miCliente = null;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			RegistrarCliente dialog = new RegistrarCliente(null);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 * @param clientito 
	 */
	public RegistrarCliente(Cliente cli) {
		miCliente = cli;
		setResizable(false);
		if(miCliente == null) {
			setTitle("Registrar cliente");
		}
		else {			
			setTitle("Actualizar Cliente");
		}
		setBounds(100, 100, 449, 359);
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
			
			JLabel lblNewLabel = new JLabel("C\u00F3digo:");
			lblNewLabel.setBounds(17, 19, 128, 23);
			panel.add(lblNewLabel);

			txtId = new JTextField();
			txtId.setEditable(false);
			txtId.setText("C - "+Biblioteca.genIdCliente);
			txtId.setBounds(17, 51, 77, 29);
			panel.add(txtId);
			txtId.setColumns(10);
			
			JLabel lblCedula;
			lblCedula = new JLabel("C\u00E9dula");
			lblCedula.setBounds(17, 90, 121, 23);
			panel.add(lblCedula);
			
			txtCedulaCliente = new JTextField();
			txtCedulaCliente.setBounds(17, 115, 273, 20);
			panel.add(txtCedulaCliente);
			txtCedulaCliente.setColumns(10);
			
			JLabel lblNombre = new JLabel("Nombre");
			lblNombre.setBounds(17, 146, 121, 23);
			panel.add(lblNombre);
			
			txtNombreCliente = new JTextField();
			txtNombreCliente.setColumns(10);
			txtNombreCliente.setBounds(17, 171, 379, 20);
			panel.add(txtNombreCliente);
			
			JLabel lblMateria = new JLabel("Direcci\u00F3n");
			lblMateria.setBounds(17, 202, 121, 23);
			panel.add(lblMateria);
			
			txtDireccionCliente = new JTextField();
			txtDireccionCliente.setColumns(10);
			txtDireccionCliente.setBounds(17, 227, 379, 20);
			panel.add(txtDireccionCliente);
			


		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnRegistrar = new JButton("Registrar");
				if(miCliente != null) {
					btnRegistrar.setText("Actualizar");
				}
				btnRegistrar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(miCliente == null) {
							Cliente cli = new Cliente(txtCedulaCliente.getText(), txtNombreCliente.getText(), txtDireccionCliente.getText());
							Biblioteca.getInstance().getMisClientes().add(cli);
							JOptionPane.showMessageDialog(null, "Operación exitosa", "Información", JOptionPane.INFORMATION_MESSAGE);
							clean();
						}else {
							miCliente.setNombre(txtNombreCliente.getText());
							miCliente.setNumIdentidad(txtCedulaCliente.getText());
							miCliente.setDireccion(txtDireccionCliente.getText());
							Biblioteca.getInstance().actualizarCliente(miCliente);
							ListarClientes.loadClientes();
							ListarClientes.btnActualizar.setEnabled(false);
							ListarClientes.btnEliminar.setEnabled(false);
							dispose();
						}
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
		loadCliente();
	}
	
	private void loadCliente() {
		if(miCliente != null) {
			txtId.setText("C - " + miCliente.getId());
			txtCedulaCliente.setText(miCliente.getNombre());
			txtNombreCliente.setText(miCliente.getNombre());
			txtDireccionCliente.setText(miCliente.getDireccion());
		}
	}
	
	private void clean() {
		txtId.setText("C - "+ Biblioteca.genIdCliente);
		txtCedulaCliente.setText("");
		txtNombreCliente.setText("");
		txtDireccionCliente.setText("");
	}
	
}
