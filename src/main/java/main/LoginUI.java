package main;

import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

	public LoginUI() {

		setTitle("Login");
		setSize(400, 450);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(Color.WHITE);

		// 🔹 Title
		JLabel title = new JLabel("Login");
		title.setFont(new Font("Arial", Font.BOLD, 24));
		title.setBounds(40, 20, 200, 30);
		panel.add(title);

		// 🔹 Email Label
		JLabel emailLabel = new JLabel("Email ID / Username");
		emailLabel.setBounds(40, 70, 200, 20);
		panel.add(emailLabel);

		// 🔹 Email Field
		JTextField emailField = new JTextField();
		emailField.setBounds(40, 95, 300, 35);
		panel.add(emailField);

		// 🔹 Password Label
		JLabel passLabel = new JLabel("Password");
		passLabel.setBounds(40, 140, 200, 20);
		panel.add(passLabel);

		// 🔹 Password Field
		JPasswordField passwordField = new JPasswordField();
		passwordField.setBounds(40, 165, 220, 35);
		panel.add(passwordField);

		// 🔹 Show Button
		JButton showBtn = new JButton("Show");
		showBtn.setBounds(265, 165, 75, 35);
		panel.add(showBtn);

		// 👁 Show/Hide Password
		showBtn.addActionListener(e -> {
			if (passwordField.getEchoChar() == 0) {
				passwordField.setEchoChar('*');
				showBtn.setText("Show");
			} else {
				passwordField.setEchoChar((char) 0);
				showBtn.setText("Hide");
			}
		});

		// 🔹 Forgot Password
		JLabel forgot = new JLabel("Forgot Password?");
		forgot.setForeground(Color.BLUE);
		forgot.setBounds(200, 205, 150, 20);
		panel.add(forgot);

		// 🔹 Login Button
		JButton loginBtn = new JButton("Login");
		loginBtn.setBounds(40, 240, 140, 40);
		loginBtn.setBackground(new Color(66, 133, 244));
		loginBtn.setForeground(Color.WHITE);
		panel.add(loginBtn);

		// 🔹 Stop Button
		JButton stopBtn = new JButton("Stop");
		stopBtn.setBounds(200, 240, 140, 40);
		stopBtn.setBackground(Color.RED);
		stopBtn.setForeground(Color.WHITE);
		panel.add(stopBtn);

		// ✅ Login Action
		loginBtn.addActionListener(e -> {
			String username = emailField.getText();
			String password = new String(passwordField.getPassword());

			Runnable q = () -> {
				Auto.run(username, password);
				System.out.println("Running thread...");
			};

			Thread t = new Thread(q);
			t.start();

		});

		// ✅ Stop Button Action
		stopBtn.addActionListener(e -> {

			int confirm = JOptionPane.showConfirmDialog(this, "Do you want to stop/exit?", "Confirm",
					JOptionPane.YES_NO_OPTION);

			if (confirm == JOptionPane.YES_OPTION) {
				JOptionPane.showMessageDialog(this, "Application Stopped!", "Stopped", JOptionPane.WARNING_MESSAGE);

				System.exit(0); // close app
			}
		});

		// 🔹 OTP Login
		JLabel otpLogin = new JLabel("Use OTP to Login");
		otpLogin.setForeground(new Color(66, 133, 244));
		otpLogin.setBounds(120, 300, 200, 20);
		panel.add(otpLogin);

		add(panel);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new LoginUI().setVisible(true);
		});
	}
}