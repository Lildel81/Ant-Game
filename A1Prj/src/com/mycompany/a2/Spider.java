package com.mycompany.a2;
import java.util.Random;

import com.codename1.charts.util.ColorUtil;

public class Spider extends Movable{
	
	private static Random rand = new Random();
	
	public Spider(int size) {
		super("Spider", size, GameColors.SPIDERCOLOR, rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(360), rand.nextInt(6) + 5);
	}

	@Override
	public void tick() {
		randomHeading();
		move();
	}
	
	@Override
	public void move() {
		//predict next position before applying the movement
		
		double deltaX = Math.cos(Math.toRadians(90 - getHeading())) * getSpeed();
		double deltaY = Math.sin(Math.toRadians(90 - getHeading())) * getSpeed();
		
		double newX = getX() + deltaX;
		double newY = getY() + deltaY;
		
		//check if the spider is hitting a wall
		bounceIfNeeded(newX, newY);
		
		//apply the movement for the tick. 
		applyMovement(getHeading(), getSpeed());
		
	}
	
	@Override
	public void consumeFood(FoodStation fs) {
		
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
	
	
	private void bounceIfNeeded(double newX, double newY) {
		int heading = getHeading();
		
		if (newX < 0  || newX > 1000) {
			heading = (360 - heading) % 360;
		}
		
		if (newY < 0 || newY > 1000) {
			heading = (180 - heading + 360) % 360;
		}
		
		setHeading(heading);
	}
	
	private void randomHeading() {
		
		if(rand.nextBoolean()) {
		 setHeading((getHeading() + 5) % 360);
		}else {
			setHeading((getHeading() - 5 + 360) % 360);
		}
	}
	
	public String toString() {
		int r = ColorUtil.red(getColor());
		int g = ColorUtil.green(getColor());
		int b = ColorUtil.blue(getColor());
		int size = getSize();
		int x = getX();
		int y = getY();
		int heading = getHeading();
		int speed = getSpeed();
		return("Spider -- Location: " + x + ", " + y + " Color: [" +r+","+g+","+b+"] Size: " + size + " Heading: "+ heading + " Speed: "+ speed);

	}
	
	

}
