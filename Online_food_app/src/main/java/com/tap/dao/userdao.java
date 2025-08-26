package com.tap.dao;

import java.util.List;

import com.tap.model.user;

public interface userdao
{
	void adduser(user user);
	void updateuser(user user);
	void deleteuser(int id);
	user getuser(int id);
	List<user> getAllusers();

}
