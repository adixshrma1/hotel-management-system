package com.receptionOptions;

import javax.swing.*;

import com.jdbc.ConnectionFactory;
import com.menu.Reception;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class Checkout extends JFrame implements ActionListener{
	
	Choice idNumber;
	JTextField roomTf, checkinTf, checkoutTf;
	JButton getDataBtn, checkoutBtn, backBtn;
	
	public Checkout(){
		this.getContentPane().setBackground(Color.white);
		this.setTitle("Checkout");
		this.setBounds(300, 200, 800,400);
		this.setLayout(null);
		
		JLabel heading = new JLabel("Checkout");
		heading.setBounds(100, 20, 100, 30);
		heading.setForeground(Color.blue);
		heading.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.add(heading);
		
		// Customer ID
		JLabel idLb = new JLabel("Customer ID: ");
		idLb.setBounds(30, 80, 100, 20);
		this.add(idLb);
		
		idNumber = new Choice();
		idNumber.setBounds(150, 80, 150, 25);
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
		
		
		// tick img
		ImageIcon tickIcon = new ImageIcon(ClassLoader.getSystemResource("icons/tick.png"));
		Image i1 = tickIcon.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
		JLabel tickLb = new JLabel(new ImageIcon(i1));
		tickLb.setBounds(300, 80, 20, 20);
		this.add(tickLb);
		
		// room number
		JLabel roomLb = new JLabel("Room Number: ");
		roomLb.setBounds(30, 130, 100, 30);
		this.add(roomLb);
		
		roomTf = new JTextField();
		roomTf.setBounds(150, 130, 150, 30);
		roomTf.setEditable(false);
		this.add(roomTf);
		
		// checkin 
		JLabel checkinLb = new JLabel("Checkin Time: ");
		checkinLb.setBounds(30, 180, 100, 30);
		this.add(checkinLb);
		
		checkinTf = new JTextField();
		checkinTf.setBounds(150, 180, 150, 30);
		checkinTf.setEditable(false);
		this.add(checkinTf);
		
		// checkout
		JLabel checkoutLb = new JLabel("Checkout Time: ");
		checkoutLb.setBounds(30, 230, 100, 30);
		this.add(checkoutLb);
		
		Date date = new Date();
		checkoutTf = new JTextField("" + date);
		checkoutTf.setBounds(150, 230, 150, 30);
		checkoutTf.setEditable(false);
		this.add(checkoutTf);
		
		// buttons
		getDataBtn = new JButton("Get Data");
		getDataBtn.setBackground(Color.black);
		getDataBtn.setForeground(Color.white);
		getDataBtn.setBounds(30, 280, 90, 30);
		getDataBtn.addActionListener(this);
		this.add(getDataBtn);
		
		checkoutBtn = new JButton("Checkout");
		checkoutBtn.setBackground(Color.black);
		checkoutBtn.setForeground(Color.white);
		checkoutBtn.setBounds(130, 280, 90, 30);
		checkoutBtn.addActionListener(this);
		this.add(checkoutBtn);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(230, 280, 90, 30);
		backBtn.addActionListener(this);
		this.add(backBtn);
		
		// side img
		ImageIcon checkoutIcon = new ImageIcon(ClassLoader.getSystemResource("icons/checkin.jpg"));
		Image i2 = checkoutIcon.getImage().getScaledInstance(400, 250, Image.SCALE_DEFAULT);
		JLabel checkoutImg = new JLabel(new ImageIcon(i2));
		checkoutImg.setBounds(350, 50, 400, 250);
		this.add(checkoutImg);
		
		
		this.setVisible(true);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == getDataBtn) {
			String idNum = idNumber.getSelectedItem();
			
			String query = "select * from customer where number = '"+idNum+"' ";
			
			ConnectionFactory connF = new ConnectionFactory();
			try {
				ResultSet rs = connF.stmt.executeQuery(query);
				
				while(rs.next()) {
					System.out.println(rs.getString("room_no"));
					roomTf.setText(rs.getString("room_no"));
					checkinTf.setText(rs.getString("checkin"));
				}
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		} else if(e.getSource() == checkoutBtn) {
			String idNum = idNumber.getSelectedItem();
			String roomNo = roomTf.getText();
			
			String query1 = "update room set available = 'available' where roomNo = '"+roomNo+"' ";
			
			String query2 = "delete from customer where number = '"+idNum+"' ";
			
			ConnectionFactory connF = new ConnectionFactory();
			try {
				connF.stmt.executeUpdate(query1);
				connF.stmt.executeUpdate(query2);
				
				JOptionPane.showMessageDialog(null, "Checkout Successful");
				
				this.dispose();
				new Reception();
			} catch(SQLException e1) {
				e1.printStackTrace();
			}
		}
		
		else {
			this.dispose();
			new Reception();
		}
		
	}
	
	public static void main(String[] args) {
		new Checkout();
	}

}
