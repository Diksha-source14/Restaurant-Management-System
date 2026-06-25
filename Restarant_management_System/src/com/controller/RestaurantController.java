package com.controller;

import java.util.ArrayList;

import com.Entity.Restaurant;
import com.service.RestaurantService;

public class RestaurantController {

	RestaurantService service = new RestaurantService();
	public  String insertRestaurant(Restaurant r) {
		return service.insertRestaurant(r);
	}
	
	public String updateRestaurant(Restaurant r) {
		return service.updateRestaurant(r);
	}
	
	public String deleteRestaurant(int id) {
		return service.deleteRestaurant(id);
	}

	public ArrayList<Restaurant> getAll() {
		return service.getAll();
	}
}
