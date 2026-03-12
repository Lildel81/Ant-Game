package com.mycompany.a2;

import com.codename1.ui.*;
import com.codename1.ui.events.ActionEvent;

public class CollideWithFlagCommand extends Command{
	
	private GameWorld gw;
	
	public CollideWithFlagCommand(GameWorld gw) {
		super("Collide With Flag");
		this.gw = gw;
	}
	
	public void actionPerformed(ActionEvent ev) {
		TextField flagNumber = new TextField();
		flagNumber.setConstraint(TextField.NUMERIC);
		Command cOk = new Command("Ok");
		Command cCancel = new Command("Cancel");
		Command[] cmds = new Command[] {cOk, cCancel};
		Command c = Dialog.show("Which Flag Number?",  flagNumber,  cmds);
				
		if (c == cOk) {
			try {
				int num = Integer.parseInt(flagNumber.getText());
				//System.out.println("The Number is: " + num);
				gw.reachFlag(num);
			}catch (NumberFormatException e) {
			    Dialog.show("Error", "Please enter a valid integer.", "OK", null);
			}
		}else {
			return;
		
		}
	}

}
