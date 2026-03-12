package com.mycompany.a2;

import com.codename1.ui.Command;
import com.codename1.ui.events.ActionEvent;

public class CollideWithFoodStationsCommand extends Command{
	
	private GameWorld gw;
	
	public CollideWithFoodStationsCommand(GameWorld gw) {
		super("Collide With Food Station");
		this.gw = gw;
	}
	
	public void actionPerformed(ActionEvent ev) {
		gw.collideWithFoodStation();
	}

}
