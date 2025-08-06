package com.receptionOptions;

import javax.swing.*;

import com.jdbc.ConnectionFactory;
import com.menu.Reception;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class AddCustomer extends JFrame implements ActionListener{
	
	Font labelFont = new Font("Roboto", Font.PLAIN, 18);
	JComboBox<String> idCombo;
	JTextField numberTf, nameTf, countryTf, checkinTf, depositTf;
	JRadioButton rMale, rFemale;
	Choice roomChoice;
	JButton addBtn, backBtn;
	
	public AddCustomer(){
		this.setBounds(350, 200, 800, 550);
		this.setTitle("Add Customer");
		this.getContentPane().setBackground(Color.white);
		this.setLayout(null);
		
		// heading
		JLabel heading = new JLabel("New Customer Form");
		heading.setBounds(100, 20, 300, 30);
		heading.setFont(new Font("Roboto", Font.BOLD, 20));
		this.add(heading);
		
		// ID
		JLabel idLb = new JLabel("ID Type");
		idLb.setFont(labelFont);
		idLb.setBounds(35, 80, 100, 20);
		this.add(idLb);
		
		String[] idOptions = {"Aadhar Card", "Passport", "Driving Licence", "Voter ID card"};
		idCombo = new JComboBox<String>(idOptions);
		idCombo.setBackground(Color.white);
		idCombo.setBounds(200, 80, 150, 25);
		this.add(idCombo);
		
		// number
		JLabel numberLb = new JLabel("ID Number");
		numberLb.setFont(labelFont);
		numberLb.setBounds(35, 120, 100, 20);
		this.add(numberLb);
		
		numberTf = new JTextField();
		numberTf.setBounds(200, 120, 150, 25);
		this.add(numberTf);
		
		// name
		JLabel nameLb = new JLabel("Name");
		nameLb.setFont(labelFont);
		nameLb.setBounds(35, 160, 100, 20);
		this.add(nameLb);
		
		nameTf = new JTextField();
		nameTf.setBounds(200, 160, 150, 25);
		this.add(nameTf);
		
		// gender
		JLabel genderLb = new JLabel("Gender");
		genderLb.setFont(labelFont);
		genderLb.setBounds(35, 200, 100, 20);
		this.add(genderLb);
		
		rMale = new JRadioButton("Male");
		rMale.setBackground(Color.white);
		rMale.setBounds(200, 200, 60, 25);
		this.add(rMale);
		
		rFemale = new JRadioButton("Female");
		rFemale.setBackground(Color.white);
		rFemale.setBounds(270, 200, 70, 25);
		this.add(rFemale);
		
		ButtonGroup genderGrp = new ButtonGroup();
		genderGrp.add(rMale);
		genderGrp.add(rFemale);
		
		// Country
		JLabel countryLb = new JLabel("Country");
		countryLb.setFont(labelFont);
		countryLb.setBounds(35, 240, 100, 20);
		this.add(countryLb);
		
		countryTf = new JTextField();
		countryTf.setBounds(200, 240, 150, 25);
		this.add(countryTf);
		
		// allocate room number
		JLabel roomLb = new JLabel("Allocate Room");
		roomLb.setFont(labelFont);
		roomLb.setBounds(35, 280, 150, 20);
		this.add(roomLb);
		
		roomChoice = new Choice();
		// getting room number from database
		try {
			ConnectionFactory connF = new ConnectionFactory();
			String query = "select roomNo from room where available='available';";
			ResultSet rs = connF.stmt.executeQuery(query);
			while(rs.next()) {
				roomChoice.add(rs.getString(1));	// adding room numbers.
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		roomChoice.setBounds(200, 280, 150, 25);
		this.add(roomChoice);
		
		// check-in time
		JLabel timeLb = new JLabel("Check-in time");
		timeLb.setFont(labelFont);
		timeLb.setBounds(35, 320, 150, 20);
		this.add(timeLb);
		
		Date date = new Date();
		
		checkinTf = new JTextField("" + date);
		checkinTf.setBounds(200, 320, 150, 25);
		checkinTf.setEditable(false);
		this.add(checkinTf);
		
		// deposit
		JLabel depositLb = new JLabel("Deposit");
		depositLb.setFont(labelFont);
		depositLb.setBounds(35, 360, 150, 20);
		this.add(depositLb);
		
		depositTf = new JTextField();
		depositTf.setBounds(200, 360, 150, 25);
		this.add(depositTf);
		
		addBtn = new JButton("Add");
		addBtn.setBackground(Color.black);
		addBtn.setForeground(Color.white);
		addBtn.setBounds(50, 410, 120, 30);
		addBtn.addActionListener(this);
		this.add(addBtn);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(180, 410, 120, 30);
		backBtn.addActionListener(this);
		this.add(backBtn);
		
		ImageIcon customerImg = new ImageIcon(ClassLoader.getSystemResource("icons/customer.png"));
		Image i1 = customerImg.getImage().getScaledInstance(300, 400, Image.SCALE_DEFAULT);		// scaled img
		JLabel customerImgLb = new JLabel(new ImageIcon(i1));
		customerImgLb.setBounds(400, 50, 300, 400);
		this.add(customerImgLb);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == addBtn) {
			String id = (String) idCombo.getSelectedItem();
			String number = numberTf.getText();
			String name = nameTf.getText();
			String gender = null;
			
			if(rMale.isSelected()) {
				gender = "Male";
			}else if(rFemale.isSelected()) {
				gender = "Female";
			}
			
			String country = countryTf.getText();
			String roomNo = roomChoice.getSelectedItem();
			String checkin = checkinTf.getText();
			String deposit = depositTf.getText();
			
			ConnectionFactory connF = new ConnectionFactory();
			
			String queryToInsert = "insert into customer values ('"+name+"', '"+gender+"', '"+id+"', '"
							+number+"', '"+country+"', '"+roomNo+"', '"+checkin+"', '"+deposit+"'); ";
			
			String queryToUpdate = "update room set available = 'occupied' where roomNo='"+ roomNo +"'; ";
			try {
				connF.stmt.executeUpdate(queryToInsert);
				connF.stmt.executeUpdate(queryToUpdate);
				
				JOptionPane.showMessageDialog(null, "Customer added successfully");
				this.setVisible(false);
				new Reception();
				
				connF.stmt.close();
				connF.conn.close();
			} catch(SQLException e1) {
				e1.printStackTrace();
			}
		}else if(e.getSource() == backBtn){
			this.setVisible(false);
			new Reception();
		}
	}
	
	public static void main(String[] args) {
		new AddCustomer();
	}
	
}
