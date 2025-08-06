package com.receptionOptions;

import javax.swing.*;

import com.jdbc.ConnectionFactory;
import com.menu.Reception;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateRoom extends JFrame implements ActionListener{

	Choice idNumber;
	JTextField nameTf, roomTf, availableTf, cleanTf;
	JButton checkBtn, updateBtn, backBtn;
	
	public UpdateRoom(){
		this.setTitle("Update Room Status");
		this.getContentPane().setBackground(Color.white);
		this.setBounds(300, 200, 980, 500);
		this.setLayout(null);
		
		// heading
		JLabel text = new JLabel("Update Room Status");
		text.setFont(new Font("Tahoma", Font.PLAIN, 20));
		text.setForeground(Color.blue);
		text.setBounds(90, 20, 250, 30);
		this.add(text);
		
		// select id number
		JLabel idLb = new JLabel("Customer ID: ");
		idLb.setBounds(30, 80, 100, 20);
		this.add(idLb);
		
		idNumber = new Choice();
		idNumber.setBounds(200, 80, 150, 20);
		this.add(idNumber);
		
		try {
			ConnectionFactory connF = new ConnectionFactory();
			ResultSet rs = connF.stmt.executeQuery("select * from customer ");
			
			while(rs.next()) {
				idNumber.add(rs.getString("number"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		// name
		JLabel nameLb = new JLabel("Name:");
		nameLb.setBounds(30, 120, 150, 25);
		this.add(nameLb);
		
		nameTf = new JTextField();
		nameTf.setEditable(false);
		nameTf.setBounds(200, 120, 150, 25);
		this.add(nameTf);
		
		// room number
		JLabel roomLb = new JLabel("Room Number");
		roomLb.setBounds(30, 160, 150, 25);
		this.add(roomLb);
		
		roomTf = new JTextField();
		roomTf.setEditable(false);
		roomTf.setBounds(200, 160, 150, 25);
		this.add(roomTf);
		
		// available
		JLabel availableLb = new JLabel("Availabe:");
		availableLb.setBounds(30, 200, 150, 25);
		this.add(availableLb);
		
		availableTf = new JTextField();
		availableTf.setBounds(200, 200, 150, 25);
		availableTf.setEditable(false);
		this.add(availableTf);
		
		// cleaning Status
		JLabel cleanLb = new JLabel("Cleaning Status:");
		cleanLb.setBounds(30, 240, 150, 25);
		this.add(cleanLb);
		
		cleanTf = new JTextField();
		cleanTf.setBounds(200, 240, 150, 25);
		this.add(cleanTf);
		
		// buttons
		checkBtn = new JButton("Check");
		checkBtn.setBackground(Color.black);
		checkBtn.setForeground(Color.white);
		checkBtn.setBounds(30, 300, 100, 30);
		checkBtn.addActionListener(this);
		this.add(checkBtn);
		
		updateBtn = new JButton("Update");
		updateBtn.setBackground(Color.black);
		updateBtn.setForeground(Color.white);
		updateBtn.setBounds(140, 300, 100, 30);
		updateBtn.addActionListener(this);
		this.add(updateBtn);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(250, 300, 100, 30);
		backBtn.addActionListener(this);
		this.add(backBtn);
		
		ImageIcon sideImg = new ImageIcon(ClassLoader.getSystemResource("icons/room2.jpg"));
		Image i1 = sideImg.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
		JLabel imgLb = new JLabel(new ImageIcon(i1));
		imgLb.setBounds(400, 50, 500, 300);
		this.add(imgLb);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == checkBtn) {
			try {
				String query = "select * from customer inner join room on customer.room_no = room.roomNo where number='"+idNumber.getSelectedItem()+"' ";
				ConnectionFactory connF = new ConnectionFactory();
				
				ResultSet rs = connF.stmt.executeQuery(query);
				
				while(rs.next()) {
					nameTf.setText(rs.getString("name"));
					roomTf.setText(rs.getString("room_no"));
					availableTf.setText(rs.getString("available"));
					cleanTf.setText(rs.getString("clean"));
				}
				
			} catch(SQLException e1) {
				e1.printStackTrace();
			}
		} else if(e.getSource() == updateBtn) {
			String cleanStatus = cleanTf.getText();
			String roomNo = roomTf.getText();
			try {
				String query = "update room set clean = '"+cleanStatus+"' where roomNo = '"+roomNo+"' ";	// pending
				
				ConnectionFactory connF = new ConnectionFactory();
				connF.stmt.executeUpdate(query);
				
				JOptionPane.showMessageDialog(null, "Data Updated Successfully");
				
				this.dispose();
				new Reception();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		} else {
			this.dispose();
			new Reception();
		}
	}

	public static void main(String[] args) {
		new UpdateRoom();
	}
}
