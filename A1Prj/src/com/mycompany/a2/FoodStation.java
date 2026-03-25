package com.mycompany.a2;

import com.codename1.charts.util.ColorUtil;

public class FoodStation extends Fixed{
	
	private int capacity;
	//private int startCapacity;
	
	public FoodStation(double x, double y, int capacity) {
		super("FoodStation", capacity, GameColors.FOODCOLOR, x, y);
		this.capacity = capacity;
		//this.startCapacity = capacity;
	}
	
	//getters
	public int getCapacity() {
		return capacity;
	}
	
	
	
	public void reduceCapacity(int reducedByAmount) {
		this.capacity = capacity - reducedByAmount;
		changeColor();
	}
	
	public void changeColor() {
		//int colorFactor = Math.round(200 / (startCapacity/2));
		setColor(ColorUtil.rgb(0, 50, 0));
	}
	
	public void emptyStation() {
		
	}
	
	@Override
	public void tick() {
		
	}
	
	@Override
	public void setFoodLevel(int foodLevel) {
		
	}
	
	@Override
	public void setColor(int color) {
		
	}
	
	@Override
	public void setLocation(double x, double y) {
		
	}
	
	public String toString() {
		int r = ColorUtil.red(getColor());
		int g = ColorUtil.green(getColor());
		int b = ColorUtil.blue(getColor());
		int size = getSize();
		int x = getX();
		int y = getY();
		return("FoodStation -- Location: " + x + ", " + y + " Color: [" +r+","+g+","+b+"] Size: " + size + " Capacity: " + capacity);

	}

}
