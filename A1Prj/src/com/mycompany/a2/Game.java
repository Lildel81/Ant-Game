package com.mycompany.a2;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Button;
import com.codename1.ui.Command;
import com.codename1.ui.Component;
import com.codename1.ui.Container;
import com.codename1.ui.Form;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.layouts.FlowLayout;
import com.codename1.ui.plaf.Border;
import com.codename1.ui.plaf.Style;


public class Game extends Form {

	private GameWorld gw;
	private MapView mv;
	private ScoreView sv;
	//private boolean awaitingQuitConfirmation = false;
	

	public Game() {
		//create the objects
		gw = new GameWorld();
		gw.init();
		mv = new MapView(gw);
		sv = new ScoreView(gw);
		
		//add observers
		gw.addObserver(mv);
		gw.addObserver(sv);
		
		//set the layout of the game
		this.setLayout(new BorderLayout());
		
		//Make toolbar
		Toolbar myToolbar = new Toolbar();
		setToolbar(myToolbar);
		//add features to the toolbar
		Command prefMenuItem = new Command("Preferences");
		myToolbar.addCommandToSideMenu(prefMenuItem);
		//Command helpMenuItem = new Command("Help");
		//myToolbar.addCommandToRightBar(helpMenuItem);
		myToolbar.setTitle("To The Last Flag Game");
		
		
		//create the layout of the GUI
		Container rightArea = new Container(new BoxLayout(BoxLayout.Y_AXIS));
		rightArea.getAllStyles().setPadding(Component.TOP,  100);
		Container leftArea = new Container(new BoxLayout(BoxLayout.Y_AXIS));
		leftArea.getAllStyles().setPadding(Component.TOP, 100);
		Container bottomArea = new Container(new FlowLayout(Component.CENTER));
		mv.getAllStyles().setBorder(Border.createLineBorder(3, ColorUtil.rgb(255, 0, 0)));
		
		this.add(BorderLayout.EAST, rightArea);
		this.add(BorderLayout.WEST, leftArea);
		this.add(BorderLayout.SOUTH, bottomArea);
		
		this.add(BorderLayout.NORTH, sv);
		this.add(BorderLayout.CENTER, mv);

		//create, and link buttons and key binds to commands
		Command accelerateCommand = new AccelerateCommand(gw);
		Button accelerateButton = new Button(accelerateCommand);
		styleSideButtons(accelerateButton);
		addKeyListener('a', accelerateCommand);
		myToolbar.addCommandToSideMenu(accelerateCommand);
		
		Command brakeCommand = new BrakeCommand(gw);
		Button brakeButton = new Button(brakeCommand);
		styleSideButtons(brakeButton);
		addKeyListener('b', brakeCommand);
		
		Command leftCommand = new LeftCommand(gw);
		Button leftButton = new Button(leftCommand);
		styleSideButtons(leftButton);
		addKeyListener('l', leftCommand);
		
		Command rightCommand = new RightCommand(gw);
		Button rightButton = new Button(rightCommand);
		styleSideButtons(rightButton);
		addKeyListener('r', rightCommand);
		
		
		Command collideWithFlagCommand = new CollideWithFlagCommand(gw);
		Button collideWithFlagButton = new Button(collideWithFlagCommand);
		styleBottomButtons(collideWithFlagButton);
		//addKeyListener('f', collideWithFlagCommand);
	
		Command collideWithSpiderCommand = new CollideWithSpiderCommand(gw);
		Button collideWithSpiderButton = new Button(collideWithSpiderCommand);
		styleBottomButtons(collideWithSpiderButton);
		addKeyListener('g', collideWithSpiderCommand);

		
		Command collideWithFoodStationsCommand = new CollideWithFoodStationsCommand(gw);
		Button collideWithFoodStationsButton = new Button(collideWithFoodStationsCommand);
		styleBottomButtons(collideWithFoodStationsButton);
		addKeyListener('f', collideWithFoodStationsCommand);

		
		Command tickCommand = new TickCommand(gw);
		Button tickButton = new Button(tickCommand);
		styleSideButtons(tickButton);
		addKeyListener('t', tickCommand);
		
		Command setFoodConsumptionRateCommand = new SetFoodConsumptionCommand(gw);
		addKeyListener('c', setFoodConsumptionRateCommand);
		
		//extra keybinds
		Command exitCommand = new ExitCommand(gw);
		myToolbar.addCommandToSideMenu(exitCommand);
		
		Command toggleSoundCommand = new ToggleSoundCommand(gw);
		myToolbar.addCommandToSideMenu(toggleSoundCommand);;
		
		Command aboutCommand = new AboutCommand(gw);
		myToolbar.addCommandToSideMenu(aboutCommand);
		
		Command helpCommand = new HelpCommand(gw);
		myToolbar.addCommandToRightBar(helpCommand);
		

		
		
		//add buttons to the GUI
		leftArea.add(accelerateButton);
		leftArea.add(leftButton);
		rightArea.add(brakeButton);
		rightArea.add(rightButton);
		bottomArea.add(collideWithFlagButton);
		bottomArea.add(collideWithSpiderButton);
		bottomArea.add(collideWithFoodStationsButton);
		bottomArea.add(tickButton);
			
		//show everything on the GUI
		this.show();
		//play();
	}

	

	/*public void quitGame() {
		System.out.println("Please confirm you wish to quick the game      y/n");
		awaitingQuitConfirmation = true;
	}*/
	
	//helper to style the side buttons and tick button
	public void styleSideButtons(Button b) {
		b.getAllStyles().setBgColor(ColorUtil.BLUE);
		b.getAllStyles().setBgTransparency(255);
		b.getAllStyles().setFgColor(ColorUtil.WHITE);
		b.getAllStyles().setBorder(Border.createLineBorder(4, ColorUtil.WHITE));
		Style s = b.getAllStyles();
			s.setPadding(Component.TOP,  5);
			s.setPadding(Component.BOTTOM,  5);
	}
	//helper to style the bottom buttons
	public void styleBottomButtons(Button b) {
		b.getAllStyles().setBgColor(ColorUtil.BLUE);
		b.getAllStyles().setBgTransparency(255);
		b.getAllStyles().setFgColor(ColorUtil.WHITE);
		b.getAllStyles().setBorder(Border.createLineBorder(4, ColorUtil.WHITE));
		Style s = b.getAllStyles();
			s.setPadding(Component.TOP,  5);
			s.setPadding(Component.BOTTOM,  5);
			s.setPadding(Component.LEFT,  8);
			s.setPadding(Component.RIGHT,  8);
	}

}



































/*public void play() {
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
} // play*/
