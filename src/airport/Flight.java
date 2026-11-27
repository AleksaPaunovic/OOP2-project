package airport;

import exceptions.InvalidFlightDuration;
import exceptions.InvalidFlightTime;

public class Flight {
	private String from;
	private String to;
	private int departureHours;
	private int departureMinutes;
	private int duration;
	
	public Flight(String from, String to, int departureHours, int departureMinutes, int duration) throws InvalidFlightTime, InvalidFlightDuration {
		if (departureHours < 0 || departureHours > 23 || departureMinutes < 0 || departureMinutes > 59) {
            throw new InvalidFlightTime(departureHours, departureMinutes);
        }
        if (duration <= 0) {
            throw new InvalidFlightDuration(duration);
        }
		
		this.from = from;
		this.to = to;
		this.departureHours = departureHours;
		this.departureMinutes = departureMinutes;
		this.duration = duration;
	}

	public String getFrom() {
		return from;
	}

	public String getTo() {
		return to;
	}

	public int getDepartureHours() {
		return departureHours;
	}

	public int getDepartureMinutes() {
		return departureMinutes;
	}

	public int getDuration() {
		return duration;
	}
}
