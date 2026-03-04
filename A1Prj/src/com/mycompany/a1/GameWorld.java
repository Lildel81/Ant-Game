package com.mycompany.a1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.codename1.charts.util.ColorUtil;

public class GameWorld{

	private ArrayList<GameObject> gameObjects;
	private int clockTime = 0;
	private int livesRemaining;
	private Ant ant;
	
	
	Random rand = new Random();
	
	public GameWorld() {
		gameObjects = new ArrayList<>();
	}
	
	
	public void init() {
		int startFlagAndAntX = 175;
		int startFlagAndAntY = 175;
		ant = new Ant(startFlagAndAntX, startFlagAndAntY, 0, 2);
		gameObjects.add(ant);
		
		gameObjects.add(new Flag(startFlagAndAntX, startFlagAndAntY, 1));
		gameObjects.add(new Flag(rand.nextInt(400)+550, rand.nextInt(400)+550, 2));
		gameObjects.add(new Flag(rand.nextInt(400)+550, rand.nextInt(500)+50, 3));
		gameObjects.add(new Flag(rand.nextInt(500)+50, rand.nextInt(400)+550, 4));
		
		gameObjects.add(new FoodStation(rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(40)+10));
		gameObjects.add(new FoodStation(rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(40)+10));
		
		gameObjects.add(new Spider(rand.nextInt(20)+5));
		gameObjects.add(new Spider(rand.nextInt(30)+10));
		
	}
	
	//getters
	public int getClockTime() {
		return clockTime;
	}
	
	public int getLivesRemaining() {
		return livesRemaining;
	}
	
	public List<GameObject> getGameObjects(){
		return gameObjects;
	}
	
	private Ant getAnt() {
		for (GameObject obj : gameObjects) {
			if (obj instanceof Ant) {
				return (Ant) obj;
			}
		}
		return null;
	}
	//setters
	public void setClockTime(int clockTime) {
		this.clockTime = clockTime;
	}
	
	//public void setLivesRemaining(int livesRemaining) {
		//this.livesRemaining = livesRemaining;
	//}
	//Ant Class Methods
	public void accelerate() {
		getAnt().accelerate();
	}
	
	public void brake() {
		getAnt().brake();
	}
	
	public void turnLeft() {
		getAnt().turnLeft();
	}
	
	public void turnRight() {
		getAnt().turnRight();
	}
	
	public void changeFoodConsumptionRate() {
		int foodChange = rand.nextInt(11)-5;
		if (getAnt().getFoodConsumptionRate() + foodChange <= 0) {
			getAnt().setFoodconsumption(getAnt().getFoodConsumptionRate());
		}else {
		getAnt().setFoodconsumption((getAnt().getFoodConsumptionRate()) + foodChange);
		}
	}
	
	public void reachFlag(int flagNumber) {
		getAnt().reachFlag(flagNumber);
	}
	
	public void collideWithFoodStation() {
		ArrayList<FoodStation> stations = new ArrayList<>();
		
		for(GameObject obj : gameObjects) {
			if (obj instanceof FoodStation){
				FoodStation fs = (FoodStation)obj;
				
				if (fs.getCapacity() > 0) {
					stations.add(fs);
				}
			}
		}
		if (!stations.isEmpty()) {
			FoodStation chosen = stations.get(rand.nextInt(stations.size()));
			/*if(chosen.getCapacity() + getAnt().getHealthLevel() > 100) {
				chosen.reduceCapacity(100 - getAnt().getHealthLevel());
			}else {*/
				
				
			//}
			ant.consumeFood(chosen);
			chosen.reduceCapacity(chosen.getCapacity());
			gameObjects.add(new FoodStation(rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(40)+10));
			
		}
	}
	
public void collideWithSpider() {
		
	getAnt().collideWithSpider();
	}
	
	
	public void clockTick() {
		//ant tick
		getAnt().tick();
		
		//spider tick
		for(GameObject obj : gameObjects) {
			if (obj instanceof Spider) {
				obj.tick();
			}
		}
		clockTime++;

	}
	
	public void display() {
		System.out.println("Lives left: "+ getAnt().getNumberOfLives());
		System.out.println("Current Clock Time: " + clockTime);
		System.out.println("Highest Flag Reached: " + getAnt().getLastFlagReached());
		System.out.println("Current Food Level: " + getAnt().getFoodLevel());
		System.out.println("Current Health Level: " + getAnt().getHealthLevel());
	}
	
	private void space() {
		System.out.println();
		System.out.println();
	}
	
	public void displayMap() {
		
		for(GameObject obj : gameObjects) {
			if (obj instanceof Flag) {
				System.out.println(obj.toString());
			}
			
		}
		space();
		for(GameObject obj: gameObjects) {
			if (obj instanceof FoodStation) {
				System.out.println(obj.toString());
			}
		}
		space();
		for(GameObject obj: gameObjects) {
			if (obj instanceof Spider) {
				System.out.println(obj.toString());
			}
		}
		space();
		System.out.println(getAnt().toString());
		
	}
	
	public void quitGame() {
		System.out.println("Please confirm you wish to quit the game     y/n");
		
		}
	
	
	
	
	
	
	
}
