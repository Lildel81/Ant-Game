package com.mycompany.a2;

import java.util.Observable;
import java.util.Observer;

import com.codename1.ui.Container;

public class MapView extends Container implements Observer{
	
	private GameWorld gw;
	
	
	public MapView(GameWorld gw) {
		this.gw = gw;
	}
	
	@Override
	public void update(Observable obs, Object arg) {
		gw = (GameWorld)obs;
		
		IIterator it = gw.getGameObjects().getIterator();
		
		while (it.hasNext()) {
			GameObject obj = it.getNext();
			System.out.println(obj);
			
		}
		System.out.println();
		System.out.println();
	}
	
	
	

}
