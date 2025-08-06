package com.receptionOptions;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.jdbc.ConnectionFactory;
import com.menu.Reception;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;


public class ShowRoom extends JFrame implements ActionListener{
		
	JButton backBtn;
	
	public ShowRoom(){
		this.setTitle("Show All Rooms");
		this.setBounds(250, 200, 1050, 600);
		this.getContentPane().setBackground(Color.white);
		this.setLayout(null);
		
		// side image
		ImageIcon roomImg = new ImageIcon(ClassLoader.getSystemResource("icons/room.jpg"));
		Image i1 = roomImg.getImage().getScaledInstance(600, 600, Image.SCALE_DEFAULT);
		JLabel roomImgLb = new JLabel(new ImageIcon(i1));
		roomImgLb.setBounds(500, 0, 600, 600);
		this.add(roomImgLb);
		
		// table 
		DefaultTableModel model = new DefaultTableModel();
		JTable table = new JTable(model);
		
		try {
			ConnectionFactory connF = new ConnectionFactory();
			String query = "select * from room";
			
			ResultSet rs = connF.stmt.executeQuery(query);
			
			ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();

			// setting column names from table
//			for(int i=1; i<= columnCount; i++) {
//				model.addColumn(metaData.getColumnName(i));
//			}
			
			// setting own column names.
			String[] colNames = {"Room Number", "Bed Type", "Clean", "Available", "Price"};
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
		tablePane.setBounds(0, 0, 500, 500);
		this.add(tablePane);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(Color.black);
		backBtn.setForeground(Color.white);
		backBtn.setBounds(200, 515, 100, 30);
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
		new ShowRoom();
	}

	
}