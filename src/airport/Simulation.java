package airport;

import java.util.ArrayList;
import java.util.List;

import exceptions.DuplicateAirportCode;
import exceptions.IllegalAirportCode;
import exceptions.IllegalAirportCoordinates;
import exceptions.InvalidFlightDuration;
import exceptions.InvalidFlightTime;
import exceptions.UnknownAirportCode;

public class Simulation {
	private ArrayList<Airport> airports;
	private ArrayList<Flight> flights;
	private List<DataChangeListener> listeners;
	private static Simulation instance = null;
	
	private Simulation() {
		airports = new ArrayList<Airport>();
		flights = new ArrayList<Flight>();
		listeners = new ArrayList<DataChangeListener>();
	}
	
	public static Simulation getInstance() {
		if (instance == null) {
			instance = new Simulation();
		}
		return instance;
	}
	
	public void addAirport(String name, String code, int x, int y) throws IllegalAirportCode, IllegalAirportCoordinates, DuplicateAirportCode {
		for(Airport a : Simulation.getInstance().getAirports()) {
			if (a.getCode().equals(code)) throw new DuplicateAirportCode(code);
		}
		
		Airport airport = new Airport(name, code, x, y);
		airports.add(airport);
		notifyListeners();
	}
	
	public void addFlight(String from, String to, int departureHours, int departureMinutes, int duration) throws InvalidFlightTime, InvalidFlightDuration, UnknownAirportCode {
		boolean fromExists = false, toExists = false;
	    for (Airport a : airports) {
	        if (a.getCode().equals(from)) fromExists = true;
	        if (a.getCode().equals(to)) toExists = true;
	    }
	    if (!fromExists) throw new UnknownAirportCode(from);
	    if (!toExists) throw new UnknownAirportCode(to);
		
		Flight flight = new Flight(from, to, departureHours, departureMinutes, duration);
		flights.add(flight);
		notifyListeners();
	}

	public ArrayList<Airport> getAirports() {
		return airports;
	}

	public ArrayList<Flight> getFlights() {
		return flights;
	}
	
	public void addListener(DataChangeListener listener) {
        listeners.add(listener);
    }
	
	private void notifyListeners() {
        for (DataChangeListener l : listeners) {
            l.onDataChanged();
        }
    }

	public void clear() {
	    airports.clear();
	    flights.clear();
	    notifyListeners();
	}
	
}
