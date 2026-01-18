package Capstone;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JRadioButton;

public class ScarfFinal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField;
	private JTextField textField_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ScarfFinal frame = new ScarfFinal();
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
	public ScarfFinal() {
		setTitle("✮ Scarf Pattern ✮");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("width of gauge");
		lblNewLabel_1.setBounds(32, 27, 116, 16);
		contentPane.add(lblNewLabel_1);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(27, 46, 83, 26);
		contentPane.add(textField_1);
		
		JLabel gaugeLength = new JLabel("length of gauge");
		gaugeLength.setBounds(32, 77, 116, 16);
		contentPane.add(gaugeLength);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(27, 96, 83, 26);
		contentPane.add(textField_2);
		
		JLabel lblWidthOfScarf = new JLabel("width of scarf");
		lblWidthOfScarf.setBounds(32, 134, 116, 16);
		contentPane.add(lblWidthOfScarf);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(27, 153, 83, 26);
		contentPane.add(textField);
		
		JLabel lblLengthOfScarf = new JLabel("length of scarf");
		lblLengthOfScarf.setBounds(32, 191, 116, 16);
		contentPane.add(lblLengthOfScarf);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(27, 210, 83, 26);
		contentPane.add(textField_3);
		
		JTextArea textField_4 = new JTextArea();
		textField_4.setForeground(Color.BLACK);
		textField_4.setColumns(10);
		textField_4.setBackground(new Color(237, 238, 238));
		textField_4.setBounds(269, 46, 495, 264);
		contentPane.add(textField_4);
		
		JRadioButton sc = new JRadioButton("single crochet");
		sc.setBounds(27, 265, 141, 23);
		contentPane.add(sc);
		
		JRadioButton hdc = new JRadioButton("half double crochet");
		hdc.setBounds(27, 288, 186, 23);
		contentPane.add(hdc);
		
		JRadioButton dc = new JRadioButton("double crochet");
		dc.setBounds(27, 310, 141, 23);
		contentPane.add(dc);
		
		JButton btnNewButton = new JButton("Generate!");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent argO) {
				
				double gaugeWidth, gaugeLength, width, length;
				int stitch = 1;
				
				try {
					gaugeWidth = Double.parseDouble(textField.getText());
					gaugeLength = Double.parseDouble(textField_1.getText());
					width = Double.parseDouble(textField_2.getText());
					length = Double.parseDouble(textField_3.getText());
					
					
					if(sc.isSelected()) {
						stitch = 1;
					} else if (hdc.isSelected()) {
						stitch = 2;
					} else if (dc.isSelected()) {
						stitch = 3;
					}
					
					Scarf scarf = new Scarf(gaugeWidth, gaugeLength, length, width, stitch);
					textField_4.setText(scarf.pattern());
					
					
				} catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Please enter a number");
				}
				
			}
		});
		btnNewButton.setForeground(Color.BLACK);
		btnNewButton.setFont(new Font("BubbleGum", Font.PLAIN, 17));
		btnNewButton.setBackground(Color.WHITE);
		btnNewButton.setBounds(27, 345, 117, 62);
		contentPane.add(btnNewButton);
		
		JLabel lblPattern = new JLabel("Pattern:");
		lblPattern.setBounds(269, 27, 116, 16);
		contentPane.add(lblPattern);
		
		JLabel radio = new JLabel("stitch type");
		radio.setBounds(32, 248, 181, 16);
		contentPane.add(radio);
		
		
		
		
	}

}
