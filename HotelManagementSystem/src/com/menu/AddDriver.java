package com.menu;

import javax.swing.*;

import com.jdbc.ConnectionFactory;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class AddDriver extends JFrame implements ActionListener{
	JButton addDriverBtn, cancelBtn;
	JTextField nameTf, ageTf, carCompanyTf, carModelTf, locationTf;
	JComboBox<String> genderCombo, availableCombo;
	
	public AddDriver(){
		this.getContentPane().setBackground(Color.white);
		this.setTitle("Add Drivers");
		this.setBounds(280, 200, 980, 470);
		this.setLayout(null);
		
		// heading
		JLabel heading = new JLabel("Add Driver");
		heading.setFont(new Font("Tahoma", Font.BOLD, 18));
		heading.setBounds(150, 10, 200, 20);
		this.add(heading);
		
		// name
		JLabel nameLb = new JLabel("Name");
		nameLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		nameLb.setBounds(60, 50, 150, 30);
		this.add(nameLb);
		
		nameTf = new JTextField();
		nameTf.setBounds(200, 50, 150, 30);
		this.add(nameTf);
		
		// age
		JLabel ageLb = new JLabel("Age");
		ageLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		ageLb.setBounds(60, 90, 150, 30);
		this.add(ageLb);
				
		ageTf = new JTextField();
		ageTf.setBounds(200, 90, 150, 30);
		this.add(ageTf);
		
		// gender
		JLabel genderLb = new JLabel("Gender");
		genderLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		genderLb.setBounds(60, 130, 150, 30);
		this.add(genderLb);
		
		String[] genderOptions = {"Male", "Female"};
		genderCombo = new JComboBox<String>(genderOptions);
		genderCombo.setBackground(Color.white);
		genderCombo.setBounds(200, 130, 150, 30);
		this.add(genderCombo);
		
		// car company
		JLabel carCompanyLb = new JLabel("Car Company");
		carCompanyLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		carCompanyLb.setBounds(60, 170, 150, 30);
		this.add(carCompanyLb);
		
		carCompanyTf = new JTextField();
		carCompanyTf.setBounds(200, 170, 150, 30);
		this.add(carCompanyTf);
		
		// car model
		JLabel carModelLb = new JLabel("Car Model");
		carModelLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		carModelLb.setBounds(60, 210, 150, 30);
		this.add(carModelLb);
		
		carModelTf = new JTextField();
		carModelTf.setBounds(200, 210, 150, 30);
		this.add(carModelTf);
		
		// available
		JLabel availableLb = new JLabel("Available");
		availableLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		availableLb.setBounds(60, 250, 150, 30);
		this.add(availableLb);
		
		String[] availableOptions = {"Available", "Busy"};
		availableCombo = new JComboBox<String>(availableOptions);
		availableCombo.setBackground(Color.white);
		availableCombo.setBounds(200, 250, 150, 30);
		this.add(availableCombo);
		
		// Location
		JLabel locationLb = new JLabel("Location");
		locationLb.setFont(new Font("Tahoma", Font.PLAIN, 18));
		locationLb.setBounds(60, 290, 150, 30);
		this.add(locationLb);
		
		locationTf = new JTextField();
		locationTf.setBounds(200, 290, 150, 30);
		this.add(locationTf);
		
		
		// add driver button
		addDriverBtn = new JButton("Add Driver");
		addDriverBtn.setBackground(Color.black);
		addDriverBtn.setForeground(Color.white);
		addDriverBtn.setBounds(60, 350, 130, 30);
		addDriverBtn.addActionListener(this);
		this.add(addDriverBtn);
		
		// cancel button
		cancelBtn = new JButton("Cancel");
		cancelBtn.setBackground(Color.black);
		cancelBtn.setForeground(Color.white);
		cancelBtn.setBounds(200, 350, 130, 30);
		cancelBtn.addActionListener(this);
		this.add(cancelBtn);
		
		ImageIcon driverImg = new ImageIcon(ClassLoader.getSystemResource("icons/driverImg.jpg"));
		Image i1 = driverImg.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
		JLabel driverImgLb = new JLabel(new ImageIcon(i1));
		driverImgLb.setBounds(400, 50, 500, 300);
		this.add(driverImgLb);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == addDriverBtn) {
			String name = nameTf.getText();
			String age = ageTf.getText();
			String gender = (String) genderCombo.getSelectedItem();
			String carCompany = carCompanyTf.getText();
			String carModel = carModelTf.getText();
			String available = (String) availableCombo.getSelectedItem();
			String location = locationTf.getText();
			
			ConnectionFactory connF = new ConnectionFactory();
			
			String query = "Insert into driver(name, age, gender, car_company, car_model, available, location) "
							+ "values ('" + name + "', '" + age + "', '" + gender + "', '" 
							+ carCompany + "', '" + carModel + "', '" + available + "', '" + location +"');";
			
			try {
				int rowsAffected = connF.stmt.executeUpdate(query);
				System.out.println("Rows Affected " + rowsAffected);
				
				JOptionPane.showMessageDialog(null, "Driver added Successfully.");
				this.dispose();
				
				connF.stmt.close();
				connF.conn.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}else if(e.getSource() == cancelBtn) {
			this.dispose();
		}
		
	}
	
	public static void main(String[] args) {
		new AddDriver();
	}



}
