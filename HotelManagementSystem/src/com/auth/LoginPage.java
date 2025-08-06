package com.auth;

import javax.swing.*;

import com.hms.Dashboard;
import com.hms.HotelManagementSystem;
import com.jdbc.ConnectionFactory;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginPage extends JFrame implements ActionListener{
	
	JTextField usernameField;
	JPasswordField passwordField;
	JButton submitBtn, cancelBtn;
	
	public LoginPage(){
		this.setTitle("Login Page");
//		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setBackground(Color.white);
		this.setBounds(400, 150, 600, 250);
		this.setLayout(null);
		
		JLabel usernameLabel = new JLabel("Username: ");
		usernameLabel.setBounds(40, 20, 100, 30);
		this.add(usernameLabel);
		
		JLabel passwordLabel = new JLabel("Password: ");
		passwordLabel.setBounds(40, 70, 100, 30);
		this.add(passwordLabel);
		
		usernameField = new JTextField();
		usernameField.setBounds(150, 20, 150, 30);
		this.add(usernameField);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(150, 70, 150, 30);
		this.add(passwordField);
		
		submitBtn = new JButton("Submit");
		submitBtn.setBounds(40, 120, 100, 30);
		submitBtn.setBackground(Color.black);
		submitBtn.setForeground(Color.white);
		submitBtn.addActionListener(this);
		this.add(submitBtn);
		
		cancelBtn = new JButton("Cancel");
		cancelBtn.setBounds(150, 120, 100, 30);
		cancelBtn.setBackground(Color.black);
		cancelBtn.setForeground(Color.white);
		cancelBtn.addActionListener(this);
		this.add(cancelBtn);
		
		ImageIcon userImg = new ImageIcon(ClassLoader.getSystemResource("icons/userImg.jpg"));
		Image resizeUserImg = userImg.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
		
		JLabel userImgLabel = new JLabel(new ImageIcon(resizeUserImg));	// it does not support Image Object. that's why.
		userImgLabel.setBounds(350, 10, 200, 200);
		this.add(userImgLabel);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == submitBtn) {
			String username = usernameField.getText();
			String password = new String(passwordField.getPassword());	// getPassword() returns char[] for security.
			
			ConnectionFactory connF = new ConnectionFactory();
			
			String query = "select * from login where username = '" + username + "' and password ='" + password + "';";
		
			try {
				ResultSet rs = connF.stmt.executeQuery(query);
			
				if(rs.next()) {
					this.dispose();
					new Dashboard();
				}else {
					JOptionPane.showMessageDialog(null, "invalid username or password");
				}
				
				connF.stmt.close();
				connF.conn.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
		} else if(e.getSource() == cancelBtn) {
			this.dispose();
			new HotelManagementSystem();
		}
		
	}
	
	public static void main(String[] args) {
		new LoginPage();
	}

	
}
