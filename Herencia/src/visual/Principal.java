package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import logico.Biblioteca;

public class Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Dimension dim;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal frame = new Principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Principal() {
		setTitle("Sistema de Gestión de Biblioteca");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		
	
		dim = getToolkit().getScreenSize();
		setSize(dim.width, dim.height - 45);
		setLocationRelativeTo(null);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		

		JMenu mnPublicacion = new JMenu("Publicación");
		mnPublicacion.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnPublicacion);
		
		JMenuItem mntmRegistrarPub = new JMenuItem("Registrar Publicación");
		mntmRegistrarPub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegPublicacion regPub = new RegPublicacion();
				regPub.setModal(true);
				regPub.setVisible(true);
			}
		});
		mnPublicacion.add(mntmRegistrarPub);
		
		JMenuItem mntmListarPub = new JMenuItem("Listar Publicaciones");
		mntmListarPub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListPublicaciones listPub = new ListPublicaciones();
				listPub.setModal(true);
				listPub.setVisible(true);
			}
		});
		mnPublicacion.add(mntmListarPub);
		
	
		JMenu mnClientes = new JMenu("Clientes");
		mnClientes.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnClientes);
		
		JMenuItem mntmRegistrarCliente = new JMenuItem("Registrar Cliente");
		mntmRegistrarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirRegistroCliente();
			}
		});
		mnClientes.add(mntmRegistrarCliente);
		
		JMenuItem mntmListarClientes = new JMenuItem("Listar Clientes");
		mntmListarClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirListadoClientes();
			}
		});
		mnClientes.add(mntmListarClientes);
	
		JMenu mnPrestamo = new JMenu("Préstamo");
		mnPrestamo.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnPrestamo);
		
		JMenuItem mntmRegistrarPrestamo = new JMenuItem("Registrar Préstamo");
		mntmRegistrarPrestamo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegPrestamo regPres = new RegPrestamo();
				regPres.setModal(true);
				regPres.setVisible(true);
			}
		});
		mnPrestamo.add(mntmRegistrarPrestamo);
		
		
	
		
		JMenuItem mntmPrestamosCliente = new JMenuItem("Gestión por Cliente (Devoluciones y Prórrogas)");
		mntmPrestamosCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListPrestamosCliente listCl = new ListPrestamosCliente();
				listCl.setModal(true);
				listCl.setVisible(true);
			}
		});
		mnPrestamo.add(mntmPrestamosCliente);

	
		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnReportes);
		
		JMenuItem mntmEstadisticas = new JMenuItem("Ver Estadísticas");
		mntmEstadisticas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String masProrrogada = Biblioteca.getInstance().tipoPubMasProrrogada();
				String masMorosa = Biblioteca.getInstance().tipoPubMasMorosa();
				
			
				String mensaje = "<html><body style='width: 320px; font-family: Segoe UI; padding: 10px;'>"
						+ "<h2 style='color: #2c3e50; text-align: center; margin-bottom: 5px;'>📊 Reportes de la Biblioteca</h2>"
						+ "<hr style='border: 1px solid #bdc3c7; margin-bottom: 15px;'>"
						
						+ "<div style='background-color: #f0f8ff; padding: 15px; border-left: 6px solid #3498db; margin-bottom: 15px; border-radius: 5px;'>"
						+ "<h3 style='color: #2980b9; margin: 0 0 5px 0; font-size: 15px;'>📘 Tipo Más Prorrogado</h3>"
						+ "<p style='font-size: 22px; color: #27ae60; font-weight: bold; margin: 0;'>" + masProrrogada + "</p>"
						+ "</div>"
						
						+ "<div style='background-color: #fff0f0; padding: 15px; border-left: 6px solid #e74c3c; border-radius: 5px;'>"
						+ "<h3 style='color: #c0392b; margin: 0 0 5px 0; font-size: 15px;'>⚠️ Mayor Índice de Mora</h3>"
						+ "<p style='font-size: 22px; color: #c0392b; font-weight: bold; margin: 0;'>" + masMorosa + "</p>"
						+ "<p style='font-size: 10px; color: #7f8c8d; margin: 5px 0 0 0;'>(Basado en retrasos de entrega)</p>"
						+ "</div>"
						
						+ "</body></html>";
				
			
				JOptionPane.showMessageDialog(Principal.this, mensaje, "Estadísticas del Sistema", JOptionPane.PLAIN_MESSAGE);
			}
		});
		mnReportes.add(mntmEstadisticas);


		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(240, 248, 255)); 
		panel.setBorder(new LineBorder(new Color(176, 196, 222), 2));
		contentPane.add(panel, BorderLayout.CENTER);
		panel.setLayout(null);
		
		int centerX = dim.width / 2;
		int centerY = (dim.height - 100) / 2; 
		
		JLabel lblTitulo = new JLabel("Sistema de Gestión de Biblioteca");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
		lblTitulo.setForeground(new Color(0, 51, 102));
		lblTitulo.setBounds(0, centerY - 100, dim.width, 50);
		panel.add(lblTitulo);
		
		JLabel lblSubtitulo = new JLabel("Control de Préstamos y Clientes");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
		lblSubtitulo.setForeground(new Color(100, 100, 100));
		lblSubtitulo.setBounds(0, centerY - 50, dim.width, 30);
		panel.add(lblSubtitulo);
		
		int btnWidth = 240;
		int btnHeight = 65;
		int gap = 40;
		int btnRegX = centerX - btnWidth - (gap / 2);
		int btnListX = centerX + (gap / 2);
		int btnY = centerY + 30;
		
	
		JButton btnAccesoReg = new JButton("Nuevo Préstamo");
		btnAccesoReg.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegPrestamo regPres = new RegPrestamo();
				regPres.setModal(true);
				regPres.setVisible(true);
			}
		});
		btnAccesoReg.setFont(new Font("Segoe UI", Font.BOLD, 16));
		btnAccesoReg.setBackground(new Color(46, 204, 113)); 
		btnAccesoReg.setForeground(Color.WHITE);
		btnAccesoReg.setFocusPainted(false);
		btnAccesoReg.setBorderPainted(false); 
		btnAccesoReg.setOpaque(true); 
		btnAccesoReg.setBounds(btnRegX, btnY, btnWidth, btnHeight);
		panel.add(btnAccesoReg);
		
		JButton btnAccesoList = new JButton("Gestión de Clientes");
		btnAccesoList.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirListadoClientes();
			}
		});
		btnAccesoList.setFont(new Font("Segoe UI", Font.BOLD, 16));
		btnAccesoList.setBackground(new Color(52, 152, 219)); 
		btnAccesoList.setForeground(Color.WHITE);
		btnAccesoList.setFocusPainted(false);
		btnAccesoList.setBorderPainted(false); 
		btnAccesoList.setOpaque(true); 
		btnAccesoList.setBounds(btnListX, btnY, btnWidth, btnHeight);
		panel.add(btnAccesoList);
	}
	
	
	private void abrirRegistroCliente() {
		RegCliente reg = new RegCliente(null); 
		reg.setModal(true);
		reg.setVisible(true);
	}
	
	private void abrirListadoClientes() {
		ListClientes list = new ListClientes();
		list.setModal(true);
		list.setVisible(true);
	}
}