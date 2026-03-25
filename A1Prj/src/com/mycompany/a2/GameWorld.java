package com.mycompany.a2;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Random;

import com.codename1.ui.Command;
import com.codename1.ui.Dialog;
import com.codename1.ui.Display;

public class GameWorld extends Observable{

	private GameObjectCollection gameObjects;
	private int clockTime = 0;
	private int livesRemaining;
	private Ant ant;
	private boolean sound;
	
	
	Random rand = new Random();
	
	public GameWorld() {
		gameObjects = new GameObjectCollection();
		sound = false;
	}
	
	
	public void init() {
		int startFlagAndAntX = 175;
		int startFlagAndAntY = 175;
		ant = Ant.makeAnt(startFlagAndAntX, startFlagAndAntY, 0, 2);
		gameObjects.add(ant);
		
		gameObjects.add(new Flag(startFlagAndAntX, startFlagAndAntY, 1, false));
		gameObjects.add(new Flag(rand.nextInt(400)+550, rand.nextInt(400)+550, 2, false));
		gameObjects.add(new Flag(rand.nextInt(400)+550, rand.nextInt(500)+50, 3, false));
		gameObjects.add(new Flag(rand.nextInt(500)+50, rand.nextInt(400)+550, 4, true));
		
		gameObjects.add(new FoodStation(rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(40)+10));
		gameObjects.add(new FoodStation(rand.nextInt(1000), rand.nextInt(1000), rand.nextInt(40)+10));
		
		gameObjects.add(new Spider(rand.nextInt(20)+5));
		gameObjects.add(new Spider(rand.nextInt(30)+10));
		
		setChanged();
		notifyObservers();
		
	}
	
	//getters
	public int getClockTime() {
		return clockTime;
	}
	
	public int getLivesRemaining() {
		return livesRemaining;
	}
	
	public boolean getSound() {
		return sound;
	}
	

	public GameObjectCollection getGameObjects(){
		return gameObjects;
	}
	
	public Ant getAnt() {

		IIterator it = gameObjects.getIterator();
		while(it.hasNext()) {
			GameObject obj = it.getNext();
			if(obj instanceof Ant) {
			return (Ant) obj;
			}
		}

		return null;
	}
	//setters
	public void setClockTime(int clockTime) {
		this.clockTime = clockTime;
		setChanged();
		notifyObservers();
	}
	
	public void setSound(boolean sound) {
		this.sound = sound;
		setChanged();
		notifyObservers();
	}
	
	//public void setLivesRemaining(int livesRemaining) {
		//this.livesRemaining = livesRemaining;
	//}
	//Ant Class Methods
	public void accelerate() {
		getAnt().accelerate();
		setChanged();
		notifyObservers();
	}
	
	public void brake() {
		getAnt().brake();
		setChanged();
		notifyObservers();
	}
	
	public void turnLeft() {
		getAnt().turnLeft();
		setChanged();
		notifyObservers();
	}
	
	public void turnRight() {
		getAnt().turnRight();
		setChanged();
		notifyObservers();
	}
	
	public void changeFoodConsumptionRate() {
		int foodChange = rand.nextInt(11)-5;
		if (getAnt().getFoodConsumptionRate() + foodChange <= 0) {
			getAnt().setFoodconsumption(getAnt().getFoodConsumptionRate());
		}else {
		getAnt().setFoodconsumption((getAnt().getFoodConsumptionRate()) + foodChange);
		}
		setChanged();
		notifyObservers();
	}
	
	public void reachFlag(int flagNumber) {
		int maxFlag = 0;
		IIterator it = getGameObjects().getIterator();
		while (it.hasNext()) {
			GameObject obj = it.getNext();
			if (obj instanceof Flag) {
				Flag flag = (Flag)obj;
				if (flag.getSequenceNumber() > maxFlag) {
					maxFlag = flag.getSequenceNumber();
				}
				
			}
		}
		if(flagNumber == maxFlag) {
			Command cYay = new Command("YAY!");
			Command c = Dialog.show("You have Won!", "You have collected all the flags\nCongratulations!", cYay);
			
			if (c == cYay) {
				Display.getInstance().exitApplication();
			}
		}else {
		getAnt().reachFlag(flagNumber);
		setChanged();
		notifyObservers();
		}
	}
	
	public void collideWithFoodStation() {
		ArrayList<FoodStation> stations = new ArrayList<>();
		
		IIterator it = gameObjects.getIterator();
		
		while(it.hasNext()) {
			GameObject obj = it.getNext();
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
		setChanged();
		notifyObservers();
	}
	
public void collideWithSpider() {
		
	getAnt().collideWithSpider();
	setChanged();
	notifyObservers();
	}
	
	
	public void clockTick() {
		//ant tick
		getAnt().tick();
		
		//spider tick
		
		IIterator it = gameObjects.getIterator();
		while(it.hasNext()){
			GameObject obj = it.getNext();
			if (obj instanceof Spider) {
				obj.tick();
			}
		}
		clockTime++;
		setChanged();
		notifyObservers();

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
		System.out.println();
		IIterator it = gameObjects.getIterator();
		while(it.hasNext()){
			GameObject obj = it.getNext();
			if (obj instanceof Flag) {
				System.out.println(obj.toString());
			}
			
		}
		space();
		it = gameObjects.getIterator();
		while(it.hasNext()){
			GameObject obj = it.getNext();
			if (obj instanceof FoodStation) {
				System.out.println(obj.toString());
			}
		}
		space();
		it = gameObjects.getIterator();
		while(it.hasNext()){
			GameObject obj = it.getNext();
			if (obj instanceof Spider) {
				System.out.println(obj.toString());
			}
		}
		space();
		System.out.println(getAnt().toString());
		space();
		
	}
	
//	public void quitGame() {
//		System.out.println("Please confirm you wish to quit the game     y/n");
//		
//		}
	
	
	
	
	
	
	
}
