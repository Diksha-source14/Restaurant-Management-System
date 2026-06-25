package com.main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.Entity.Restaurant;
import com.controller.RestaurantController;
import com.dao.RestaurantDao;

public class RestaurantMain {

	public static void main(String[] args) {
		RestaurantDao dao = new RestaurantDao();
		System.out.println(dao.dropTable());
		System.out.println(dao.createTable());
		
		RestaurantController controller = new RestaurantController();
		
		Restaurant r1 = new Restaurant(1, "Paneer Tikka", "Starter", 180.0);
		Restaurant r2 = new Restaurant(2, "Veg Biryani", "Main Course", 250.0);
		Restaurant r3 = new Restaurant(3, "Masala Dosa", "South Indian", 120.0);
		Restaurant r4 = new Restaurant(4, "Chocolate Ice Cream", "Dessert", 90.0);
		Restaurant r5 = new Restaurant(5, "Cold Coffee", "Beverage", 80.0);
		
		List<Restaurant> as = Arrays.asList(r1,r2,r3,r4,r5);
		
		String msg = null;
		
		for(Restaurant rs : as) {
			msg = controller.insertRestaurant(rs);
		}
		
		System.out.println(msg);
		
		Restaurant r6 = new Restaurant(2, "Special Veg Biryani", "Main Course", 300.0);
		
		String msg1 = controller.updateRestaurant(r6);
	
		System.out.println(msg1);
		
		System.out.println(controller.deleteRestaurant(5));
		
		ArrayList<Restaurant> restaurant = controller.getAll();
		for(Restaurant restaurant1 : restaurant) {
			System.out.println(restaurant1);
		}
		
	}
}
