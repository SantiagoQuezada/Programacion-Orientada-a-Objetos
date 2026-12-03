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
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import logico.Puerto;

public class ReporteIngresos extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblMontoTotal;

	public ReporteIngresos() {
		setTitle("Reporte Financiero");
		setBounds(100, 100, 450, 250);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(245, 245, 250));
		contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		TitledBorder titledBorder = new TitledBorder(new LineBorder(new Color(46, 204, 113), 2), "Ingresos Totales Acumulados", TitledBorder.CENTER, TitledBorder.TOP, null, new Color(39, 174, 96));
		titledBorder.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
		panel.setBorder(titledBorder);
		contentPanel.add(panel, BorderLayout.CENTER);
		panel.setLayout(new BorderLayout(0, 0));
		
		lblMontoTotal = new JLabel("$ 0.00");
		lblMontoTotal.setHorizontalAlignment(SwingConstants.CENTER);
		lblMontoTotal.setFont(new Font("Segoe UI", Font.BOLD, 40));
		lblMontoTotal.setForeground(new Color(46, 204, 113)); 
		panel.add(lblMontoTotal, BorderLayout.CENTER);
		
		JPanel buttonPane = new JPanel();
		buttonPane.setBackground(new Color(245, 245, 250));
		buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
		getContentPane().add(buttonPane, BorderLayout.SOUTH);
		
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
		btnCerrar.setBackground(new Color(231, 76, 60)); 
		btnCerrar.setForeground(Color.WHITE);
		btnCerrar.setFocusPainted(false);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		buttonPane.add(btnCerrar);
		
		cargarTotal();
	}

	private void cargarTotal() {
		double total = Puerto.getInstance().calcularTotalIngresos();
		lblMontoTotal.setText(String.format("$ %.2f", total));
	}
}