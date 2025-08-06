package com.receptionOptions;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.jdbc.ConnectionFactory;
import com.menu.Reception;

import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class ShowEmployees extends JFrame implements ActionListener{

	JButton backBtn;
	
	public ShowEmployees(){
		this.getContentPane().setBackground(Color.white);
		this.setTitle("Show Employees");
		this.setLayout(null);
		this.setBounds(300, 200, 1000, 500);
		
		DefaultTableModel model = new DefaultTableModel();
		JTable table = new JTable(model);
		
		try {
			ConnectionFactory connF = new ConnectionFactory();
			String query = "select * from employee";
			
			ResultSet rs = connF.stmt.executeQuery(query);
			
			// setting column names
			ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();
			
			// to add column names from table.
//			for(int i=1; i<= columnCount; i++) {
//				model.addColumn(metaData.getColumnName(i));
//			}
			
			// to add your own column name.
			String[] colNames = {"Employee ID", "Name", "Age", "Salary", "Phone No.", "Email", "Aadhar Card", "Gender", "Job"};
			for(int i=0; i < columnCount; i++) {
				model.addColumn(colNames[i]);
			}
			
			
			// add rows
			while(rs.next()) {
				Object[] row = new Object[columnCount];
				for(int i=1; i <= columnCount; i++) {
					row[i-1] = rs.getObject(i);
				}
				model.addRow(row);
			}
			
		} catch(SQLException e) {
			e.printStackTrace();
		}
		JScrollPane tablePane = new JScrollPane(table);
		tablePane.setBounds(0, 0, 1000, 400);
		this.add(tablePane);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(450, 415, 100, 30);
		backBtn.addActionListener(this);
		this.add(backBtn);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		this.dispose();
		new Reception();
	}

	public static void main(String[] args) {
		new ShowEmployees();
	}
}
