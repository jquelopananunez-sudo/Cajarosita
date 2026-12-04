package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio01 {

	private JFrame frmMochilaJhoriQuelopana;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmMochilaJhoriQuelopana.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMochilaJhoriQuelopana = new JFrame();
		frmMochilaJhoriQuelopana.setTitle("mochila jhori quelopana");
		frmMochilaJhoriQuelopana.setBounds(100, 100, 450, 300);
		frmMochilaJhoriQuelopana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochilaJhoriQuelopana.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("cantidad");
		lblNewLabel.setBounds(20, 76, 44, 12);
		frmMochilaJhoriQuelopana.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("modelo");
		lblNewLabel_1.setBounds(20, 36, 44, 12);
		frmMochilaJhoriQuelopana.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sherman ", "Faguo", "Aldo ", "Suburban", "", "", ""}));
		comboBox.setBounds(74, 32, 96, 20);
		frmMochilaJhoriQuelopana.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(74, 73, 96, 18);
		frmMochilaJhoriQuelopana.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("procesar");
		btnNewButton.setBounds(342, 32, 84, 20);
		frmMochilaJhoriQuelopana.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("limpiar");
		btnNewButton_1.setBounds(342, 72, 84, 20);
		frmMochilaJhoriQuelopana.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 104, 416, 149);
		frmMochilaJhoriQuelopana.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
}
