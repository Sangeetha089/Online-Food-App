package com.tap.devps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.ordItemdao;
import com.tap.model.OrderItem;
import com.tap.util.DBconnection;

public class ordItemdao_impl implements ordItemdao{
	
	private String INSERT="INSERT into orderitem(`orderItemId`,`orderId`,`menuId`,`quantity`,`totalPrice`) values(?,?,?,?,?)";
	private String GET_ORDITEM="SELECT * from `orderitem` where `orderItemId`=?";
	private String UPDATE="UPDATE `orderitem` SET `quantity`=?,`totalPrice`=? where `orderItemId`=?";
	private String GET_ALL = "SELECT * from `orderitem`";
	private String DELETE="DELETE from `orderitem` where `orderItemId`=?";

	@Override
	public void addOrderItem(OrderItem orderItem) {

	try {
		Connection con=	DBconnection.getConnection();
		PreparedStatement ps=con.prepareStatement(INSERT);
		
		ps.setInt(1, orderItem.getOrderItemID());
		ps.setInt(2, orderItem.getOrderID());
		ps.setInt(3, orderItem.getMenuID());
		ps.setInt(4, orderItem.getQuantity());
		ps.setInt(5, orderItem.getTolPrice());
			
		int res=ps.executeUpdate();
		System.out.println(res);
		
	} catch (SQLException e) {
		
		e.printStackTrace();
	}
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {
		try {

			Connection con= DBconnection.getConnection();
			PreparedStatement ps=con.prepareStatement(UPDATE);
			
			ps.setInt(1, orderItem.getQuantity());
			ps.setInt(2, orderItem.getTolPrice());
			ps.setInt(3, orderItem.getOrderItemID());
			
			int res=ps.executeUpdate();
			System.out.println(res);

		}  catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void deleteOrderItem(int id) {
		try {
			Connection con=DBconnection.getConnection();
			PreparedStatement ps=con.prepareStatement(DELETE);
			ps.setInt(1, id);
			
			int res=ps.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}

	@Override
	public OrderItem getOrderItem(int id) {
		OrderItem orderItem=new OrderItem();
	    try {
	        
	    	Connection con= DBconnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(GET_ORDITEM);
	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) 
	        {
	            int orderItemId=rs.getInt(1);
	            int orderId=rs.getInt(2);
	            int menuId=rs.getInt(3);
	            int quantity=rs.getInt(4);
	            int totalPrice=rs.getInt(5);
	           
	            orderItem=new OrderItem(orderItemId,orderId,menuId,quantity,totalPrice);
	        }

	    }catch (SQLException e) {
			
			e.printStackTrace();
		}
		return orderItem;
	}

	@Override
	public List<OrderItem> getAllOrderItems() {
		List<OrderItem> list = new ArrayList<OrderItem>();
		OrderItem OrderItem;
		    try {
		        Connection con =DBconnection.getConnection();
		        PreparedStatement ps=con.prepareStatement(GET_ALL);

		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) 
		        {
		            int orderItemId=rs.getInt(1);
		            int orderId=rs.getInt(2);
		            int menuId=rs.getInt(3);
		            int quantity=rs.getInt(4);
		            int totalPrice=rs.getInt(5);
		            		           
		           OrderItem=new OrderItem(orderItemId,orderId,menuId,quantity,totalPrice);
		           list.add(OrderItem);
		        }

		    } catch (SQLException e) {
				
				e.printStackTrace();
			}
		
		
		return list;
	}

}
