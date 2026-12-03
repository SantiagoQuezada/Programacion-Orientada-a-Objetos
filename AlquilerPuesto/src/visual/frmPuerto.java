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
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class frmPuerto extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Dimension dim;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmPuerto frame = new frmPuerto();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public frmPuerto() {
		setTitle("Gestión de Alquiler de Puestos - Puerto");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 500);
		
		dim = getToolkit().getScreenSize();
		setSize(dim.width, dim.height - 45);
		setLocationRelativeTo(null);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnAlquileres = new JMenu("Alquileres");
		mnAlquileres.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnAlquileres);
		
		JMenuItem mntmRegistrar = new JMenuItem("Registrar Alquiler");
		mntmRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirRegistro();
			}
		});
		mnAlquileres.add(mntmRegistrar);
		
		JMenuItem mntmListar = new JMenuItem("Listar Alquileres");
		mntmListar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirListado();
			}
		});
		mnAlquileres.add(mntmListar);
		
		JMenu mnReportes = new JMenu("Reportes");
		mnReportes.setFont(new Font("Segoe UI", Font.BOLD, 14));
		menuBar.add(mnReportes);
		
		JMenuItem mntmIngresos = new JMenuItem("Ingresos Totales");
		mntmIngresos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReporteIngresos rep = new ReporteIngresos();
				rep.setModal(true);
				rep.setVisible(true);
			}
		});
		mnReportes.add(mntmIngresos);
		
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
		
		JLabel lblTitulo = new JLabel("Sistema de Gestión Portuaria");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
		lblTitulo.setForeground(new Color(0, 51, 102));
		lblTitulo.setBounds(0, centerY - 100, dim.width, 50);
		panel.add(lblTitulo);
		
		JLabel lblSubtitulo = new JLabel("Control de Amarres y Facturación");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
		lblSubtitulo.setForeground(new Color(100, 100, 100));
		lblSubtitulo.setBounds(0, centerY - 50, dim.width, 30);
		panel.add(lblSubtitulo);
		
		int btnWidth = 220;
		int btnHeight = 65;
		int gap = 40;
		int btnRegX = centerX - btnWidth - (gap / 2);
		int btnListX = centerX + (gap / 2);
		int btnY = centerY + 30;
		
		JButton btnAccesoReg = new JButton("Nuevo Alquiler");
		btnAccesoReg.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirRegistro();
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
		
		JButton btnAccesoList = new JButton("Ver Listado");
		btnAccesoList.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirListado();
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
	
	private void abrirRegistro() {
		RegAlquiler reg = new RegAlquiler(null); 
		reg.setModal(true);
		reg.setVisible(true);
	}
	
	private void abrirListado() {
		ListarAlquileres list = new ListarAlquileres();
		list.setModal(true);
		list.setVisible(true);
	}
}