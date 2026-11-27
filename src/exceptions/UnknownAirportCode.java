package exceptions;

public class UnknownAirportCode extends Exception {

	public UnknownAirportCode(String code) {
	    super("Aerodrom sa kodom \"" + code + "\" ne postoji. Prvo ga dodajte.");
	}

}
