package visual;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import logico.Biblioteca;

public class VerReportes extends JDialog {

	private final JPanel contentPanel = new JPanel();

	public VerReportes() {
		setTitle("Panel de Estadísticas y Reportes");
		setBounds(100, 100, 600, 400);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 15));
		

		JLabel lblTitulo = new JLabel("Resumen de Actividad de la Biblioteca");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitulo.setForeground(new Color(0, 51, 102));
		contentPanel.add(lblTitulo, BorderLayout.NORTH);
		

		JPanel panelDashboard = new JPanel();
		panelDashboard.setBackground(new Color(245, 245, 250));
		panelDashboard.setLayout(new GridLayout(2, 1, 0, 15)); 
		contentPanel.add(panelDashboard, BorderLayout.CENTER);
		
	
		JPanel cardProrroga = new JPanel();
		cardProrroga.setBackground(Color.WHITE);
		TitledBorder borderProrroga = new TitledBorder(new LineBorder(new Color(52, 152, 219), 2), "Tipo de Publicación Más Prorrogada", TitledBorder.LEADING, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(41, 128, 185));
		cardProrroga.setBorder(borderProrroga);
		cardProrroga.setLayout(new BorderLayout());
		
		String masProrrogada = Biblioteca.getInstance().tipoPubMasProrrogada();
		JLabel lblResultProrroga = new JLabel(masProrrogada);
		lblResultProrroga.setHorizontalAlignment(SwingConstants.CENTER);
		lblResultProrroga.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblResultProrroga.setForeground(new Color(46, 204, 113)); 
		cardProrroga.add(lblResultProrroga, BorderLayout.CENTER);
		
		panelDashboard.add(cardProrroga);
		
	
		JPanel cardMorosa = new JPanel();
		cardMorosa.setBackground(Color.WHITE);
		TitledBorder borderMorosa = new TitledBorder(new LineBorder(new Color(231, 76, 60), 2), "Tipo de Publicación con Mayor Índice de Mora (Retrasos)", TitledBorder.LEADING, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(192, 57, 43));
		cardMorosa.setBorder(borderMorosa);
		cardMorosa.setLayout(new BorderLayout());
		
		String masMorosa = Biblioteca.getInstance().tipoPubMasMorosa();
		JLabel lblResultMorosa = new JLabel(masMorosa);
		lblResultMorosa.setHorizontalAlignment(SwingConstants.CENTER);
		lblResultMorosa.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblResultMorosa.setForeground(new Color(231, 76, 60)); 
		cardMorosa.add(lblResultMorosa, BorderLayout.CENTER);
		
		panelDashboard.add(cardMorosa);
		
	
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		JButton btnCerrar = new JButton("Cerrar Panel");
		btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnCerrar.setBackground(new Color(52, 73, 94));
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFocusPainted(false);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		buttonPane.add(btnCerrar);
	}
}