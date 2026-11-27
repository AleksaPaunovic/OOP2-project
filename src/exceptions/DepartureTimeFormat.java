package exceptions;

public class DepartureTimeFormat extends Exception {
	public DepartureTimeFormat() {
		super("Vreme polaska mora biti u formatu SS:MM");
	}
}
