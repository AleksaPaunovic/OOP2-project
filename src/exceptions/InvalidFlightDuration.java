package exceptions;

public class InvalidFlightDuration extends Exception {

	public InvalidFlightDuration(int duration) {
	    super("Trajanje leta (" + duration + " min) mora biti pozitivan broj.");
	}
}
