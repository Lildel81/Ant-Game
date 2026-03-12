package com.mycompany.a2;

import com.codename1.ui.Command;
import com.codename1.ui.events.ActionEvent;

public class RightCommand extends Command{

		private GameWorld gw;
		
		public RightCommand(GameWorld gw) {
			super("Right");
			this.gw = gw;
		}
		
		public void actionPerformed(ActionEvent ev) {
			gw.turnRight();
		}
}
