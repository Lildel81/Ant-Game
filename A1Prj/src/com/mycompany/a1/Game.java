package com.mycompany.a1;

import com.codename1.ui.Form;
import com.codename1.ui.events.ActionListener;
import com.codename1.ui.Label;
import com.codename1.ui.TextField;
import com.codename1.ui.events.ActionEvent;
import java.lang.String;
//import com.codename1.ui.Label;
//import com.codename1.ui.layouts.BoxLayout;

public class Game extends Form {

	private GameWorld gw;
	private boolean awaitingQuitConfirmation = false;

	public Game() {
		/*
		 * Form hi = new Form("Hi World", BoxLayout.y()); hi.add(new Label("Hi World"));
		 * hi.show();
		 */

		gw = new GameWorld();
		gw.init();
		play();
	}

	public void play() {
		Label myLabel = new Label("Enter a Command:");
		this.addComponent(myLabel);
		final TextField myTextField = new TextField();
		this.addComponent(myTextField);
		this.show();
		myTextField.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				String sCommand = myTextField.getText().toString();
				
				myTextField.clear();

				if (sCommand.length() != 0);
					char command = sCommand.charAt(0);

					if (awaitingQuitConfirmation) {
						if (command == 'y' || command == 'Y') {
							System.exit(0);
						} else {
							System.out.println("Quit Cancelled");
							awaitingQuitConfirmation = false;
						}
						return;
					}

				switch (command) {
				case 'a':
					gw.accelerate();
					break;
				case 'b':
					gw.brake();
					break;
				case 'l':
					gw.turnLeft();
					break;
				case 'r':
					gw.turnRight();
					break;
				case 'c':
					gw.changeFoodConsumptionRate();
					break;
				case '1':
				case '2':
				case '3':
				case '4':
				case '5':
				case '6':
				case '7':
				case '8':
				case '9':
					int flagNumber = command - '0';
					gw.reachFlag(flagNumber);
					break;
				case 'f':
					gw.collideWithFoodStation();
					break;
				case 'g':
					gw.collideWithSpider();
					break;
				case 't':
					gw.clockTick();
					break;
				case 'd':
					gw.display();
					break;
				case 'm':
					gw.displayMap();
					break;
				case 'x':
					quitGame();
					break;
				default:
					System.out.println("Invalide Command");

				} // switch
			} // actionPerformed
		} // new ActionListener()
		); // addActionListener
	} // play

	public void quitGame() {
		System.out.println("Please confirm you wish to quick the game      y/n");
		awaitingQuitConfirmation = true;
	}

}
