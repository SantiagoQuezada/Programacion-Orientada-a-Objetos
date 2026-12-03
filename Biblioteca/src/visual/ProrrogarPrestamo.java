package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logico.Biblioteca;
import logico.Prestamo;
import java.awt.Panel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ProrrogarPrestamo extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtIdCliente;
	private JTextField txtIdPrestamo;
	private JTextField txtClientePres;
	private JTextField txtPubliPrestada;
	private Prestamo miPrestamo = null;
	private JSpinner spnDiasProrroga;
	private JButton btnProrrogar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			ProrrogarPrestamo dialog = new ProrrogarPrestamo(null);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public ProrrogarPrestamo(Prestamo prest) {
		miPrestamo = prest;
		setTitle("Prorrogar pr\u00E9stamo");
		setBounds(100, 100, 518, 650);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		{
			Panel panel = new Panel();
			contentPanel.add(panel, BorderLayout.CENTER);
			panel.setLayout(null);
			
			JLabel lblClienteId = new JLabel("ID Cliente");
			lblClienteId.setBounds(17, 29, 166, 23);
			panel.add(lblClienteId);
			
			txtIdCliente = new JTextField();
			txtIdCliente.setEditable(false);
			txtIdCliente.setBounds(17, 68, 166, 29);
			//txtIdCliente.setText("C - " + prest.getCliente().getId());
			panel.add(txtIdCliente);
			txtIdCliente.setColumns(10);
			
			JLabel lblIdPrestamo = new JLabel("ID Pr\u00E9stamo");
			lblIdPrestamo.setBounds(17, 229, 166, 23);
			panel.add(lblIdPrestamo);
			
			txtIdPrestamo = new JTextField();
			txtIdPrestamo.setEditable(false);
			txtIdPrestamo.setColumns(10);
			txtIdPrestamo.setBounds(17, 268, 166, 29);
			//txtIdPrestamo.setText("P - " + prest.getIdPrestamo());
			panel.add(txtIdPrestamo);
			
			JLabel lblCliente = new JLabel("Cliente");
			lblCliente.setBounds(17, 128, 166, 23);
			panel.add(lblCliente);
			
			txtClientePres = new JTextField();
			txtClientePres.setEditable(false);
			txtClientePres.setColumns(10);
			txtClientePres.setBounds(17, 167, 450, 29);
			//txtClientePres.setText(prest.getCliente().getNombre());
			panel.add(txtClientePres);
			
			JLabel lblPublicacionPrestada = new JLabel("Publicaci\u00F3n prestada");
			lblPublicacionPrestada.setBounds(17, 328, 239, 23);
			panel.add(lblPublicacionPrestada);
			
			txtPubliPrestada = new JTextField();
			txtPubliPrestada.setEditable(false);
			txtPubliPrestada.setColumns(10);
			txtPubliPrestada.setBounds(17, 367, 450, 29);
			//txtPubliPrestada.setText(prest.getPublicacion().getTitulo());
			panel.add(txtPubliPrestada);
			
			JLabel lblDiasProrroga = new JLabel("Dias prorroga");
			lblDiasProrroga.setBounds(17, 430, 239, 23);
			panel.add(lblDiasProrroga);
			
			spnDiasProrroga = new JSpinner();
			spnDiasProrroga.setBounds(17, 469, 166, 30);
			panel.add(spnDiasProrroga);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				btnProrrogar = new JButton("Prorrogar");
				btnProrrogar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int dias = (int) spnDiasProrroga.getValue();
						int option = JOptionPane.showConfirmDialog(null, "¿Está seguro de que desea prorrogar este préstamo?", "Advertencia", JOptionPane.INFORMATION_MESSAGE);
						if(option == JOptionPane.OK_OPTION) {		
							miPrestamo.getCliente().prorrogarPrestamoByIdYDias(miPrestamo.getIdPrestamo(), dias);
						}
						dispose();
					}
				});
				btnProrrogar.setActionCommand("OK");
				buttonPane.add(btnProrrogar);
				getRootPane().setDefaultButton(btnProrrogar);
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
		loadPrestamo();
	}
	
	private void loadPrestamo() {
	    if (miPrestamo != null) {
	        txtIdCliente.setText("C - " + miPrestamo.getCliente().getId());
	        txtIdPrestamo.setText("P - " + miPrestamo.getIdPrestamo());
	        txtClientePres.setText(miPrestamo.getCliente().getNombre());
	        txtPubliPrestada.setText(miPrestamo.getPublicacion().getTitulo());
	    } else {
	        txtIdCliente.setText("Sin seleccionar");
	        txtIdPrestamo.setText("Sin seleccionar");
	        txtClientePres.setText("");
	        txtPubliPrestada.setText("");
	        
	        btnProrrogar.setEnabled(false);
	    }
	}
}
