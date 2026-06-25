package com.Entity;

public class Restaurant {

	private int foodId;
	private String foodName;
	private String category;
	private double price;
	public int getFoodId() {
		return foodId;
	}
	public void setFoodId(int foodId) {
		this.foodId = foodId;
	}
	public String getFoodName() {
		return foodName;
	}
	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public Restaurant(int foodId, String foodName, String category, double price) {
		super();
		this.foodId = foodId;
		this.foodName = foodName;
		this.category = category;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Restaurant [foodId = " + foodId + ", foodName = " + foodName + ", category = " + category + ", price = " + price
				+ "]";
	}
	
}
