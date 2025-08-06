package com.receptionOptions;

import javax.swing.*;

import com.jdbc.ConnectionFactory;
import com.menu.Reception;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateStatusCheck extends JFrame implements ActionListener{

	Choice idNumber;
	JTextField roomTf, nameTf, checkinTf, paidTf, pendingTf;
	JButton checkBtn, updateBtn, backBtn;
	
	public UpdateStatusCheck(){
		this.setTitle("Update Status");
		this.getContentPane().setBackground(Color.white);
		this.setBounds(300, 200, 980, 500);
		this.setLayout(null);
		
		// heading
		JLabel text = new JLabel("Update Status");
		text.setFont(new Font("Tahoma", Font.PLAIN, 20));
		text.setForeground(Color.blue);
		text.setBounds(90, 20, 200, 30);
		this.add(text);
		
		// select id number
		JLabel idLb = new JLabel("ID Number: ");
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
		
		// room number
		JLabel roomLb = new JLabel("Room Number");
		roomLb.setBounds(30, 120, 150, 25);
		this.add(roomLb);
		
		roomTf = new JTextField();
		roomTf.setBounds(200, 120, 150, 25);
		roomTf.setEditable(false);
		this.add(roomTf);
		
		// name 
		JLabel nameLb = new JLabel("Name:");
		nameLb.setBounds(30, 160, 150, 25);
		this.add(nameLb);
		
		nameTf = new JTextField();
		nameTf.setBounds(200, 160, 150, 25);
		this.add(nameTf);
		
		// checkin
		JLabel checkinLb = new JLabel("Checkin Time:");
		checkinLb.setBounds(30, 200, 150, 25);
		this.add(checkinLb);
		
		checkinTf = new JTextField();
		checkinTf.setBounds(200, 200, 150, 25);
		checkinTf.setEditable(false);
		this.add(checkinTf);
		
		// amount paid
		JLabel paidLb = new JLabel("Amount Paid:");
		paidLb.setBounds(30, 240, 150, 25);
		this.add(paidLb);
		
		paidTf = new JTextField();
		paidTf.setBounds(200, 240, 150, 25);
		this.add(paidTf);
		
		// pending amount
		JLabel pendingLb = new JLabel("Amount Pending:");
		pendingLb.setBounds(30, 280, 150, 25);
		this.add(pendingLb);
		
		pendingTf = new JTextField();
		pendingTf.setBounds(200, 280, 150, 25);
		this.add(pendingTf);
		
		// buttons
		checkBtn = new JButton("Check");
		checkBtn.setBackground(Color.black);
		checkBtn.setForeground(Color.white);
		checkBtn.setBounds(30, 340, 100, 30);
		checkBtn.addActionListener(this);
		this.add(checkBtn);
		
		updateBtn = new JButton("Update");
		updateBtn.setBackground(Color.black);
		updateBtn.setForeground(Color.white);
		updateBtn.setBounds(140, 340, 100, 30);
		updateBtn.addActionListener(this);
		this.add(updateBtn);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(250, 340, 100, 30);
		backBtn.addActionListener(this);
		this.add(backBtn);
		
		ImageIcon sideImg = new ImageIcon(ClassLoader.getSystemResource("icons/transaction.jpg"));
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
					roomTf.setText(rs.getString("room_no"));
					nameTf.setText(rs.getString("name"));
					checkinTf.setText(rs.getString("checkin"));
					paidTf.setText(rs.getString("deposit"));
					
					int deposit = Integer.parseInt(rs.getString("deposit"));
					int price = Integer.parseInt(rs.getString("price"));
					int pending = price - deposit;
					
					pendingTf.setText("" + pending);
				}
				
			} catch(SQLException e1) {
				e1.printStackTrace();
			}
		} else if(e.getSource() == updateBtn) {
			String name = nameTf.getText();
			String deposit = paidTf.getText();
			idNumber.getSelectedItem();
			
			try {
				String query = "update customer set name = '"+name+"', deposit = '"+deposit+"' where number = '"+idNumber.getSelectedItem()+"' ";
				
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
		new UpdateStatusCheck();
	}
}
