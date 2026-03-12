package com.mycompany.a2;

import java.util.ArrayList;

public class GameObjectCollection implements ICollection{
	
	private ArrayList<GameObject> gameObjects;
	
	public GameObjectCollection() {
		
		this.gameObjects = new ArrayList<>();
	}
	
	public void add(GameObject newObject) {
		gameObjects.add(newObject);
	}
	
	@Override
	public IIterator getIterator() {
		return new GameArrayIterator();
	}
	
	private class GameArrayIterator implements IIterator{
		
		private int currElementIndex;
		
		public GameArrayIterator() {
			currElementIndex = -1;
		}
		
		@Override
		public boolean hasNext() {
			if (gameObjects.size() <= 0) return false;
			if (currElementIndex == gameObjects.size() -1)
				return false;
			return true;
		}
		
		@Override
		public GameObject getNext() {
			
			currElementIndex ++;
			return gameObjects.get(currElementIndex);
		}
	}

}
