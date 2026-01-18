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

public class SweaterFinal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JTextField textField;
	private JLabel gaugeLength;
	private JTextField textField_1;
	private JLabel lblLengthOfBody;
	private JTextField textField_2;
	private JLabel lblLengthOfShoulder;
	private JTextField textField_3;
	private JLabel lblDepthOfNeckline;
	private JTextField textField_4;
	private JLabel lblWidthOfNeckline;
	private JTextField textField_5;
	private JLabel lblSleeveLengthFrom;
	private JTextField textField_6;
	private JLabel lblCircumferenceOfThe;
	private JTextField textField_7;
	private JButton btnNewButton;
	private JLabel lblPattern;
	private JTextArea textField_8;
	private JLabel radio;
	private JRadioButton sc;
	private JRadioButton hdc;
	private JRadioButton dc;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SweaterFinal frame = new SweaterFinal();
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
	public SweaterFinal() {
		setTitle("✮ Sweater Pattern ✮");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1000, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("width of gauge");
		lblNewLabel.setBounds(31, 27, 116, 16);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(26, 46, 83, 26);
		contentPane.add(textField);
		
		gaugeLength = new JLabel("length of gauge");
		gaugeLength.setBounds(31, 77, 116, 16);
		contentPane.add(gaugeLength);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(26, 96, 83, 26);
		contentPane.add(textField_1);
		
		lblLengthOfBody = new JLabel("length of body from shoulder");
		lblLengthOfBody.setBounds(31, 134, 205, 16);
		contentPane.add(lblLengthOfBody);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(26, 153, 83, 26);
		contentPane.add(textField_2);
		
		lblLengthOfShoulder = new JLabel("length of shoulder to shoulder ");
		lblLengthOfShoulder.setBounds(31, 191, 205, 16);
		contentPane.add(lblLengthOfShoulder);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(26, 210, 83, 26);
		contentPane.add(textField_3);
		
		lblDepthOfNeckline = new JLabel("depth of neckline");
		lblDepthOfNeckline.setBounds(31, 248, 205, 16);
		contentPane.add(lblDepthOfNeckline);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(26, 267, 83, 26);
		contentPane.add(textField_4);
		
		lblWidthOfNeckline = new JLabel("width of neckline");
		lblWidthOfNeckline.setBounds(31, 305, 205, 16);
		contentPane.add(lblWidthOfNeckline);
		
		textField_5 = new JTextField();
		textField_5.setColumns(10);
		textField_5.setBounds(26, 324, 83, 26);
		contentPane.add(textField_5);
		
		lblSleeveLengthFrom = new JLabel("sleeve length from bottom of shoulder");
		lblSleeveLengthFrom.setBounds(31, 362, 243, 16);
		contentPane.add(lblSleeveLengthFrom);
		
		textField_6 = new JTextField();
		textField_6.setColumns(10);
		textField_6.setBounds(26, 381, 83, 26);
		contentPane.add(textField_6);
		
		lblCircumferenceOfThe = new JLabel("circumference of the arm at the widest point");
		lblCircumferenceOfThe.setBounds(31, 419, 280, 16);
		contentPane.add(lblCircumferenceOfThe);
		
		textField_7 = new JTextField();
		textField_7.setColumns(10);
		textField_7.setBounds(26, 438, 83, 26);
		contentPane.add(textField_7);
		
		sc = new JRadioButton("single crochet");
		sc.setBounds(26, 493, 141, 23);
		contentPane.add(sc);
		
		hdc = new JRadioButton("half double crochet");
		hdc.setBounds(26, 516, 186, 23);
		contentPane.add(hdc);
		
		dc = new JRadioButton("double crochet");
		dc.setBounds(26, 538, 141, 23);
		contentPane.add(dc);
		
		btnNewButton = new JButton("Generate!");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent argO) {
				
				double width, length, bodyWidth, bodyLength, neckDepth, neckWidth, sleeveLength, sleeveWidth;
				int stitch = 1;
				try {
					width = Double.parseDouble(textField.getText());
					length = Double.parseDouble(textField_1.getText());
					bodyWidth = Double.parseDouble(textField_2.getText());
					bodyLength = Double.parseDouble(textField_3.getText());
					neckDepth = Double.parseDouble(textField_4.getText());
					neckWidth = Double.parseDouble(textField_5.getText());
					sleeveLength = Double.parseDouble(textField_6.getText());
					sleeveWidth = Double.parseDouble(textField_7.getText());
					
					if(sc.isSelected()) {
						stitch = 1;
					} else if (hdc.isSelected()) {
						stitch = 2;
					} else if (dc.isSelected()) {
						stitch = 3;
					}
					
					Sweater sweater = new Sweater(width, length, bodyWidth, bodyLength, neckDepth, neckWidth, sleeveLength, sleeveWidth, stitch);
					textField_8.setText(sweater.pattern());
					
					
				} catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Please enter a number");
				}
				
				
			}
		});
		btnNewButton.setForeground(Color.BLACK);
		btnNewButton.setFont(new Font("BubbleGum", Font.PLAIN, 17));
		btnNewButton.setBackground(Color.WHITE);
		btnNewButton.setBounds(26, 573, 117, 62);
		contentPane.add(btnNewButton);
		
		lblPattern = new JLabel("Pattern:");
		lblPattern.setBounds(428, 27, 537, 16);
		contentPane.add(lblPattern);
		
		textField_8 = new JTextArea();
		textField_8.setForeground(Color.BLACK);
		textField_8.setColumns(10);
		textField_8.setBackground(new Color(237, 238, 238));
		textField_8.setBounds(428, 46, 537, 492);
		contentPane.add(textField_8);
		
		radio = new JLabel("stitch type");
		radio.setBounds(31, 476, 181, 16);
		contentPane.add(radio);
		
		
	}

}
