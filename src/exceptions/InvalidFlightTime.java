package exceptions;

public class InvalidFlightTime extends Exception {

	public InvalidFlightTime(int hours, int minutes) {
	    super("Neispravno vreme polaska (" + hours + ":" + minutes + "). Sat: 0-23, minut: 0-59.");
	}
}
