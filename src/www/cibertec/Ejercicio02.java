package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio02 {

	private JFrame frmLibreria;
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
					Ejercicio02 window = new Ejercicio02();
					window.frmLibreria.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibreria = new JFrame();
		frmLibreria.setTitle("libreria");
		frmLibreria.setBounds(100, 100, 450, 300);
		frmLibreria.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreria.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("marca");
		lblNewLabel.setBounds(10, 10, 44, 12);
		frmLibreria.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("cantidad");
		lblNewLabel_1.setBounds(10, 46, 44, 12);
		frmLibreria.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro."}));
		comboBox.setBounds(85, 6, 96, 20);
		frmLibreria.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(85, 40, 96, 18);
		frmLibreria.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("procesar");
		btnNewButton.setBounds(313, 6, 84, 20);
		frmLibreria.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("borrar");
		btnNewButton_1.setBounds(313, 42, 84, 20);
		frmLibreria.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 68, 416, 185);
		frmLibreria.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
}
