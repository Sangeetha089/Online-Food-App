package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface restaurantdao {
	
	void addRestaurant(Restaurant restaurent);
	void updateRestaurant(Restaurant restaurent);
	void deleteRestaurant(int id);
	Restaurant getRestaurant(int id);
	List<Restaurant> getAllRestaurants();

}
