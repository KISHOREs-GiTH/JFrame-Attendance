package com.attendance;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame  extends JFrame implements ActionListener{
	JTextField userField;
	JPasswordField passField;
	JButton loginBtn;
	
	public LoginFrame() {
		setTitle("Teacher Login");
		setSize(400,250);
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		JLabel userLbl = new JLabel("User Name: ");
		userLbl.setBounds(50, 60, 100, 30);
		add(userLbl);
		
		userField = new JTextField();
		userField.setBounds(150, 60, 180, 30);
		add(userField);
		
		JLabel passLbl = new JLabel("Enter ur Pass: ");
		passLbl.setBounds(50, 100, 100, 30);
		add(passLbl);
		
	    passField = new JPasswordField();
		passField.setBounds(150, 100, 180, 30);
		add(passField);
		
		loginBtn = new JButton("Login");
		loginBtn.setBounds(150, 150, 100, 30);
		loginBtn.addActionListener(this);
		add(loginBtn);
		
		setVisible(true);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String username = userField.getText();
		String pass = new String(passField.getPassword());
		
		try {
			Connection conn = DBConnection.getConnection();
			PreparedStatement pstmt = conn.prepareStatement("Select * from teacher where username =? and pass=?");
			pstmt.setString(1, username);
			pstmt.setString(2, pass);
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next()) {
				JOptionPane.showMessageDialog(this, "Login Successful");
				dispose();  // Close login window
				new DashBoardFrame().setVisible(true);  // Open dashboard

			}else {
				JOptionPane.showMessageDialog(this, "Invalid Credentials");
			}
		}
		catch(Exception err) {
			System.out.println(err);
		}
	}
	public static void main(String[] args) {
		new LoginFrame();
	}

}
