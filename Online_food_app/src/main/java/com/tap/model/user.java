package com.tap.model;

import java.sql.Timestamp;

public class user {
	
	private int userId;
	private String username;
	private String password;
	private String email;
	private String address;
	private String phone;
	private String role;
	private Timestamp createdData;
	private Timestamp lastLoginDate;
	
	public user()
	{	
		
	}
	
	public user(int userId,String username, String password, String email,String address, String phone,
			String role, Timestamp createdData, Timestamp lastLoginDate) {
		super();
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.email = email;
		this.address = address;
		this.phone = phone;
		this.role = role;
		this.createdData = createdData;
		this.lastLoginDate = lastLoginDate;
	}
	

	public user(int userId, String username, String password, String email, String address, String phone, String role) {
		super();
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.email = email;
		this.address = address;
		this.phone = phone;
		this.role = role;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public Timestamp getCreatedData() {
		return createdData;
	}

	public void setCreatedData(Timestamp createdData) {
		this.createdData = createdData;
	}

	public Timestamp getLastLoginDate() {
		return lastLoginDate;
	}

	public void setLastLoginDate(Timestamp lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}

	@Override
	public String toString() {
		return "user [userId=" + userId + ", username=" + username + ", password=" + password + ", email=" + email
				+ ", address=" + address + ", phone=" + phone + ", role=" + role + ", createdData=" + createdData
				+ ", lastLoginDate=" + lastLoginDate + "]";
	}

}
