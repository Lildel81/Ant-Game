package com.mycompany.a2;

import com.codename1.ui.Command;
import com.codename1.ui.events.ActionEvent;

public class CollideWithSpiderCommand extends Command{
	
	private GameWorld gw;
	
	public CollideWithSpiderCommand(GameWorld gw) {
		super("Collide With Spider");
		this.gw = gw;
	}
	
	public void actionPerformed(ActionEvent ev) {
		gw.collideWithSpider();
	}

}
