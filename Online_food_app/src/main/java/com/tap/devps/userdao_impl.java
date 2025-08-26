package com.tap.devps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.userdao;
import com.tap.model.user;
import com.tap.util.DBconnection;

public class userdao_impl implements userdao{

	private String INSERT="INSERT into user(`userId`,`username`,`password`,`email`,`address`,`phone`,`role`,`createDate`,`lastLoginDate`) values(?,?,?,?,?,?,?,?,?)";
	private String GET_USER="SELECT * from `user` where `userId`=?";
	private String UPDATE="UPDATE user SET `username`=?,`password`=?,`email`=?,`address`=?,`phone`=?,`role`=? where userId=?";
	private String GET_ALL = "SELECT * from `user`";
	private String DELETE="DELETE from `user` where userId=?";
	

	@Override
	public void adduser(user user) {
		try {
			
			Connection con =DBconnection.getConnection();
			PreparedStatement ps= con.prepareStatement(INSERT);
			
			ps.setInt(1, user.getUserId());
			ps.setString(2, user.getUsername());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getEmail());
			ps.setString(5,user.getAddress());
			ps.setString(6, user.getPhone());
			ps.setString(7,user.getRole());
			ps.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			ps.setTimestamp(9,new Timestamp(System.currentTimeMillis()));
			int res=ps.executeUpdate();
			System.out.println(res);
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

	@Override
	public void updateuser(user user) {
		try {
			
			Connection con= DBconnection.getConnection();
			PreparedStatement ps=con.prepareStatement(UPDATE);
			
			ps.setString(1, user.getUsername());
			ps.setString(2, user.getPassword());
			ps.setString(3, user.getEmail());
			ps.setString(4,user.getAddress());
			ps.setString(5, user.getPhone());
			ps.setString(6,user.getRole());
			ps.setInt(7,user.getUserId());
			
			int res=ps.executeUpdate();
			System.out.println(res);
			
		}  catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteuser(int id) {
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
	public user getuser(int id) {
		    user user=new user();
		    try {
		        
		        Connection con= DBconnection.getConnection();
		        PreparedStatement ps = con.prepareStatement(GET_USER);
		        ps.setInt(1, id);

		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) 
		        {
		            int userId=rs.getInt(1);
		            String name=rs.getString(2);
		            String password=rs.getString(3);
		            String email=rs.getString(4);
		            String address=rs.getString(5);
		            String phone=rs.getString(6);
		            String role=rs.getString(7);
		            Timestamp createDtae=rs.getTimestamp(8);
		            Timestamp lastLogineDate=rs.getTimestamp(9);
		           
		           user=new user(userId,name,password,email,address,phone,role,createDtae,lastLogineDate);
		        }

		    }catch (SQLException e) {
				
				e.printStackTrace();
			}
		    return user;
		}

	@Override
	public List<user> getAllusers() {
		 List<user> list = new ArrayList<user>();
          user user;
		    try {
		        Connection con =DBconnection.getConnection();
		        PreparedStatement ps=con.prepareStatement(GET_ALL);

		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) 
		        {
		            int userId=rs.getInt(1);
		            String name=rs.getString(2);
		            String password=rs.getString(3);
		            String email=rs.getString(4);
		            String address=rs.getString(5);
		            String phone=rs.getString(6);
		            String role=rs.getString(7);
		            Timestamp createDtae=rs.getTimestamp(8);
		            Timestamp lastLogineDate=rs.getTimestamp(9);
		           
		           user=new user(userId,name,password,email,address,phone,role,createDtae,lastLogineDate);
		           list.add(user);
		        }

		    } catch (SQLException e) {
				
				e.printStackTrace();
			}
		    return list;
		}
	
}
