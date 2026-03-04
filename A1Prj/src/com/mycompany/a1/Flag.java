package com.mycompany.a1;

import com.codename1.charts.util.ColorUtil;

public class Flag extends Fixed{
	
	private final int sequenceNumber;
	
	public Flag( double x, double y, int sequenceNumber) {
		super("Flag",  10,  GameColors.FLAGCOLOR,  x,  y);
		this.sequenceNumber = sequenceNumber;
	}
	
	//getters
	public int getSequenceNumber() {
		return sequenceNumber;
	}

	@Override
	public void tick() {
		// TODO Auto-generated method stub
		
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
