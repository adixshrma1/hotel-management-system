package com.hms;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import com.auth.LoginPage;

public class HotelManagementSystem extends JFrame implements ActionListener{
	
	public HotelManagementSystem(){
		this.setTitle("Hotel Management System");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 1366, 565);	// combination of setLocation() and setSize()
		this.setLayout(null);
		this.setResizable(false);
		
		ImageIcon homeIcon = new ImageIcon(ClassLoader.getSystemResource("icons/HomeIcon.jpg"));
		JLabel imageLabel = new JLabel(homeIcon);	// we can pass icon here instead of using .setIcon()
		imageLabel.setBounds(0, 0, 1366, 565);
		this.add(imageLabel);
		
		JLabel text = new JLabel("Hotel Management System");
		imageLabel.add(text);
		text.setBounds(50, 420, 800, 90);
		text.setFont(new Font("serif", Font.PLAIN, 55));
		text.setForeground(Color.white);
		
		JButton nextBtn = new JButton("Next");
		imageLabel.add(nextBtn);
		nextBtn.setBounds(1150, 450, 150, 50);
		nextBtn.setBackground(Color.white);
		nextBtn.setFont(new Font("san serif", Font.PLAIN, 24));
		nextBtn.setFocusable(false);
		nextBtn.addActionListener(this);
		

		this.setVisible(true);
		
//		while(true) {
//			text.setVisible(false);
//			try {
//				Thread.sleep(500);
//			} catch (InterruptedException e) {
//				e.printStackTrace();
//			}
//			text.setVisible(true);
//			try {
//				Thread.sleep(500);
//			} catch (InterruptedException e) {
//				e.printStackTrace();
//			}
//		}
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// if there is only one actionListener, then there is no need to use e.getSource()
		this.dispose();		// close current frame. ( tutor used setVisible(false) )
		new LoginPage();
	}
	
	public static void main(String[] args) {
		new HotelManagementSystem();
	}

	

}
