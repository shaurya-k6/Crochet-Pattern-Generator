package Capstone;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import java.awt.Font;
import java.awt.Color;

public class Window {

	private JFrame frmPatternGenerator;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Window window = new Window();
					window.frmPatternGenerator.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Window() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmPatternGenerator = new JFrame();
		frmPatternGenerator.setTitle("✮ Pattern Generator ✮");
		frmPatternGenerator.setBounds(100, 100, 450, 300);
		frmPatternGenerator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmPatternGenerator.getContentPane().setLayout(null);
		
		JButton btnNewButton_1 = new JButton("Headband");
		btnNewButton_1.setForeground(Color.BLACK);
		btnNewButton_1.setBackground(Color.PINK);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// create new window that displays the user input and prints the pattern.
				HeadbandFinal headband = new HeadbandFinal();
				headband.setVisible(true);
			}
		});
		btnNewButton_1.setFont(new Font("BubbleGum", Font.PLAIN, 17));
		btnNewButton_1.setBounds(38, 104, 117, 62);
		frmPatternGenerator.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Scarf");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// create new window that displays the user input and prints the pattern.
				ScarfFinal scarf = new ScarfFinal();
				scarf.setVisible(true);
			}
		});
		btnNewButton_1_1.setBackground(Color.PINK);
		btnNewButton_1_1.setFont(new Font("BubbleGum", Font.PLAIN, 17));
		btnNewButton_1_1.setBounds(167, 104, 117, 62);
		frmPatternGenerator.getContentPane().add(btnNewButton_1_1);
		
		JButton btnNewButton_1_2 = new JButton("Sweater");
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// create new window that displays the user input and prints the pattern.
				SweaterFinal sweater = new SweaterFinal();
				sweater.setVisible(true);
			}
		});
		btnNewButton_1_2.setFont(new Font("BubbleGum", Font.PLAIN, 17));
		btnNewButton_1_2.setBounds(296, 104, 117, 62);
		frmPatternGenerator.getContentPane().add(btnNewButton_1_2);
	}
}
