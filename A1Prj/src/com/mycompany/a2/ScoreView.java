package com.mycompany.a2;

import java.util.Observable;
import java.util.Observer;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.CheckBox;
import com.codename1.ui.Component;
import com.codename1.ui.Container;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.FlowLayout;
import com.codename1.ui.layouts.GridLayout;

public class ScoreView extends Container implements Observer {

	GameWorld gw;
	private int time;
	private int lives;
	private int health;
	private int food;
	private int lastFlag;
	private boolean sound;
	
	Label timeLabel;
	Label livesLabel;
	Label healthLabel;
	Label foodLabel;
	Label lastFlagLabel;
	Label soundLabel;
	
	public ScoreView(GameWorld gw) {
		//set the values for each from the GameWorld
		time = gw.getClockTime();
		lives = gw.getAnt().getNumberOfLives();
		health = gw.getAnt().getHealthLevel();
		food = gw.getAnt().getFoodLevel();
		lastFlag = gw.getAnt().getLastFlagReached();
		sound = gw.getSound();
		
		
		//set the layout (This is not for the main view, just the ScoreView, in the main view, I'll add scoreview to the borderlayout.north)
		this.setLayout(new FlowLayout(Component.CENTER));
		this.getAllStyles().setPadding(Component.LEFT,  5);
		this.getAllStyles().setPadding(Component.RIGHT,  5);
		
		//create the labels
		timeLabel = new Label("Time: " + time);
		livesLabel = new Label("Lives Left: " + lives);
		healthLabel = new Label("Health Level: " + health);
		foodLabel = new Label("Food Level: " + food);
		lastFlagLabel = new Label("Last Flag Reached: " + lastFlag);
		soundLabel = new Label("Sound:  OFF");
		
		//Style the labels
		labelColor(timeLabel);
		labelColor(livesLabel);
		labelColor(healthLabel);
		labelColor(foodLabel);
		labelColor(lastFlagLabel);
		labelColor(soundLabel);
		
		//add the labels to the container
		this.add(timeLabel);
		this.add(livesLabel);
		this.add(healthLabel);
		this.add(foodLabel);
		this.add(lastFlagLabel);
		this.add(soundLabel);
		
		
		
	}
	
	//required getters
	public boolean getSound() {
		return sound;
	}
	
	//required setters
	public void setSound(boolean sound) {
		this.sound = sound;
	}

	@Override
	public void update(Observable observable, Object data) {
		GameWorld gw = (GameWorld)observable;
		
		timeLabel.setText("Time: " + gw.getClockTime());
		livesLabel.setText("Lives Left: " + gw.getAnt().getNumberOfLives());
		healthLabel.setText("health Level: " + gw.getAnt().getHealthLevel());
		foodLabel.setText("Food Level: " + gw.getAnt().getFoodLevel());
		lastFlagLabel.setText("Last Flag Reached: " + gw.getAnt().getLastFlagReached());
		
		if(gw.getSound()) {
			soundLabel.setText("Sound:  ON");
		}else {
			soundLabel.setText("Sound:  OFF");
		}
		
		this.revalidate();
		
	}
	//helper to style the labels.
	private void labelColor(Label l) {
		l.getAllStyles().setFgColor(ColorUtil.BLUE);
		l.getAllStyles().setMargin(Component.LEFT,  30);
		l.getAllStyles().setMargin(Component.RIGHT,  30);
	}

}
