package com.mycompany.a2;

import com.codename1.ui.Command;
import com.codename1.ui.Dialog;
import com.codename1.ui.events.ActionEvent;

public class AboutCommand extends Command{
	
	private GameWorld gw;
	
	public AboutCommand(GameWorld gw) {
		super("About");
		this.gw = gw;
	}
	
	public void actionPerformed(ActionEvent ev) {
		Command cOK = new Command("Ok");
		Command c = Dialog.show("Author: Terry Weatherman", "Class: CSC 133 Spring 2026 \n To The Last Flag Version 2", cOK);
		
		if (c == cOK) {
			return;
		}
	}
	
	

}
