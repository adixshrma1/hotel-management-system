package com.menu;

import javax.swing.*;

import com.jdbc.ConnectionFactory;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class AddEmployee extends JFrame implements ActionListener{
	
	JTextField nameField, ageField, salaryField, phoneField, emailField, aadharField;
	JRadioButton rbMale, rbFemale;
	JComboBox<String> jobCb;
	JButton submitBtn;
	
	public AddEmployee(){
		this.getContentPane().setBackground(Color.white);
		this.setBounds(350, 200, 850, 540);
		this.setTitle("Add Employee Form");
		this.setLayout(null);
		
		JLabel nameLabel = new JLabel("Name: ");
		nameLabel.setBounds(60,30,120,30);
		nameLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		this.add(nameLabel);
		
		nameField = new JTextField();
		nameField.setBounds(200,30,150,30);
		this.add(nameField);
		
		JLabel ageLabel = new JLabel("Age: ");
		ageLabel.setBounds(60,80,120,30);
		ageLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		this.add(ageLabel);
		
		ageField = new JTextField();
		ageField.setBounds(200,80,150,30);
		this.add(ageField);

		JLabel genderLabel = new JLabel("Gender: ");
		genderLabel.setBounds(60,130,120,30);
		genderLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		this.add(genderLabel);
		
		rbMale = new JRadioButton("Male");
		rbMale.setBounds(200,130,70,30);
		rbMale.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rbMale.setBackground(Color.white);
		
		rbFemale = new JRadioButton("Female");
		rbFemale.setBounds(270,130,70,30);
		rbFemale.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rbFemale.setBackground(Color.white);
		
		ButtonGroup genderGroup = new ButtonGroup();
		genderGroup.add(rbMale);
		genderGroup.add(rbFemale);
		this.add(rbMale);
		this.add(rbFemale);
		
		JLabel jobLabel = new JLabel("Select Job: ");
		jobLabel.setBounds(60,180,120,30);
		jobLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		this.add(jobLabel);
		
		String[] jobs = {"Front Desk Clerk", "Porters", "HouseKeeping",
				"Kitchen Staff", "Room Service", "Chef",
				"Waiter/Waitress", "Manager", "Accountant"};
		jobCb = new JComboBox<String>(jobs);
		jobCb.setBounds(200, 180, 150, 30);
		jobCb.setFont(new Font("Tahoma", Font.PLAIN, 14));
		jobCb.setBackground(Color.white);
		this.add(jobCb);
		
		JLabel salaryLabel = new JLabel("Salary: ");
		salaryLabel.setBounds(60,230,120,30);
		salaryLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		this.add(salaryLabel);
		
		salaryField = new JTextField();
		salaryField.setBounds(200,230,150,30);
		this.add(salaryField);
		
		JLabel phoneLabel = new JLabel("Phone No.: ");
		phoneLabel.setBounds(60,280,120,30);
		phoneLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		this.add(phoneLabel);
		
		phoneField = new JTextField();
		phoneField.setBounds(200,280,150,30);
		this.add(phoneField);
		
		JLabel emailLabel = new JLabel("Email: ");
		emailLabel.setBounds(60,330,120,30);
		emailLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		this.add(emailLabel);
		
		emailField = new JTextField();
		emailField.setBounds(200,330,150,30);
		this.add(emailField);
		
		JLabel aadharLabel = new JLabel("Aadhar No.");
		aadharLabel.setBounds(60,380,120,30);
		aadharLabel.setFont(new Font("Tahome", Font.PLAIN, 17));
		this.add(aadharLabel);
		
		aadharField = new JTextField();
		aadharField.setBounds(200,380,150,30);
		this.add(aadharField);
		
		submitBtn = new JButton("Submit");
		submitBtn.setBackground(Color.black);
		submitBtn.setForeground(Color.white);
		submitBtn.setBounds(200,430,120,30);
		submitBtn.addActionListener(this);
		this.add(submitBtn);
		
		ImageIcon empImg = new ImageIcon(ClassLoader.getSystemResource("icons/employees.jpg"));
		Image i1 = empImg.getImage().getScaledInstance(450, 450, Image.SCALE_DEFAULT);
		ImageIcon resizeEmpImg = new ImageIcon(i1);
		
		JLabel imgLabel = new JLabel(resizeEmpImg);
		imgLabel.setBounds(380, 60, 450, 350);
		this.add(imgLabel);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String name = nameField.getText();
		String age = ageField.getText();
		String salary = salaryField.getText();
		String phone = phoneField.getText();
		String email = emailField.getText();
		String aadhar = aadharField.getText();
		
		String gender = null;
		if(rbMale.isSelected()) {
			gender = "Male";
		} else if(rbFemale.isSelected()) {
			gender = "Female";
		}
		
		String job = (String) jobCb.getSelectedItem();
		
		// Validation
		if(name.equals("")) {
			JOptionPane.showMessageDialog(null, "Name cant't be empty");
			return;
		} else if(age.equals("")) {
			JOptionPane.showMessageDialog(null, "Age cant't be empty");
			return;
		} else if(salary.equals("")) {
			JOptionPane.showMessageDialog(null, "Salary cant't be empty");
			return;
		} else if(phone.equals("")) {
			JOptionPane.showMessageDialog(null, "Phone No. cant't be empty");
			return;
		} else if(email.equals("")) {
			JOptionPane.showMessageDialog(null, "Email cant't be empty");
			return;
		} else if(aadhar.equals("")) {
			JOptionPane.showMessageDialog(null, "Aadhar cant't be empty");
			return;
		} else if(gender.equals("")) {
			JOptionPane.showMessageDialog(null, "Gender cant't be empty");
			return;
		} else if(job.equals("")) {
			JOptionPane.showMessageDialog(null, "Job cant't be empty");
			return;
		}
		
		ConnectionFactory connF = new ConnectionFactory();
		
		String query = "insert into employee(name, age, salary, phone, email, aadhar, gender, job) values (' " + name + "', '" + age +"', '" + salary + "', '" + phone + "', '" + email + "', '" + aadhar + "', '" + gender +"', '" + job + "');";
	
		try {
			int rowAffected = connF.stmt.executeUpdate(query);
			System.out.println("Success, Rows affected: " + rowAffected);
			
			JOptionPane.showMessageDialog(null, "Employee added successfully");
			this.dispose();
			
			connF.stmt.close();
			connF.conn.close();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		new AddEmployee();
	}

	
}
