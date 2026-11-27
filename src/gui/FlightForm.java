package gui;

import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;

import airport.Simulation;
import exceptions.DepartureTimeFormat;
import exceptions.EmptyField;
import exceptions.InvalidFlightDuration;
import exceptions.InvalidFlightTime;
import exceptions.UnknownAirportCode;

public class FlightForm extends AddForm {
	private TextField flightFrom;
	private TextField flightTo;
	private TextField flightDeparture;
	private TextField fligthDuration;
	
	public FlightForm() {
		super("Dodavanje leta");

		Panel fields = new Panel();
		Label flightFromLabel = new Label("Od:");
		Label flightToLabel = new Label("Do:");
		Label flightDepartureLabel = new Label("Polazak:");
		Label Label = new Label("Trajanje:");
		
		flightFrom = new TextField(10);
		flightTo = new TextField(3);
		flightDeparture = new TextField(3);
		fligthDuration = new TextField(2);
		
		fields.add(flightFromLabel);
		fields.add(flightFrom);
		fields.add(flightToLabel);
		fields.add(flightTo);
		fields.add(flightDepartureLabel);
		fields.add(flightDeparture);
		fields.add(Label);
		fields.add(fligthDuration);
		
		add(fields);
		
		addSubmitPanel();
	}

	@Override
	protected void onSubmit() throws NumberFormatException, InvalidFlightTime, InvalidFlightDuration, UnknownAirportCode, EmptyField, DepartureTimeFormat {
		String from = flightFrom.getText();
		String to = flightTo.getText();
		String departure = flightDeparture.getText();
		String durationString = fligthDuration.getText();
		
		if (from.isEmpty() || to.isEmpty() || departure.isEmpty() || durationString.isEmpty()) throw new EmptyField();
		
		String[] departureTime = departure.split(":");
		
		if (departureTime.length != 2) {
	        throw new DepartureTimeFormat();
	    }
		
		int hours = Integer.parseInt(departureTime[0]);
		int minutes = Integer.parseInt(departureTime[1]);
		int duration = Integer.parseInt(durationString);
		Simulation.getInstance().addFlight(from, to, hours, minutes, duration);
	}

	@Override
	protected void clearFields() {
		flightFrom.setText("");
		flightTo.setText("");
		flightDeparture.setText("");
		fligthDuration.setText("");
	}

}
