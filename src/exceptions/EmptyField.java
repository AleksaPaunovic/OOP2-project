package exceptions;

public class EmptyField extends Exception{
	
	public EmptyField() {
		super("Sva polja moraju biti popunjena!");
	}
}
