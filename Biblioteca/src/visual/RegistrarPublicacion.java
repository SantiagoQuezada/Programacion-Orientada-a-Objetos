package visual;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JSpinner;
import javax.swing.JRadioButton;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.TitledBorder;

import logico.Articulo;
import logico.Biblioteca;
import logico.Libro;
import logico.Publicacion;
import logico.Revista;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SpinnerNumberModel;

public class RegistrarPublicacion extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtIdPubli;
	private JTextField txtTitulo;
	private JTextField txtMateria;
	private JTextField txtEditorial;
	private JTextField txtAutorLibro;
	private JTextField txtArbitro;
	private JTextField txtAutorArticulo;
	private JRadioButton rbArticulo;
	private JRadioButton rbLibro;
	private JRadioButton rbRevista;
	private Publicacion miPubli = null;
	private JSpinner spnCantEjemplares;
	private JSpinner spnCostoDiarioLib;
	private JSpinner spnNumeroRev;
	private JSpinner spnAnioRev;
	private JSpinner spnCostoDiarioRev;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			RegistrarPublicacion dialog = new RegistrarPublicacion(null);
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public RegistrarPublicacion(Publicacion publi) {
		miPubli = publi;
		setResizable(false);
		if(miPubli == null) {
			setTitle("Registrar publicación");
		}
		setBounds(100, 100, 695, 645);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JPanel panel_Tipo = new JPanel();
		panel_Tipo.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel_Tipo.setBounds(17, 253, 637, 112);
		contentPanel.add(panel_Tipo);
		panel_Tipo.setLayout(null);

		JLabel lblTipoDePublicacin = new JLabel("Tipo de Publicaci\u00F3n");
		lblTipoDePublicacin.setBounds(17, 19, 170, 23);
		panel_Tipo.add(lblTipoDePublicacin);

		JPanel panel_Revista = new JPanel();
		panel_Revista.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel_Revista.setBounds(17, 384, 637, 173);
		contentPanel.add(panel_Revista);
		panel_Revista.setLayout(null);

		JPanel panel_Articulo = new JPanel();
		panel_Articulo.setBounds(17, 384, 637, 173);
		contentPanel.add(panel_Articulo);
		panel_Articulo.setLayout(null);
		panel_Articulo.setBorder(new LineBorder(new Color(0, 0, 0)));

		JPanel panel_Libro = new JPanel();
		panel_Libro.setBounds(17, 384, 637, 173);
		contentPanel.add(panel_Libro);
		panel_Libro.setLayout(null);
		panel_Libro.setBorder(new LineBorder(new Color(0, 0, 0)));

		rbLibro = new JRadioButton("Libro");
		//rbLibro.setSelected(true);
		rbLibro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rbLibro.isSelected()) {
					txtIdPubli.setText("L - " + Biblioteca.getInstance().genLibroId);
					rbArticulo.setSelected(false);
					rbRevista.setSelected(false);
					panel_Libro.setVisible(true);
					panel_Articulo.setVisible(false);
					panel_Revista.setVisible(false);
				}
			}
		});
		rbLibro.setBounds(17, 66, 83, 31);
		panel_Tipo.add(rbLibro);

		rbArticulo = new JRadioButton("Art\u00EDculo");
		rbArticulo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rbArticulo.isSelected()) {
					txtIdPubli.setText("A - " + Biblioteca.getInstance().genArticuloId);
					rbLibro.setSelected(false);
					rbRevista.setSelected(false);
					panel_Libro.setVisible(false);
					panel_Articulo.setVisible(true);
					panel_Revista.setVisible(false);
				}
			}
		});
		rbArticulo.setBounds(486, 66, 120, 31);
		panel_Tipo.add(rbArticulo);

		rbRevista = new JRadioButton("Revista");
		rbRevista.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rbRevista.isSelected()) {
					txtIdPubli.setText("R - " + Biblioteca.getInstance().genRevistaId);
					rbLibro.setSelected(false);
					rbArticulo.setSelected(false);
					panel_Libro.setVisible(false);
					panel_Articulo.setVisible(false);
					panel_Revista.setVisible(true);
				}
			}
		});
		rbRevista.setBounds(250, 66, 120, 31);
		panel_Tipo.add(rbRevista);

		JLabel lblNewLabel_2 = new JLabel("A\u00F1o:");
		lblNewLabel_2.setBounds(17, 42, 36, 23);
		panel_Revista.add(lblNewLabel_2);

		JLabel lblNmero = new JLabel("N\u00FAmero:");
		lblNmero.setBounds(415, 42, 82, 23);
		panel_Revista.add(lblNmero);

		spnAnioRev = new JSpinner();
		spnAnioRev.setBounds(70, 38, 152, 30);
		panel_Revista.add(spnAnioRev);

		spnNumeroRev = new JSpinner();
		spnNumeroRev.setBounds(475, 38, 124, 30);
		panel_Revista.add(spnNumeroRev);

		JLabel lblNewLabel_3 = new JLabel("Costo Diario:");
		lblNewLabel_3.setBounds(17, 109, 91, 14);
		panel_Revista.add(lblNewLabel_3);

		spnCostoDiarioRev = new JSpinner();
		spnCostoDiarioRev.setModel(new SpinnerNumberModel(new Float(0), null, null, new Float(1)));
		spnCostoDiarioRev.setBounds(93, 101, 129, 30);
		panel_Revista.add(spnCostoDiarioRev);

		JPanel panel_Publicacion = new JPanel();
		panel_Publicacion.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel_Publicacion.setBounds(17, 19, 637, 215);
		contentPanel.add(panel_Publicacion);
		panel_Publicacion.setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("ID:");
		lblNewLabel_1.setBounds(17, 64, 82, 23);
		panel_Publicacion.add(lblNewLabel_1);

		JLabel lblTitulo = new JLabel("Titulo:");
		lblTitulo.setBounds(17, 109, 82, 23);
		panel_Publicacion.add(lblTitulo);

		JLabel lblMateria = new JLabel("Materia:");
		lblMateria.setBounds(17, 157, 82, 23);
		panel_Publicacion.add(lblMateria);

		txtIdPubli = new JTextField();
		txtIdPubli.setEditable(false);
		txtIdPubli.setBounds(70, 61, 166, 29);
		//txtIdPubli.setText("L - " + Biblioteca.getInstance().genLibroId);
		panel_Publicacion.add(txtIdPubli);
		txtIdPubli.setColumns(10);

		txtTitulo = new JTextField();
		txtTitulo.setBounds(70, 106, 529, 29);
		panel_Publicacion.add(txtTitulo);
		txtTitulo.setColumns(10);

		txtMateria = new JTextField();
		txtMateria.setBounds(70, 154, 166, 29);
		panel_Publicacion.add(txtMateria);
		txtMateria.setColumns(10);

		JLabel lblNewLabel = new JLabel("Informaci\u00F3n General");
		lblNewLabel.setBounds(17, 19, 249, 23);
		panel_Publicacion.add(lblNewLabel);

		JLabel lblCantidadDeEjemplares = new JLabel("Cantidad de Ejemplares:");
		lblCantidadDeEjemplares.setBounds(330, 157, 146, 23);
		panel_Publicacion.add(lblCantidadDeEjemplares);

		spnCantEjemplares = new JSpinner();
		spnCantEjemplares.setBounds(475, 155, 124, 27);
		panel_Publicacion.add(spnCantEjemplares);

		JLabel lblNewLabel_5 = new JLabel("Costo Diario:");
		lblNewLabel_5.setBounds(17, 109, 91, 14);
		panel_Libro.add(lblNewLabel_5);

		spnCostoDiarioLib = new JSpinner();
		spnCostoDiarioLib.setModel(new SpinnerNumberModel(new Float(0), null, null, new Float(1)));
		spnCostoDiarioLib.setBounds(93, 101, 129, 30);
		panel_Libro.add(spnCostoDiarioLib);

		JLabel lblAutor = new JLabel("Autor:");
		lblAutor.setBounds(17, 42, 82, 23);
		panel_Libro.add(lblAutor);

		JLabel lblEditorial = new JLabel("Editorial:");
		lblEditorial.setBounds(415, 42, 82, 23);
		panel_Libro.add(lblEditorial);

		txtEditorial = new JTextField();
		txtEditorial.setColumns(10);
		txtEditorial.setBounds(475, 39, 124, 29);
		panel_Libro.add(txtEditorial);

		txtAutorLibro = new JTextField();
		txtAutorLibro.setColumns(10);
		txtAutorLibro.setBounds(70, 38, 300, 30);
		panel_Libro.add(txtAutorLibro);

		JLabel lblNewLabel_4 = new JLabel("Costo Diario:");
		lblNewLabel_4.setBounds(17, 109, 91, 14);
		panel_Articulo.add(lblNewLabel_4);

		JSpinner spnCostoDiarioArt = new JSpinner();
		spnCostoDiarioArt.setModel(new SpinnerNumberModel(new Float(0), null, null, new Float(1)));
		spnCostoDiarioArt.setBounds(93, 101, 129, 30);
		panel_Articulo.add(spnCostoDiarioArt);

		JLabel label_1 = new JLabel("Autor:");
		label_1.setBounds(17, 42, 82, 23);
		panel_Articulo.add(label_1);

		JLabel lblrbitro = new JLabel("\u00C1rbitro:");
		lblrbitro.setBounds(415, 42, 82, 23);
		panel_Articulo.add(lblrbitro);

		txtArbitro = new JTextField();
		txtArbitro.setColumns(10);
		txtArbitro.setBounds(475, 39, 124, 29);
		panel_Articulo.add(txtArbitro);

		txtAutorArticulo = new JTextField();
		txtAutorArticulo.setColumns(10);
		txtAutorArticulo.setBounds(70, 38, 300, 30);
		panel_Articulo.add(txtAutorArticulo);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton btnRegistrar = new JButton("Registrar");
				btnRegistrar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
							Publicacion p1 = null;
							String titulo = txtTitulo.getText();
							String materia = txtMateria.getText();
							int cant = (int)spnCantEjemplares.getValue();

							if(rbArticulo.isSelected()) {
								String arbitro = txtArbitro.getText();
								String autor = txtAutorArticulo.getText();
								float costoDiario = (float)spnCostoDiarioArt.getValue();
								p1 = new Articulo(titulo, materia, arbitro, autor, cant, costoDiario);
								Biblioteca.getInstance().insertarPublicacion(p1);
								clean();
								txtArbitro.setText("");
								txtAutorArticulo.setText("");
								JOptionPane.showMessageDialog(null, "Operación exitosa", "Información de ingreso", JOptionPane.INFORMATION_MESSAGE);
							}

							if(rbRevista.isSelected()) {
								int anio = (int)spnAnioRev.getValue();
								int numero = (int)spnNumeroRev.getValue();
								float costoDiario = (float)spnCostoDiarioRev.getValue();
								p1 = new Revista(titulo, materia, anio, numero, cant, costoDiario);
								Biblioteca.getInstance().insertarPublicacion(p1);
								clean();
								//txtArbitro.setText("");
								//txtAutorLibro.setText("");
								JOptionPane.showMessageDialog(null, "Operación exitosa", "Información de ingreso", JOptionPane.INFORMATION_MESSAGE);
							}

							if(rbLibro.isSelected()) {
								String editorial = txtEditorial.getText();
								String autorLibro = txtAutorLibro.getText();
								float costoDiario = (float)spnCostoDiarioLib.getValue();
								p1 = new Libro(titulo, materia, editorial, autorLibro, cant, costoDiario);
								Biblioteca.getInstance().insertarPublicacion(p1);
								clean();
								txtEditorial.setText("");
								txtAutorLibro.setText("");
								JOptionPane.showMessageDialog(null, "Operación exitosa", "Información de ingreso", JOptionPane.INFORMATION_MESSAGE);
							}
							//ind++;
					}

				});
				btnRegistrar.setActionCommand("OK");
				buttonPane.add(btnRegistrar);
				getRootPane().setDefaultButton(btnRegistrar);
			}
			{
				JButton cancelButton = new JButton("Cancelar");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dispose();
					}
				});
				cancelButton.setActionCommand("btnCancelar");
				buttonPane.add(cancelButton);
			}
		}
		loadPublicacion();
	}

	private void clean() {
		for(Publicacion publi : Biblioteca.getInstance().getMisPublicaciones())
		{
			if(publi instanceof Libro) {
				//Libro libro = Biblioteca.getInstance().buscarLibroById(publi.getId());
				txtIdPubli.setText("L - " + Biblioteca.getInstance().genLibroId);
				txtTitulo.setText("");
				txtMateria.setText("");
				txtEditorial.setText("");
				txtAutorLibro.setText("");
				spnCantEjemplares.setValue(new Integer(0));
				spnCostoDiarioLib.setValue(0.0f);
			}
			if(publi instanceof Articulo) {
				//Articulo articulo = Biblioteca.getInstance().buscarArticuloById(publi.getId());
				txtIdPubli.setText("A - " + Biblioteca.getInstance().genArticuloId);
				txtTitulo.setText("");
				txtMateria.setText("");
				txtArbitro.setText("");
				txtAutorArticulo.setText("");
				spnCantEjemplares.setValue(new Integer(0));
				spnCostoDiarioLib.setValue(0.0f);
			}
			if(publi instanceof Revista) {
				//Revista revista = Biblioteca.getInstance().buscarRevistaById(publi.getId());
				txtIdPubli.setText("R - " + Biblioteca.getInstance().genRevistaId);
				txtTitulo.setText("");
				txtMateria.setText("");
				spnAnioRev.setValue(new Integer(0));
				spnNumeroRev.setValue(new Integer(0));
				spnCantEjemplares.setValue(new Integer(0));
				spnCostoDiarioLib.setValue(0.0f);
			}
		}
	}

	public void loadPublicacion() {
		for(Publicacion publi : Biblioteca.getInstance().getMisPublicaciones())
		{
			if(publi instanceof Libro) {
				Libro libro = Biblioteca.getInstance().buscarLibroById(publi.getId());
				txtIdPubli.setText("L - " + libro.getId());
				txtTitulo.setText(libro.getTitulo());
				txtMateria.setText(libro.getMateria());
				txtEditorial.setText(libro.getEditorial());
				txtAutorLibro.setText(libro.getAutor());
				spnCantEjemplares.setValue(new Integer(libro.getCantEjemplares()));
				spnCostoDiarioLib.setValue(new Float(libro.getCostoDiario()));
			}
			if(publi instanceof Articulo) {
				Articulo articulo = Biblioteca.getInstance().buscarArticuloById(publi.getId());
				txtIdPubli.setText("A - " + articulo.getId());
				txtTitulo.setText(articulo.getTitulo());
				txtMateria.setText(articulo.getMateria());
				txtArbitro.setText(articulo.getArbitro());
				txtAutorArticulo.setText(articulo.getAutor());
				spnCantEjemplares.setValue(new Integer(articulo.getCantEjemplares()));
				spnCostoDiarioLib.setValue(new Float(articulo.getCostoDiario()));
			}
			if(publi instanceof Revista) {
				Revista revista = Biblioteca.getInstance().buscarRevistaById(publi.getId());
				txtIdPubli.setText("R - " + revista.getId());
				txtTitulo.setText(revista.getTitulo());
				txtMateria.setText(revista.getMateria());
				spnAnioRev.setValue(new Integer(revista.getAnio()));
				spnNumeroRev.setValue(new Integer(revista.getNumero()));
				spnCantEjemplares.setValue(new Integer(revista.getCantEjemplares()));
				spnCostoDiarioLib.setValue(new Float(revista.getCostoDiario()));
			}
		}
	}


}
