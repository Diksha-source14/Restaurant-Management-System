package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.Entity.Restaurant;
import com.JdbcConnection.JdbcUtil;

public class RestaurantDao {

	Connection con = JdbcUtil.createConnection();
	
	public String dropTable() {
		try {
			PreparedStatement pst = con.prepareStatement("drop table restaurant");
			
			pst.execute();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return "table droped successfully";
	}
	
	public String createTable() {
		try {
			PreparedStatement pst = con.prepareStatement("create table restaurant(foodId int, foodName varchar(34) , category varchar(34) , price double)");
			
			pst.execute();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return "table created successfully";
	}
	
	public String insertRestaurant(Restaurant r) {
		try {
			PreparedStatement pst = con.prepareStatement("insert into restaurant values(?,?,?,?)");
			pst.setInt(1, r.getFoodId());
			pst.setString(2, r.getFoodName());
			pst.setString(3, r.getCategory());
			pst.setDouble(4, r.getPrice());
			
			pst.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "insert value successfully";
	}
	
	public String updateRestaurant(Restaurant r) {
		try {
			PreparedStatement pst = con.prepareStatement("update restaurant set foodName = ?, category = ?,price = ? where foodId=?");
			
			pst.setString(1, r.getFoodName());
			pst.setString(2, r.getCategory());
			pst.setDouble(3, r.getPrice());
			pst.setInt(4, r.getFoodId());
			
			pst.executeUpdate();
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return "update value successfully";
	}
	
	public String deleteRestaurant(int id) {
		try {
			PreparedStatement pst = con.prepareStatement("delete from restaurant where foodId = ?");
			
			pst.setInt(1, id);
			
			int value = pst.executeUpdate();
			
			if(value>0) {
				return "delete value successfully";
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return null;
	}
	
	public ArrayList<Restaurant> getAll() {
		
		ArrayList<Restaurant> restaurant = new ArrayList<Restaurant>();
		try {
			PreparedStatement pst = con.prepareStatement("select * from restaurant ");
			
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				int id = rs.getInt("foodId");
				String name = rs.getString("foodName");
				String category = rs.getString("category");
				double price = rs.getDouble("price");
				
				Restaurant r = new Restaurant(id, name, category, price);
				
				restaurant.add(r);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return restaurant;
	}
}
