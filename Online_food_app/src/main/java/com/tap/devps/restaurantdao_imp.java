package com.tap.devps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.restaurantdao;
import com.tap.model.Restaurant;
import com.tap.util.DBconnection;

public class restaurantdao_imp implements restaurantdao {
	
	private String INSERT="INSERT into `restaurant`(`restaurantId`,`name`,`address`,`phone`,`ratings`,`cusineType`,`isActive`,`eta`,`adminUserId`,`imagePath`) values(?,?,?,?,?,?,?,?,?,?)";
	private String GET_REST="SELECt * from `restaurant` where `restaurantId`=?";
	private String UPDATE="UPDATE `restaurant` SET `name`=?, `address`=?,`phone`=?,`ratings`=?,`cusineType`=?,`isActive`=?,`eta`=?,`imagePath`=? where `restaurantId`=?";
	private String GET_ALL = "SELECT * from `restaurant`";
	private String DELETE="DELETE from `restaurant` where restaurantId=?";
	
	@Override
	public void addRestaurant(Restaurant restaurant) {

	    try {
	    	Connection con = DBconnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(INSERT); 

	        ps.setInt(1, restaurant.getRestaurantID());
	        ps.setString(2, restaurant.getName());
	        ps.setString(3, restaurant.getAddress());
	        ps.setString(4, restaurant.getPhone());
	        ps.setInt(5, restaurant.getRating());
	        ps.setString(6, restaurant.getCusineType());
	        ps.setString(7, restaurant.getIsActive()); 
	        ps.setString(8, restaurant.getEta());
	        ps.setInt(9, restaurant.getAdminuserID());
	        ps.setString(10, restaurant.getImagePath());

	        int res = ps.executeUpdate();
	        System.out.println(res);
	         
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void updateRestaurant(Restaurant restaurent) {
		//Restaurant r=null;
		try { 
			Connection con=DBconnection.getConnection();
			PreparedStatement ps = con.prepareStatement(UPDATE);
			
			ps.setString(1, restaurent.getName());
			ps.setString(2, restaurent.getAddress());
			ps.setString(3, restaurent.getPhone());
			ps.setInt(4, restaurent.getRating());
			ps.setString(5, restaurent.getCusineType());
			ps.setString(6, restaurent.getIsActive());
			ps.setString(7,restaurent.getEta());
			ps.setString(8, restaurent.getImagePath());
			ps.setInt(9, restaurent.getRestaurantID());
			
			int res=ps.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteRestaurant(int id) {
		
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
	public Restaurant getRestaurant(int id) {
			
		Restaurant r=null;
		try {
		
			Connection con= DBconnection.getConnection();
	
			PreparedStatement ps=con.prepareStatement(GET_REST);
			ps.setInt(1, id);
			
			ResultSet rs=ps.executeQuery();
			
			while(rs.next())
			{
				int restauranId=rs.getInt(1);
				String name=rs.getString(2);
				String address=rs.getString(3);
				String phone=rs.getString(4);
				int rating=rs.getInt(5);
				String cusineType=rs.getString(6);
				String isActive=rs.getString(7);
				String eta=rs.getString(8);
				int adminUserID=rs.getInt(9);
				String imagePath=rs.getString(10);
				
				r =new Restaurant(restauranId, name, address, phone, rating, cusineType, isActive, eta, adminUserID, imagePath);
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return r;
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		List<Restaurant> list=new ArrayList<Restaurant>();
		Restaurant resturant;	
	
	try {
		Connection con=	DBconnection.getConnection();
		PreparedStatement ps=con.prepareStatement(GET_ALL);
		
		  ResultSet rs = ps.executeQuery();

	        while (rs.next()) 
	        {
	            int restauranId=rs.getInt(1);
	            String name=rs.getString(2);
	            String address=rs.getString(3);
	            String phone =rs.getString(4);
	            int rating=rs.getInt(5);
	            String cusineType=rs.getString(6);
	            String isActive=rs.getString(7);
	            String eta=rs.getString(8);
	            int adminUserId=rs.getInt(9);
	            String imagePath=rs.getString(10);
	            
	           resturant= new Restaurant(restauranId,name,address,phone,rating,cusineType,isActive,eta,adminUserId,imagePath);
	           list.add(resturant);
	           
	        }
	} catch (SQLException e) {
		
		e.printStackTrace();
	}
		
		return list;
	}

}
