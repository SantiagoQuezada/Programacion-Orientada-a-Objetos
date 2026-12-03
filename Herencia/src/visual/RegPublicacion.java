package visual;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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

import logico.Articulo;
import logico.Biblioteca;
import logico.Libro;
import logico.Revista;

public class RegPublicacion extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtId;
	private JTextField txtTitulo;
	private JTextField txtMateria;
	private JSpinner spnEjemplares;
	private JComboBox<String> cbxTipo;
	
	private JPanel panelDinamico;
	private CardLayout cardLayout;
	

	private JTextField txtAutorLibro;
	private JTextField txtEditorial;
	

	private JSpinner spnAnio;
	private JSpinner spnNumero;
	

	private JTextField txtArbitro;
	private JTextField txtAutorArticulo;

	public RegPublicacion() {
		setTitle("Registrar Nueva Publicación");
		setBounds(100, 100, 500, 480);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		TitledBorder titledBorder = new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Datos de la Publicación", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102));
		titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
		panel.setBorder(titledBorder);
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		Font fontLabel = new Font("Segoe UI", Font.BOLD, 13);
		
		JLabel lblId = new JLabel("Código / ID:");
		lblId.setFont(fontLabel);
		lblId.setBounds(30, 30, 90, 20);
		panel.add(lblId);
		
		txtId = new JTextField();
		txtId.setBounds(130, 30, 300, 25);
		txtId.setEditable(false); 
		panel.add(txtId);
		
		JLabel lblTitulo = new JLabel("Título:");
		lblTitulo.setFont(fontLabel);
		lblTitulo.setBounds(30, 70, 90, 20);
		panel.add(lblTitulo);
		
		txtTitulo = new JTextField();
		txtTitulo.setBounds(130, 70, 300, 25);
		panel.add(txtTitulo);
		
		JLabel lblMateria = new JLabel("Materia:");
		lblMateria.setFont(fontLabel);
		lblMateria.setBounds(30, 110, 90, 20);
		panel.add(lblMateria);
		
		txtMateria = new JTextField();
		txtMateria.setBounds(130, 110, 300, 25);
		panel.add(txtMateria);
		
		JLabel lblEjemplares = new JLabel("Ejemplares:");
		lblEjemplares.setFont(fontLabel);
		lblEjemplares.setBounds(30, 150, 90, 20);
		panel.add(lblEjemplares);
		
		spnEjemplares = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
		spnEjemplares.setBounds(130, 150, 100, 25);
		panel.add(spnEjemplares);
		
		JLabel lblTipo = new JLabel("Tipo:");
		lblTipo.setFont(fontLabel);
		lblTipo.setBounds(30, 190, 90, 20);
		panel.add(lblTipo);
		
		cbxTipo = new JComboBox<String>(new String[]{"Libro", "Revista", "Artículo"});
		cbxTipo.setBounds(130, 190, 300, 25);
		cbxTipo.setBackground(Color.WHITE);
		cbxTipo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cardLayout.show(panelDinamico, cbxTipo.getSelectedItem().toString());
				generarSiguienteId(); 
			}
		});
		panel.add(cbxTipo);
		
		cardLayout = new CardLayout();
		panelDinamico = new JPanel(cardLayout);
		panelDinamico.setBounds(20, 230, 430, 120);
		panelDinamico.setBackground(Color.WHITE);
		panelDinamico.setBorder(new TitledBorder(new LineBorder(new Color(176, 196, 222)), "Datos Específicos", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 51, 102)));
		panel.add(panelDinamico);
		
	
		JPanel pnlLibro = new JPanel(null);
		pnlLibro.setBackground(Color.WHITE);
		JLabel lblAutorL = new JLabel("Autor:");
		lblAutorL.setBounds(10, 20, 80, 20);
		pnlLibro.add(lblAutorL);
		txtAutorLibro = new JTextField();
		txtAutorLibro.setBounds(100, 20, 300, 25);
		pnlLibro.add(txtAutorLibro);
		
		JLabel lblEditorial = new JLabel("Editorial:");
		lblEditorial.setBounds(10, 60, 80, 20);
		pnlLibro.add(lblEditorial);
		txtEditorial = new JTextField();
		txtEditorial.setBounds(100, 60, 300, 25);
		pnlLibro.add(txtEditorial);
		panelDinamico.add(pnlLibro, "Libro");
		
		JPanel pnlRevista = new JPanel(null);
		pnlRevista.setBackground(Color.WHITE);
		JLabel lblAnio = new JLabel("Año:");
		lblAnio.setBounds(10, 20, 80, 20);
		pnlRevista.add(lblAnio);
		spnAnio = new JSpinner(new SpinnerNumberModel(2023, 1900, 2100, 1));
		spnAnio.setBounds(100, 20, 100, 25);
		pnlRevista.add(spnAnio);
		
		JLabel lblNumero = new JLabel("Número:");
		lblNumero.setBounds(10, 60, 80, 20);
		pnlRevista.add(lblNumero);
		spnNumero = new JSpinner(new SpinnerNumberModel(1, 1, 10000, 1));
		spnNumero.setBounds(100, 60, 100, 25);
		pnlRevista.add(spnNumero);
		panelDinamico.add(pnlRevista, "Revista");
		
		
		JPanel pnlArticulo = new JPanel(null);
		pnlArticulo.setBackground(Color.WHITE);
		JLabel lblArbitro = new JLabel("Árbitro:");
		lblArbitro.setBounds(10, 20, 80, 20);
		pnlArticulo.add(lblArbitro);
		txtArbitro = new JTextField();
		txtArbitro.setBounds(100, 20, 300, 25);
		pnlArticulo.add(txtArbitro);
		
		JLabel lblAutorA = new JLabel("Autor:");
		lblAutorA.setBounds(10, 60, 80, 20);
		pnlArticulo.add(lblAutorA);
		txtAutorArticulo = new JTextField();
		txtAutorArticulo.setBounds(100, 60, 300, 25);
		pnlArticulo.add(txtAutorArticulo);
		panelDinamico.add(pnlArticulo, "Artículo");
		
		JPanel buttonPane = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPane.setBackground(new Color(245, 245, 250));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		JButton btnRegistrar = new JButton("Registrar");
		btnRegistrar.setBackground(new Color(46, 204, 113));
		btnRegistrar.setForeground(Color.WHITE);
		btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				registrar();
			}
		});
		buttonPane.add(btnRegistrar);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBackground(new Color(231, 76, 60));
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCancelar.setFocusPainted(false);
		btnCancelar.addActionListener(e -> dispose());
		buttonPane.add(btnCancelar);
		
		generarSiguienteId();
	}
	
	
	private void generarSiguienteId() {
		int cantPub = Biblioteca.getInstance().getMisPublicaciones().size() + 1;
		String tipoSeleccionado = cbxTipo.getSelectedItem().toString(); 
		txtId.setText("PUB-" + String.format("%04d", cantPub) + "-" + tipoSeleccionado);
	}

	private void registrar() {
		String id = txtId.getText().trim();
		String titulo = txtTitulo.getText().trim();
		String materia = txtMateria.getText().trim();
		int ejemplares = (int) spnEjemplares.getValue();
		
		if (titulo.isEmpty() || materia.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Debe llenar los datos generales.", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		String tipo = cbxTipo.getSelectedItem().toString();
		
		try {
			if (tipo.equals("Libro")) {
				String autor = txtAutorLibro.getText().trim();
				String editorial = txtEditorial.getText().trim();
				if(autor.isEmpty() || editorial.isEmpty()) throw new Exception("Faltan datos del Libro.");
				
				Libro l = new Libro(id, titulo, ejemplares, false, materia, autor, editorial);
				Biblioteca.getInstance().insertarPublicacion(l);
				
			} else if (tipo.equals("Revista")) {
				int anio = (int) spnAnio.getValue();
				int num = (int) spnNumero.getValue();
				
				Revista r = new Revista(id, titulo, ejemplares, false, materia, anio, num);
				Biblioteca.getInstance().insertarPublicacion(r);
				
			} else {
				String arbitro = txtArbitro.getText().trim();
				String autor = txtAutorArticulo.getText().trim();
				if(arbitro.isEmpty() || autor.isEmpty()) throw new Exception("Faltan datos del Artículo.");
				
				Articulo a = new Articulo(id, titulo, ejemplares, false, materia, arbitro, autor);
				Biblioteca.getInstance().insertarPublicacion(a);
			}
			
			JOptionPane.showMessageDialog(this, "Publicación registrada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
			
			txtTitulo.setText("");
			txtMateria.setText("");
			txtAutorLibro.setText("");
			txtEditorial.setText("");
			txtArbitro.setText("");
			txtAutorArticulo.setText("");
			spnEjemplares.setValue(1);
			generarSiguienteId();
			
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}
}