package com.mycompany.a1;

public abstract class Movable extends GameObject{

	private int heading;
	private int speed;
	
	public Movable(String name, int size, int color, double x, double y, int heading, int speed) {
		super(name,  size,  color,  x,  y);
		this.heading = heading;
		this.speed = speed;
	}
	
	protected void applyMovement(int heading, int speed) {
		double deltaX = Math.cos(Math.toRadians(90 - heading)) * speed;
		double deltaY = Math.sin(Math.toRadians(90 - heading)) * speed;
		setLocation(getX() + deltaX, getY() + deltaY);
		
	}
	
	//getters
	public int getHeading() {
		return heading;
	}
	
	public int getSpeed() {
		return speed;
	}
	
	protected void setHeading(int degree) {
		this.heading = degree;
	}
	
	public void setSpeed(int speed) {
		this.speed = speed;
	}
	
	//abstract method
	public abstract void move();
	
}
