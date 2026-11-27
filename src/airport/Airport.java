package airport;

import exceptions.IllegalAirportCode;
import exceptions.IllegalAirportCoordinates;

public class Airport {
	private static final int xMin = -180;
	private static final int xMax = 180;
	private static final int yMin = -90;
	private static final int yMax = 90;
	
	private String name;
	private String code;
	private int x;
	private int y;
	private boolean visible;
	private boolean blinkState;
	
	public Airport(String name, String code, int x, int y) throws IllegalAirportCode, IllegalAirportCoordinates {
		if (!code.matches("[A-Z]{3}")) throw new IllegalAirportCode();
		
		if ((x < xMin) || (x > xMax) || (y < yMin) || (y > yMax)) throw new IllegalAirportCoordinates();
		
		this.name = name;
		this.code = code;
		this.x = x;
		this.y = y;
		this.visible = true;
		this.blinkState = false;
	}

	public String getName() {
		return name;
	}

	public String getCode() {
		return code;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}
	
	public boolean getBlinkState() {
		return blinkState;
	}

	public void setBlinkState(boolean blinkState) {
		this.blinkState = blinkState;
	}

	public boolean isVisible() {
		return visible;
	}
	
	public void setVisible(boolean visible) {
		this.visible = visible;
	}
}
