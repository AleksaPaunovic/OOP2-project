package exceptions;

public class DuplicateAirportCode extends Exception {
	
	public DuplicateAirportCode(String code) {
		super("Aerodrom sa kodom " + code + " je već unet. Ne možete ga uneti više puta.");
	}
	
}
