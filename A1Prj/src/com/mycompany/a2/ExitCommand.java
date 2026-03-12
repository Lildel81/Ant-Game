package com.mycompany.a2;

import com.codename1.ui.Command;
import com.codename1.ui.Dialog;
import com.codename1.ui.Display;
import com.codename1.ui.events.ActionEvent;

public class ExitCommand extends Command{
	
	private GameWorld gw;
	
	public ExitCommand(GameWorld gw) {
		super("Exit");
		this.gw = gw;
	}
	
	public void actionPerformed(ActionEvent ev) {
		Command cYes = new Command("Yes");
		Command cNo = new Command("No");
		Command[] cmds = new Command[] {cYes, cNo};
		Command c = Dialog.show("Do you want to exit the game?", "Please choose Yes or No", cmds);
		
		if (c == cYes) {
			Display.getInstance().exitApplication();
		}else {
			return;
		}
	}

}
