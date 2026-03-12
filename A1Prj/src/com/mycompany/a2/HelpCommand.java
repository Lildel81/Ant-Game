package com.mycompany.a2;

import com.codename1.components.SpanLabel;
import com.codename1.ui.Button;
import com.codename1.ui.Command;
import com.codename1.ui.Component;
import com.codename1.ui.Dialog;
import com.codename1.ui.Label;
import com.codename1.ui.events.ActionEvent;
import com.codename1.ui.layouts.BoxLayout;

public class HelpCommand extends Command{
	
	private GameWorld gw;
	
	public HelpCommand(GameWorld gw) {
		super("Help");
		this.gw = gw;
	}
	

	public void actionPerformed(ActionEvent ev) {
		Command cOk = new Command("OK");
		Command c = Dialog.show("Commands to play the game", "a -- Accelerate\nb -- Brake\nl -- Turn Left\nr -- Turn Right\nc -- Set Food Consumption Rate\nf -- Collide with Food Station\ng -- Collide with Spider\nt -- Tick the Clock", cOk);
		if (c == cOk) {
			return;
		}
	}

}
