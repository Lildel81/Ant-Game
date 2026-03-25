package com.mycompany.a2;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Command;
import com.codename1.ui.Dialog;
import com.codename1.ui.Display;

public class Ant extends Movable implements IFoodie{
	
	private int maximumSpeed;
	private int foodConsumptionRate;
	private int healthLevel;
	private int lastFlagReached;
	private int foodLevel;
	private double startX;
	private double startY;
	private int startSpeed;
	private int numberOfLives;
	
	private static Ant theAnt;
	
	
	private Ant(double x, double y, int heading, int speed) {
		super("Ant", 10, GameColors.ANTCOLOR, x, y, heading, speed);
		this.maximumSpeed = 10;
		this.foodConsumptionRate = 1;
		this.healthLevel = 10;
		this.lastFlagReached = 1;
		this.foodLevel = 100;
		this.startX = getX();
		this.startY = getY();
		this.startSpeed = getSpeed();
		this.numberOfLives = 3;
		
	}
	
	
	//create ONE instance of the ant
	public static Ant makeAnt(double x, double y, int heading, int speed) {
		if(theAnt == null) {
			theAnt = new Ant(x, y, heading, speed);
		}
		return theAnt;
	}
	
	//getters
	public int getMaximumSpeed() {
		return maximumSpeed;
	}
	
	public int getFoodConsumptionRate() {
		return foodConsumptionRate;
	}
	
	public int getHealthLevel() {
		return healthLevel;
	}
	
	public int getLastFlagReached() {
		return lastFlagReached;
	}
	

	public int getFoodLevel() {
		return foodLevel;
	}
	
	public int getNumberOfLives() {
		return numberOfLives;
	}
	
	//setters
	public void setMaximumSpeed(int maximumSpeed) {
		this.maximumSpeed = maximumSpeed;
	}
	
	public void setFoodLevel(int foodLevel) {
		this.foodLevel = foodLevel;
	}
	
	private void resetHealthLevel() {
		healthLevel = 10;
	}
	
	@Override
	public void setFoodconsumption(int foodConsumptionRate) {
		this.foodConsumptionRate = foodConsumptionRate;
		
	}
	
	@Override
	public void setLocation(double x, double y) {
		
	}
	
	@Override
	public void setColor(int color) {
		
	}
	
	public void reduceNumberOfLives() {
		numberOfLives --;
	}
	
	public void reduceHealthLevel() {
		if (healthLevel > 0) {
			healthLevel--;
		}
	}
	
	public void increaseHealthlevel(int h) {
		this.healthLevel = healthLevel + h;
	}
	
	public void nextFlag() {
		this.lastFlagReached = lastFlagReached + 1;
	}
	
	public void accelerate() {
		if (getSpeed() < maximumSpeed) {
		setSpeed(getSpeed() + 1);
		}
	}
	
	public void brake() {
		if (getSpeed() > 0) {
		setSpeed(getSpeed() - 1);
		}
	}
	
	public void turnRight() {
		super.setHeading((super.getHeading() + 5 + 360) % 360);
	}
	
	public void turnLeft() {
		super.setHeading((super.getHeading() - 5) % 360);
	}
	
	public void reduceFoodLevel() {
		foodLevel -= foodConsumptionRate;
		if (foodLevel < 0) {
			foodLevel = 0;
		}
		
		if (foodLevel == 0) {
			reduceHealthLevel();
		}
		
	}
	
	public void calculateSpeed() {
		maximumSpeed = getHealthLevel();
		if (getSpeed() > maximumSpeed) {
			setSpeed(maximumSpeed);
		}
	}
	
	public void calculateColor() {
		int factor = 20;
		setColor(ColorUtil.rgb(factor*getHealthLevel(),0, 0));
		
	}
	

	

	
	
	// collision methods
	@Override
	public void consumeFood(FoodStation fs) {
		System.out.println("Station Capacity: "+fs.getCapacity());
		foodLevel = Math.min(100,  foodLevel + fs.getCapacity());
		fs.emptyStation();
	}
	
	public void collideWithSpider() {
		if(getHealthLevel() <= 1) {
			reduceNumberOfLives();
			if (getNumberOfLives() == 0) {
				Command cOK = new Command("OK");
				Command c = Dialog.show("Game Over", "Thank you for playing!" , cOK);
				if (c == cOK) {
					Display.getInstance().exitApplication();
				}
			}
			resetHealthLevel();
		}else {
		reduceHealthLevel();
		}
		setLocation(startX, startY);
		setHeading(0);
		setSpeed(startSpeed);
		calculateSpeed();
		calculateColor();
		
	}
	
	public void reachFlag(int flag) {
		if (flag == lastFlagReached + 1) {
			lastFlagReached++;
		}else {
			System.out.println("This flag is not the next flag in the sequence");
		}
	}
	
	
	@Override
	public void tick() {
		calculateSpeed();
		move();
		reduceFoodLevel();
		if(getHealthLevel() <= 0) {
			reduceNumberOfLives();
			if (getNumberOfLives() == 0) {
				Command cOK = new Command("OK");
				Command c = Dialog.show("Game Over", "You Ran Out Of Food" , cOK);
				if (c == cOK) {
					Display.getInstance().exitApplication();
				}
			}
			}
		
	
	}
	@Override
	public void move() {
		applyMovement(getHeading(), getSpeed());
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
		return("Ant -- Location: " + x + ", " + y + " Color: [" +r+","+g+","+b+"] Size: " + size + " Heading: "+ heading + " Speed: "+ speed
				+ " Max Speed: " + maximumSpeed + " Food Consumption Rate: " + foodConsumptionRate + " Current Food Level: " + foodLevel);
	

	}
	

	

}
