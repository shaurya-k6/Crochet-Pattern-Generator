package Capstone;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFormattedTextField;
import javax.swing.JTextArea;
import javax.swing.JRadioButton;

public class HeadbandFinal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField gaugeWidth;
	private JTextField textField_2;
	private JTextField textField_1;
	private JTextField textField_3;
	private JButton btnNewButton;
	private JLabel lblPattern;
	private JTextArea textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HeadbandFinal frame = new HeadbandFinal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public HeadbandFinal() {
		setTitle("✮ Headband Pattern ✮");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		gaugeWidth = new JTextField();
		gaugeWidth.setBounds(26, 45, 83, 26);
		contentPane.add(gaugeWidth);
		gaugeWidth.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("width of gauge");
		lblNewLabel.setBounds(31, 26, 116, 16);
		contentPane.add(lblNewLabel);
		
		JLabel gaugeLength = new JLabel("length of gauge");
		gaugeLength.setBounds(31, 76, 116, 16);
		contentPane.add(gaugeLength);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(26, 95, 83, 26);
		contentPane.add(textField_2);
		
		JLabel circumference = new JLabel("circumference of head");
		circumference.setBounds(31, 133, 153, 16);
		contentPane.add(circumference);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(26, 152, 83, 26);
		contentPane.add(textField_1);
		
		JLabel Thickness = new JLabel("thickness of headband");
		Thickness.setBounds(31, 190, 181, 16);
		contentPane.add(Thickness);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(26, 209, 83, 26);
		contentPane.add(textField_3);
		
		JRadioButton sc = new JRadioButton("single crochet");
		sc.setBounds(26, 264, 141, 23);
		contentPane.add(sc);
		
		JRadioButton hdc = new JRadioButton("half double crochet");
		hdc.setBounds(26, 287, 186, 23);
		contentPane.add(hdc);
		
		JRadioButton dc = new JRadioButton("double crochet");
		dc.setBounds(26, 309, 141, 23);
		contentPane.add(dc);
		
		btnNewButton = new JButton("Generate!");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent argO) {
				
				double width, length, circumference, thickness;
				int stitch = 1;
				
				try {
					width = Double.parseDouble(gaugeWidth.getText());
					length = Double.parseDouble(textField_2.getText());
					circumference = Double.parseDouble(textField_1.getText());
					thickness = Double.parseDouble(textField_3.getText());
					
					
					if(sc.isSelected()) {
						stitch = 1;
					} else if (hdc.isSelected()) {
						stitch = 2;
					} else if (dc.isSelected()) {
						stitch = 3;
					}
					
					
					Headband headband = new Headband(width, length, circumference, thickness, stitch);
					textField.setText(headband.pattern());
					
					
				} catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Please enter a number");
				}
			}
		});
		btnNewButton.setForeground(Color.BLACK);
		btnNewButton.setFont(new Font("BubbleGum", Font.PLAIN, 17));
		btnNewButton.setBackground(Color.WHITE);
		btnNewButton.setBounds(26, 344, 117, 62);
		contentPane.add(btnNewButton);
		
		lblPattern = new JLabel("Pattern:");
		lblPattern.setBounds(270, 26, 116, 16);
		contentPane.add(lblPattern);
		
		textField = new JTextArea();
		textField.setForeground(Color.BLACK);
		textField.setBackground(new Color(237, 238, 238));
		textField.setColumns(10);
		textField.setBounds(270, 45, 495, 264);
		contentPane.add(textField);
		
		JLabel radio = new JLabel("stitch type");
		radio.setBounds(31, 247, 181, 16);
		contentPane.add(radio);
		
		
	}
}
