package com.tap.model;

import java.sql.Timestamp;

public class Order {
	private int orderID;
	private int userID;
	private int restaurantId;
	private Timestamp orderDate;
	private int tolAmount;
	private String status;
	private String payMode;
	private String address;
	
	public Order()
	{
		
	}
	public Order(int orderID, int userID, int restaurantId, Timestamp orderDate, int tolAmount, String status,
			String payMode,String address) {
		super();
		this.orderID = orderID;
		this.userID = userID;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.tolAmount = tolAmount;
		this.status = status;
		this.payMode = payMode;
		this.address = address;
	}

	public Order(int orderID, int userID, int restaurantId, int tolAmount, String status, String payMode, String address) {
		super();
		this.orderID = orderID;
		this.userID = userID;
		this.restaurantId = restaurantId;
		this.tolAmount = tolAmount;
		this.status = status;
		this.payMode = payMode;
		this.address = address;
	}
	public int getOrderID() {
		return orderID;
	}

	public void setOrderID(int orderID) {
		this.orderID = orderID;
	}

	public int getUserID() {
		return userID;
	}

	public void setUserID(int userID) {
		this.userID = userID;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public Timestamp getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}

	public int getTolAmount() {
		return tolAmount;
	}

	public void setTolAmount(int tolAmount) {
		this.tolAmount = tolAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPayMode() {
		return payMode;
	}

	public void setPayMode(String payMode) {
		this.payMode = payMode;
	}
	
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Order [orderID=" + orderID + ", userID=" + userID + ", restaurantId=" + restaurantId + ", orderDate="
				+ orderDate + ", tolAmount=" + tolAmount + ", status=" + status + ", payMode=" + payMode + ", address="
				+ address + "]";
	}
	
}
