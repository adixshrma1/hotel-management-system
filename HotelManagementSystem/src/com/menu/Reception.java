package com.menu;

import javax.swing.*;

import com.auth.LoginPage;
import com.receptionOptions.AddCustomer;
import com.receptionOptions.Checkout;
import com.receptionOptions.PickupService;
import com.receptionOptions.SearchRooms;
import com.receptionOptions.ShowCustomers;
import com.receptionOptions.ShowDepartments;
import com.receptionOptions.ShowEmployees;
import com.receptionOptions.ShowManager;
import com.receptionOptions.ShowRoom;
import com.receptionOptions.UpdateRoom;
import com.receptionOptions.UpdateStatusCheck;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame implements ActionListener{
	
	JButton newCustomer, rooms, department, allEmployees, customerInfo,
			managerInfo, searchRooms, updateStatus, updateRoom, pickup, checkout, logout;
	
	public Reception(){
		this.setTitle("Reception");
		this.setBounds(350, 200, 800, 570);
		this.setLayout(null);
		this.getContentPane().setBackground(Color.WHITE);
		
		// new customer
		newCustomer = new JButton("New Customer Form");
		newCustomer.setBackground(Color.black);
		newCustomer.setForeground(Color.WHITE);
		newCustomer.setFocusable(false);
		newCustomer.setBounds(10, 30, 200, 30);
		newCustomer.addActionListener(this);
		this.add(newCustomer);
		
		// rooms
		rooms = new JButton("Rooms");
		rooms.setBackground(Color.black);
		rooms.setForeground(Color.WHITE);
		rooms.setFocusable(false);
		rooms.setBounds(10, 70, 200, 30);
		rooms.addActionListener(this);
		this.add(rooms);
		
		// department
		department = new JButton("Department");
		department.setBackground(Color.black);
		department.setForeground(Color.WHITE);
		department.setFocusable(false);
		department.setBounds(10, 110, 200, 30);
		department.addActionListener(this);
		this.add(department);
		
		allEmployees = new JButton("All Employees");
		allEmployees.setBackground(Color.black);
		allEmployees.setForeground(Color.WHITE);
		allEmployees.setFocusable(false);
		allEmployees.setBounds(10, 150, 200, 30);
		allEmployees.addActionListener(this);
		this.add(allEmployees);
		
		customerInfo = new JButton("Customer Info");
		customerInfo.setBackground(Color.black);
		customerInfo.setForeground(Color.WHITE);
		customerInfo.setFocusable(false);
		customerInfo.setBounds(10, 190, 200, 30);
		customerInfo.addActionListener(this);
		this.add(customerInfo);
		
		managerInfo = new JButton("Manager Info");
		managerInfo.setBackground(Color.black);
		managerInfo.setForeground(Color.WHITE);
		managerInfo.setFocusable(false);
		managerInfo.setBounds(10, 230, 200, 30);
		managerInfo.addActionListener(this);
		this.add(managerInfo);
		
		checkout = new JButton("Checkout");
		checkout.setBackground(Color.black);
		checkout.setForeground(Color.WHITE);
		checkout.setFocusable(false);
		checkout.setBounds(10, 270, 200, 30);
		checkout.addActionListener(this);
		this.add(checkout);
		
		updateStatus = new JButton("Update Status");
		updateStatus.setBackground(Color.black);
		updateStatus.setForeground(Color.WHITE);
		updateStatus.setFocusable(false);
		updateStatus.setBounds(10, 310, 200, 30);
		updateStatus.addActionListener(this);
		this.add(updateStatus);
		
		updateRoom = new JButton("Update Room");
		updateRoom.setBackground(Color.black);
		updateRoom.setForeground(Color.WHITE);
		updateRoom.setFocusable(false);
		updateRoom.setBounds(10, 350, 200, 30);
		updateRoom.addActionListener(this);
		this.add(updateRoom);
		
		pickup = new JButton("Pickup Service");
		pickup.setBackground(Color.black);
		pickup.setForeground(Color.WHITE);
		pickup.setFocusable(false);
		pickup.setBounds(10, 390, 200, 30);
		pickup.addActionListener(this);
		this.add(pickup);
		
		searchRooms = new JButton("Search Room");
		searchRooms.setBackground(Color.black);
		searchRooms.setForeground(Color.WHITE);
		searchRooms.setFocusable(false);
		searchRooms.setBounds(10, 430, 200, 30);
		searchRooms.addActionListener(this);
		this.add(searchRooms);
		
		logout = new JButton("Logout");
		logout.setBackground(Color.red);
		logout.setForeground(Color.WHITE);
		logout.setFocusable(false);
		logout.setBounds(10, 470, 200, 30);
		logout.addActionListener(this);
		this.add(logout);
		
		ImageIcon receptionImg = new ImageIcon(ClassLoader.getSystemResource("icons/reception.jpg"));
		JLabel receptionImgLb = new JLabel(receptionImg);
		receptionImgLb.setBounds(250, 30, 500, 470);
		this.add(receptionImgLb);
		
		this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == newCustomer) {
			this.setVisible(false);
			new AddCustomer();
		}else if(e.getSource() == rooms) {
			this.dispose();
			new ShowRoom();
		}else if(e.getSource() == department) {
			this.dispose();
			new ShowDepartments();
		}else if(e.getSource() == allEmployees) {
			this.dispose();
			new ShowEmployees();
		}else if(e.getSource() == customerInfo) {
			this.dispose();
			new ShowCustomers();
		}else if(e.getSource() == managerInfo) {
			this.dispose();
			new ShowManager();
		}else if(e.getSource() == searchRooms) {
			this.dispose();
			new SearchRooms();
		}else if(e.getSource() == updateStatus) {
			this.dispose();
			new UpdateStatusCheck();
		}else if(e.getSource() == updateRoom) {
			this.dispose();
			new UpdateRoom();
		}else if(e.getSource() == pickup) {
			this.dispose();
			new PickupService();
		}else if(e.getSource() == checkout) {
			this.dispose();
			new Checkout();
		}else if(e.getSource() == logout) {
			this.setVisible(false);
			new LoginPage();
		}
	}
	
	public static void main(String[] args) {
		new Reception();
	}
}
