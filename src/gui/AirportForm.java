package gui;

import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;

import airport.Simulation;
import exceptions.DuplicateAirportCode;
import exceptions.EmptyField;
import exceptions.IllegalAirportCode;
import exceptions.IllegalAirportCoordinates;

public class AirportForm extends AddForm {
	private TextField airportName;
	private TextField airportCode;
	private TextField airportX;
	private TextField airportY;
	
	public AirportForm() {
		super("Dodavanje aerodroma");

		Panel fields = new Panel();
		Label airportNameLabel = new Label("Naziv:");
		Label airportCodeLabel = new Label("Kod:");
		Label airportXLabel = new Label("X koordinata:");
		Label airportYLabel = new Label("Y koordinata:");
		
		airportName = new TextField(10);
		airportCode = new TextField(3);
		airportX = new TextField(3);
		airportY = new TextField(2);
		
		fields.add(airportNameLabel);
		fields.add(airportName);
		fields.add(airportCodeLabel);
		fields.add(airportCode);
		fields.add(airportXLabel);
		fields.add(airportX);
		fields.add(airportYLabel);
		fields.add(airportY);
		
		add(fields);
		
		addSubmitPanel();
	}

	@Override
	protected void onSubmit() throws NumberFormatException, IllegalAirportCode, IllegalAirportCoordinates, DuplicateAirportCode, EmptyField {
		String name = airportName.getText();
		String code = airportCode.getText();
		String xString = airportX.getText();
		String yString = airportY.getText();
		
		if (name.isEmpty() || code.isEmpty() || xString.isEmpty() || yString.isEmpty()) throw new EmptyField();
		
		int x = Integer.parseInt(xString);
		int y = Integer.parseInt(yString);
		
		Simulation.getInstance().addAirport(name, code, x, y);
	}

	@Override
	protected void clearFields() {
		airportName.setText("");
		airportCode.setText("");
		airportX.setText("");
		airportY.setText("");
	}

}
