package com.menu;

import javax.swing.*;

import com.jdbc.ConnectionFactory;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class AddRooms extends JFrame implements ActionListener{
	
	JButton addRoom, cancel;
	JTextField roomNoTf, priceTf;
	JComboBox<String> availableCombo, cleanCombo, bedCombo;
	
	public AddRooms(){
		this.getContentPane().setBackground(Color.white);
		this.setTitle("Add Rooms");
		this.setBounds(300, 200, 940, 470);
		this.setLayout(null);
		
		JLabel heading = new JLabel("Add Rooms");
		heading.setFont(new Font("Tahoma", Font.BOLD, 18));
		heading.setBounds(150, 20, 200, 20);
		this.add(heading);
		
		JLabel roomNoLb = new JLabel("Room No");
		roomNoLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		roomNoLb.setBounds(60, 80, 150, 30);
		this.add(roomNoLb);
		
		roomNoTf = new JTextField();
		roomNoTf.setBounds(200, 80, 150, 30);
		this.add(roomNoTf);
		
		JLabel availableLb = new JLabel("Available");
		availableLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		availableLb.setBounds(60, 130, 150, 30);
		this.add(availableLb);
		
		String[] availableOptions = {"available", "unavailable"};
		availableCombo = new JComboBox<String>(availableOptions);
		availableCombo.setBackground(Color.white);
		availableCombo.setBounds(200, 130, 150, 30);
		this.add(availableCombo);
		
		JLabel cleanLb = new JLabel("Clean Status");
		cleanLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		cleanLb.setBounds(60, 180, 150, 30);
		this.add(cleanLb);
		
		String[] cleanOptions = {"Clean", "Not Clean"};
		cleanCombo = new JComboBox<String>(cleanOptions);
		cleanCombo.setBackground(Color.white);
		cleanCombo.setBounds(200, 180, 150, 30);
		this.add(cleanCombo);
		
		JLabel priceLb = new JLabel("Price");
		priceLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		priceLb.setBounds(60, 230, 150, 30);
		this.add(priceLb);
		
		priceTf = new JTextField();
		priceTf.setBounds(200, 230, 150, 30);
		this.add(priceTf);
		
		JLabel bedTypeLb = new JLabel("Bed Type");
		bedTypeLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		bedTypeLb.setBounds(60, 280, 150, 30);
		this.add(bedTypeLb);
		
		String[] bedOptions = {"Single", "Double"};
		bedCombo = new JComboBox<String>(bedOptions);
		bedCombo.setBackground(Color.white);
		bedCombo.setBounds(200, 280, 150, 30);
		this.add(bedCombo);
		
		addRoom = new JButton("Add Room");
		addRoom.setBackground(Color.black);
		addRoom.setForeground(Color.white);
		addRoom.setBounds(60, 350, 130, 30);
		addRoom.addActionListener(this);
		this.add(addRoom);
		
		cancel = new JButton("Cancel");
		cancel.setBackground(Color.black);
		cancel.setForeground(Color.white);
		cancel.setBounds(200, 350, 130, 30);
		cancel.addActionListener(this);
		this.add(cancel);
		
		ImageIcon roomImg = new ImageIcon(ClassLoader.getSystemResource("icons/roomImg.jpg"));
		JLabel roomImgLb = new JLabel(roomImg);
		roomImgLb.setBounds(400, 50, 500, 300);
		this.add(roomImgLb);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == addRoom) {
			String roomNo = roomNoTf.getText();
			String price = priceTf.getText();
			String bedType = (String) bedCombo.getSelectedItem();
			String clean = (String) cleanCombo.getSelectedItem();
			String available = (String) availableCombo.getSelectedItem();
			
			ConnectionFactory connF = new ConnectionFactory();
			
			String query = "Insert into room values ('" + roomNo + "', '" + bedType + "', '" 
							+ clean + "', '" + available + "', '" + price + "');";
			
			try {
				int rowsAffected = connF.stmt.executeUpdate(query);
				System.out.println("Rows Affected " + rowsAffected);
				
				JOptionPane.showMessageDialog(null, "Room added Successfully.");
				this.dispose();
				
				connF.stmt.close();
				connF.conn.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}else if(e.getSource() == cancel) {
			this.dispose();
		}
		
	}
	
	public static void main(String[] args) {
		new AddRooms();
	}

	
}
