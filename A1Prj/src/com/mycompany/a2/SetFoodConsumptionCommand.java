package com.mycompany.a2;

import com.codename1.ui.Command;
import com.codename1.ui.Dialog;
import com.codename1.ui.TextField;
import com.codename1.ui.events.ActionEvent;

public class SetFoodConsumptionCommand extends Command{
	
	private GameWorld gw;
	
	public SetFoodConsumptionCommand(GameWorld gw) {
		super("Set Food Consumption Rate");
		this.gw = gw;
	}

	public void actionPerformed(ActionEvent ev) {
		TextField rate = new TextField();
		rate.setConstraint(TextField.NUMERIC);
		Command cOK = new Command("Ok");
		Command cCancel = new Command("Cancel");
		Command[] cmds = new Command[] {cOK, cCancel};
		Command c = Dialog.show("Enter New Food Consumption Rate", rate, cmds);
		
		if (c == cOK) {
			try {
				int num = Integer.parseInt(rate.getText());
				gw.getAnt().setFoodconsumption(num);
			}catch (NumberFormatException e) {
				Dialog.show("Error",  "Please enter a valid integer.", "OK", null);
			}
		}else {
				return;
			}
	}
	
}
