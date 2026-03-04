package com.mycompany.a1;

import com.codename1.ui.geom.Point;

public abstract class GameObject extends GameWorld {

	private int size;
	private Point location;
	private double x;
	private double y;
	private int color;
	private String name;
	
	public GameObject(String name, int size, int color, double x, double y) {
		this.name = name;
		this.size = size;
		this.color = color;
		this.location = new Point((int)x, (int)y);
		
	}
	
	
	
	//abstract methods
	
	public abstract void tick();
	
	//getters
	public int getSize() {
		return size;
	}
	
	public int getColor() {
		return color;
	}
	
	public String getName() {
		return name;
	}
	
	public Point getLocation() {
		return location;
	}
	
	public int getX() {
		return location.getX();
	}
	
	public int getY() {
		return location.getY();
	}
	
	//setters
	public void setSize(int size) {
		this.size = size;
	}
	
	public void setColor(int color) {
		this.color = color;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setLocation(double x, double y) {
		
		this.x = x;
		this.y = y;
		this.location = new Point((int)x, (int)y);
	}
}
