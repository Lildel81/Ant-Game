package com.mycompany.a2;

import com.codename1.charts.util.ColorUtil;

public class Flag extends Fixed{
	
	private final int sequenceNumber;
	private boolean finalFlag;
	
	public Flag( double x, double y, int sequenceNumber, boolean finalFlag) {
		super("Flag",  10,  GameColors.FLAGCOLOR,  x,  y);
		this.sequenceNumber = sequenceNumber;
		this.finalFlag = finalFlag;
	}
	
	//getters
	public int getSequenceNumber() {
		return sequenceNumber;
	}
	
	public boolean getFinalFlag() {
		return finalFlag;
	}

	@Override
	public void tick() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void setFoodLevel(int foodLevel) {
		
	}
	
	@Override
	public void setColor(int color) {
		
	}
	
	@Override
	public void setLocation(double x, double y) {
		
	}
	
	public String toString() {
		int r = ColorUtil.red(getColor());
		int g = ColorUtil.green(getColor());
		int b = ColorUtil.blue(getColor());
		int size = getSize();
		int x = getX();
		int y = getY();
		return("Flag -- Location: " + x + ", " + y + " Color: [" +r+","+g+","+b+"] Size: " + size + " SeqNum: " + sequenceNumber);
		
	}
	

}
