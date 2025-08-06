package com.hms;

import javax.swing.*;

import com.menu.AddDriver;
import com.menu.AddEmployee;
import com.menu.AddRooms;
import com.menu.Reception;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener{
	
	public Dashboard(){
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setTitle("Taj Hotel Dashboard");
		this.setBounds(15 ,10, 1500, 800);
		this.setLayout(null);
		this.setResizable(false);
		
		ImageIcon bgImg = new ImageIcon(ClassLoader.getSystemResource("icons/DashboardBg.jpg"));
		Image i1 = bgImg.getImage().getScaledInstance(1500, 800, Image.SCALE_DEFAULT);
		ImageIcon resizeBgImg = new ImageIcon(i1);
		
		JLabel bgImgLabel = new JLabel(resizeBgImg);
		bgImgLabel.setBounds(0, 0, 1500, 800);
		this.add(bgImgLabel);
		
		JLabel text = new JLabel("THE TAJ GROUP WELCOMES YOU");
		text.setBounds(400, 80, 600, 50);
		text.setForeground(Color.white);
		text.setFont(new Font("Tahoma", Font.PLAIN, 40));
		bgImgLabel.add(text);
		
		JMenuBar mb = new JMenuBar();
		mb.setBounds(0, 0, 1500, 30);
		bgImgLabel.add(mb);
		
		JMenu hotel = new JMenu("Hotel Management");
		hotel.setForeground(Color.blue);
		mb.add(hotel);
		
		JMenuItem reception = new JMenuItem("Reception");
		reception.addActionListener(this);
		hotel.add(reception);
		
		// Menu 2
		JMenu admin = new JMenu("Admin");
		admin.setForeground(Color.red);
		mb.add(admin);
		
		JMenuItem addEmployee = new JMenuItem("Add Employees");
		addEmployee.addActionListener(this);
		admin.add(addEmployee);
		
		JMenuItem addRooms = new JMenuItem("Add Rooms");
		addRooms.addActionListener(this);
		admin.add(addRooms);
		
		JMenuItem addDrivers = new JMenuItem("Add Drivers");
		addDrivers.addActionListener(this);
		admin.add(addDrivers);
		
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// .getActionCommand() give you the text of component where you have clicked.
		if(e.getActionCommand().equals("Add Employees")) {
			new AddEmployee();
		}else if(e.getActionCommand().equals("Add Rooms")) {
			new AddRooms();
		}else if(e.getActionCommand().equals("Add Drivers")) {
			new AddDriver();
		}else if(e.getActionCommand().equals("Reception")) {
			new Reception();
		}
		
	}
	
	public static void main(String[] args) {
		new Dashboard();
	}

	
}
