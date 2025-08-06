package com.receptionOptions;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.jdbc.ConnectionFactory;
import com.menu.Reception;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class PickupService extends JFrame implements ActionListener {
	
	JTable table;
	DefaultTableModel model;
	
	Choice carChoice;

	JButton submitBtn, backBtn;

	public PickupService() {
		this.setTitle("Pickup Service");
		this.setBounds(250, 200, 1000, 600);
		this.getContentPane().setBackground(Color.white);
		this.setLayout(null);

		// heading
		JLabel heading = new JLabel("Pickup Service");
		heading.setFont(new Font("Tahoma", Font.PLAIN, 20));
		heading.setBounds(400, 30, 200, 30);
		this.add(heading);
		
		// car type
		JLabel carTypeLb = new JLabel("Type of Car: ");
		carTypeLb.setBounds(50, 100, 100, 20);
		this.add(carTypeLb);
		
		carChoice = new Choice();
		carChoice.setBounds(150, 100, 150, 30);
		this.add(carChoice);
		
		try {
			String query = "select car_model from driver";
			ConnectionFactory connF = new ConnectionFactory();
			
			ResultSet rs = connF.stmt.executeQuery(query);
			
			while(rs.next()) {
				carChoice.add(rs.getString("car_model"));
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}

		
		// table
		model = new DefaultTableModel();
		table = new JTable(model);

		try {
			ConnectionFactory connF = new ConnectionFactory();
			String query = "select * from driver";

			ResultSet rs = connF.stmt.executeQuery(query);

			ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();
			
			// setting own column names.
			String[] colNames = { "ID", "Name", "Age", "Gender", "Car Company", "Car Model", "Available", "Location" };
			for (int i = 0; i < columnCount; i++) {
				model.addColumn(colNames[i]);
			}

			// add rows
			while (rs.next()) {
				Object[] row = new Object[columnCount];
				for (int i = 1; i <= columnCount; i++) {
					row[i - 1] = rs.getObject(i);
				}
				model.addRow(row);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		JScrollPane tablePane = new JScrollPane(table);
		tablePane.setBounds(0, 200, 1000, 300);
		this.add(tablePane);
		
		// submit btn
		submitBtn = new JButton("Submit");
		submitBtn.setForeground(Color.white);
		submitBtn.setBackground(Color.black);
		submitBtn.setBounds(350, 515, 100, 30);
		submitBtn.addActionListener(this);
		this.add(submitBtn);
	
		// back btn
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(550, 515, 100, 30);
		backBtn.addActionListener(this);
		this.add(backBtn);

		this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == submitBtn) {
			String carModel = carChoice.getSelectedItem();
			try {
				String query = "select * from driver where car_model = '"+ carModel +"' ";
				
				
				ConnectionFactory connF = new ConnectionFactory();
				ResultSet rs = connF.stmt.executeQuery(query);
				
				ResultSetMetaData metaData = rs.getMetaData();
				int columnCount = metaData.getColumnCount();
				
				// removing previous entries.
				model.setRowCount(0);
				// add rows
				while (rs.next()) {
					Object[] row = new Object[columnCount];
					for (int i = 1; i <= columnCount; i++) {
						row[i - 1] = rs.getObject(i);
					}
					model.addRow(row);
				}
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		} else {
			this.dispose();
			new Reception();
		}
	}

	public static void main(String[] args) {
		new PickupService();
	}

}
