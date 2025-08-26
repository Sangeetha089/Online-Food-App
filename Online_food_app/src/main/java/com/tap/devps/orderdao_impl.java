package com.tap.devps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.orderdao;
import com.tap.model.Order;
import com.tap.util.DBconnection;

public class orderdao_impl implements orderdao{
	
	private String INSERT="INSERT into orders(`orderId`,`userId`,`restaurantId`,`orderDate`,`totalAmount`,`status`,`paymentMode`,`address`) values(?,?,?,?,?,?,?,?)";
	private String GET_ORDER="SELECT * from `orders` where `orderId`=?";
	private String UPDATE="UPDATE orders SET `totalAmount`=?,`status`=?,`paymentMode`=? where `orderId`=?";
	private String GET_ALL = "SELECT * from `orders`";
	private String DELETE="DELETE from `orders` where orderId=?";

	@Override
	public void addOrders(Order orders) {
		
		try {
			Connection con= DBconnection.getConnection();
			PreparedStatement ps= con.prepareStatement(INSERT);
			
			ps.setInt(1, orders.getOrderID());
			ps.setInt(2, orders.getUserID());
			ps.setInt(3, orders.getRestaurantId());
			ps.setTimestamp(4,new Timestamp(System.currentTimeMillis()));
			ps.setInt(5, orders.getTolAmount());
			ps.setString(6, orders.getStatus());
			ps.setString(7, orders.getPayMode());
			ps.setString(8, orders.getAddress());
			int res=ps.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateOrders(Order orders) {
	
	try {
		Connection con=	DBconnection.getConnection();
		PreparedStatement ps=con.prepareStatement(UPDATE);
		
		ps.setInt(1, orders.getTolAmount());
		ps.setString(2, orders.getStatus());
		ps.setString(3, orders.getPayMode());
		ps.setInt(4, orders.getOrderID());
		ps.setString(5, orders.getAddress());
		
		int res=ps.executeUpdate();
		System.out.println(res);
		
	} catch (SQLException e) {
		
		e.printStackTrace();
	}
		
	}

	@Override
	public void deleteOrders(int id) {


		try {
			Connection con= DBconnection.getConnection();
			PreparedStatement ps=con.prepareStatement(DELETE);

			ps.setInt(1, id);

			int res=ps.executeUpdate();
			System.out.println(res);

		} catch (SQLException e) {

			e.printStackTrace();
		}
	}

	@Override
	public Order getOrders(int id) {
		
	Order order=new Order();
		
	try {
		Connection con=	DBconnection.getConnection();
		PreparedStatement ps=con.prepareStatement(GET_ORDER);

		ps.setInt(1, id);

		ResultSet rs = ps.executeQuery();

		while (rs.next()) 
		{
			int orderId=rs.getInt(1);
			int userId=rs.getInt(2);
			int restaurantId=rs.getInt(3);
			Timestamp orderDate=rs.getTimestamp(4);
			int totalAmount=rs.getInt(5);
			String status=rs.getString(6);
			String paymentMode=rs.getString(7);
			String address=rs.getString(8);
			
			order=new Order(orderId,userId,restaurantId,orderDate,totalAmount,status,paymentMode, address);
		}

	} catch (SQLException e) {

		e.printStackTrace();
	}

	return order;
	}

	@Override
	public List<Order> getAllOrders() {
		List<Order> list = new ArrayList<Order>();
		Order order;

		try { 
			Connection con= DBconnection.getConnection();
			PreparedStatement ps=con.prepareStatement(GET_ALL);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) 
			{
				int orderId=rs.getInt(1);
				int userId=rs.getInt(2);
				int restaurantId=rs.getInt(3);
				Timestamp orderDate=rs.getTimestamp(4);
				int totalAmount=rs.getInt(5);
				String status=rs.getString(6);
				String paymentMode=rs.getString(7);
				String address=rs.getString(8);
			
				order=new Order(orderId,userId,restaurantId,orderDate,totalAmount,status,paymentMode, address);
				list.add(order);
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

		return list;
	}


}
