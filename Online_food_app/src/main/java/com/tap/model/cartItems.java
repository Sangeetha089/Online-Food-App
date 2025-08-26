package com.tap.model;

public class cartItems {

	private int menuID;
	private String itemName;
	private int price;
	private int quantity;
	
	public cartItems()
	{
		
	}
	
	public cartItems(int menuID, String itemName , int price, int quantity) {
		super();
		this.menuID = menuID;
		this.itemName = itemName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public int getMenuID() {
		return menuID;
	}
	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String name) {
		this.itemName = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "cartItems [menuID=" + menuID + ", name=" + itemName + ", price=" + price + ", quantity=" + quantity + "]";
	}
	
}
