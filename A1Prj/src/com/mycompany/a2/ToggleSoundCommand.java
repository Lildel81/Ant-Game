package com.mycompany.a2;

import com.codename1.ui.Command;
import com.codename1.ui.events.ActionEvent;

public class ToggleSoundCommand extends Command{
	
	private GameWorld gw;
	
	public ToggleSoundCommand(GameWorld gw) {
		super("Sound Toggle");
		this.gw = gw;
	}
	
	public void actionPerformed(ActionEvent ev) {
		if (gw.getSound() == false) {
			gw.setSound(true);
		}else {
			gw.setSound(false);
		}
	
	}

}
