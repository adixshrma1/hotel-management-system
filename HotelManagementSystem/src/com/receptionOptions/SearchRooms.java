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

public class SearchRooms extends JFrame implements ActionListener {
	
	JTable table;
	DefaultTableModel model;
	
	JComboBox<String> bedCombo;
	JCheckBox isAvailable;
	JButton submitBtn, backBtn;

	public SearchRooms() {
		this.setTitle("Search Room");
		this.setBounds(250, 200, 1000, 600);
		this.getContentPane().setBackground(Color.white);
		this.setLayout(null);

		// heading
		JLabel heading = new JLabel("Search for Room");
		heading.setFont(new Font("Tahoma", Font.PLAIN, 20));
		heading.setBounds(400, 30, 200, 30);
		this.add(heading);
		
		// bed type
		JLabel bedLb = new JLabel("Bed Type: ");
		bedLb.setBounds(50, 100, 100, 20);
		this.add(bedLb);
		
		String[] bedOptions = {"Single", "Double"};
		bedCombo = new JComboBox<String>(bedOptions);
		bedCombo.setBackground(Color.white);
		bedCombo.setBounds(150, 100, 150, 25);
		this.add(bedCombo);
		
		// available
		isAvailable = new JCheckBox("Only display available");
		isAvailable.setBackground(Color.white);
		isAvailable.setBounds(650, 100, 150, 25);
		this.add(isAvailable);
		
		// submit btn
		submitBtn = new JButton("Submit");
		submitBtn.setForeground(Color.white);
		submitBtn.setBackground(Color.black);
		submitBtn.setBounds(350, 515, 100, 30);
		submitBtn.addActionListener(this);
		this.add(submitBtn);
		
		
		// table
		model = new DefaultTableModel();
		table = new JTable(model);

		try {
			ConnectionFactory connF = new ConnectionFactory();
			String query = "select * from room";

			ResultSet rs = connF.stmt.executeQuery(query);

			ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();
			
			// setting own column names.
			String[] colNames = { "Room Number", "Bed Type", "Clean", "Available", "Price" };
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
			String bedType = (String) bedCombo.getSelectedItem();
			
			try {
				String query;
				if(isAvailable.isSelected()) {
					query = "select * from room where bedType = '" + bedType + "' and available = 'available' ";
				}else {
					query = "select * from room where bedType = '" + bedType + "' ";	
				}
				
				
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
		new SearchRooms();
	}

}
