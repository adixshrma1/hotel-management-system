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

public class ShowDepartments extends JFrame implements ActionListener{

	JButton backBtn;
	
	public ShowDepartments(){
		this.getContentPane().setBackground(Color.white);
		this.setTitle("Show Departments");
		this.setLayout(null);
		this.setBounds(450, 200, 600, 500);
		
		DefaultTableModel model = new DefaultTableModel();
		JTable table = new JTable(model);
		
		try {
			ConnectionFactory connF = new ConnectionFactory();
			String query = "select * from department";
			
			ResultSet rs = connF.stmt.executeQuery(query);
			
			// setting column names
			ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();
			
			// to add column names from table.
//			for(int i=1; i<= columnCount; i++) {
//				model.addColumn(metaData.getColumnName(i));
//			}
			
			// to add your own column name.
			model.addColumn("Department Name");
			model.addColumn("Budget");
			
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
		tablePane.setBounds(0, 0, 600, 400);
		this.add(tablePane);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(250, 415, 100, 30);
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
		new ShowDepartments();
	}

}
