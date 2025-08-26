package com.tap.dao;

import java.util.List;

import com.tap.model.Order;

public interface orderdao 
{
	void addOrders(Order orders);
	void updateOrders(Order orders);
	void deleteOrders(int id);
	Order getOrders(int id);
	List<Order> getAllOrders();
 
}
