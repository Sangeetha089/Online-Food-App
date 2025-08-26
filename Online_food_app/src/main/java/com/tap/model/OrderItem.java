package com.tap.model;

public class OrderItem {
	private int orderItemID;
	private int orderID;
	private int menuID;
	private int quantity;
	private int tolPrice;
	
	public OrderItem()
	{
		
	}

	public OrderItem(int orderItemID, int orderID, int menuID, int quantity, int tolPrice) {
		super();
		this.orderItemID = orderItemID;
		this.orderID = orderID;
		this.menuID = menuID;
		this.quantity = quantity;
		this.tolPrice = tolPrice;
	}

	public int getOrderItemID() {
		return orderItemID;
	}

	public void setOrderItemID(int orderItemID) {
		this.orderItemID = orderItemID;
	}

	public int getOrderID() {
		return orderID;
	}

	public void setOrderID(int orderID) {
		this.orderID = orderID;
	}

	public int getMenuID() {
		return menuID;
	}

	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public int getTolPrice() {
		return tolPrice;
	}

	public void setTolPrice(int tolPrice) {
		this.tolPrice = tolPrice;
	}

	@Override
	public String toString() {
		return "OrderItem [orderItemID=" + orderItemID + ", orderID=" + orderID + ", menuID=" + menuID + ", quantity="
				+ quantity + ", tolPrice=" + tolPrice + "]";
	}
	

	

}
