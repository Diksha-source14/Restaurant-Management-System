package com.service;

import java.util.ArrayList;

import com.Entity.Restaurant;
import com.dao.RestaurantDao;

public class RestaurantService {

	RestaurantDao dao = new RestaurantDao();
	
	public  String insertRestaurant(Restaurant r) {
		return dao.insertRestaurant(r);
	}
	
	public String updateRestaurant(Restaurant r) {
		return dao.updateRestaurant(r);
	}
	
	public String deleteRestaurant(int id) {
		String msg = dao.deleteRestaurant(id);
		
		if(msg==null) {
			throw new MenuIsNotAvailableException("Menu is not available "+id);
		}
		
		return msg;
	}
	
	public ArrayList<Restaurant> getAll() {
		return dao.getAll();
	}
}
