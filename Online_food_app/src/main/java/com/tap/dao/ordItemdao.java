package com.tap.dao;

import java.util.List;

import com.tap.model.OrderItem;

public interface ordItemdao {

	void addOrderItem(OrderItem orderItem);
	void updateOrderItem(OrderItem orderItem);
	void deleteOrderItem(int id);
	OrderItem getOrderItem(int id);
	List<OrderItem> getAllOrderItems();
}
