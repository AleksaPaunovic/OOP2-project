package io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import airport.Airport;
import airport.Flight;
import airport.Simulation;
import exceptions.FileException;
import exceptions.IllegalAirportCode;
import exceptions.IllegalAirportCoordinates;
import exceptions.WriteException;
import exceptions.DuplicateAirportCode;
import exceptions.UnknownAirportCode;
import exceptions.InvalidFlightTime;
import exceptions.InvalidFlightDuration;


public class CSVParser implements Parser {

	@Override
	public void save(File file) throws FileException {
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
			bw.write("# AIRPORTS");
			bw.newLine();
			bw.write("CODE,NAME,X,Y");
			bw.newLine();
			for (Airport a : Simulation.getInstance().getAirports()) {
			    bw.write(a.getCode() + "," + a.getName() + "," + a.getX() + "," + a.getY());
			    bw.newLine();
			}
			bw.newLine();
			bw.write("# FLIGHTS");
			bw.newLine();
			bw.write("FROM,TO,DEPARTURE,DURATION");
			bw.newLine();
			for (Flight f : Simulation.getInstance().getFlights()) {
			    String dep = String.format("%02d:%02d", f.getDepartureHours(), f.getDepartureMinutes());
			    bw.write(f.getFrom() + "," + f.getTo() + "," + dep + "," + f.getDuration());
			    bw.newLine();
			}
			
			
		}catch(IOException e) {
			throw new WriteException();
		}

	}

	@Override
	public void load(File file) throws FileException {
	    Simulation.getInstance().clear();

	    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
	        String line;
	        String section = null;
	        int lineNumber = 0;

	        while ((line = br.readLine()) != null) {
	            lineNumber++;
	            line = line.trim();

	            if (line.isEmpty()) continue;
	            if (line.equalsIgnoreCase("# AIRPORTS")) { section = "AIRPORTS"; continue; }
	            if (line.equalsIgnoreCase("# FLIGHTS")) { section = "FLIGHTS"; continue; }
	            if (line.equalsIgnoreCase("CODE,NAME,X,Y")) continue;
	            if (line.equalsIgnoreCase("FROM,TO,DEPARTURE,DURATION")) continue;

	            if (section == null) {
	                throw new FileException("Nedostaje '# AIRPORTS' pre reda "
	                        + lineNumber + ".");
	            }

	            String[] parts = line.split(",");

	            if (section.equals("AIRPORTS")) {
	                readAirportLine(parts, lineNumber);
	            } else {
	                readFlightLine(parts, lineNumber);
	            }
	        }

	    } catch (IOException e) {
	        throw new FileException("Fajl \"" + file.getName() + "\" ne postoji ili ne može da se pročita.");
	    }
	}

	private void readAirportLine(String[] parts, int lineNumber) throws FileException {
	    if (parts.length != 4) {
	        throw new FileException("Red " + lineNumber + ": očekivane su 4 kolone (CODE,NAME,X,Y).");
	    }

	    try {
	        String code = parts[0].trim();
	        String name = parts[1].trim();
	        int x = Integer.parseInt(parts[2].trim());
	        int y = Integer.parseInt(parts[3].trim());
	        Simulation.getInstance().addAirport(name, code, x, y);
	    } catch (NumberFormatException e) {
	        throw new FileException("Red " + lineNumber + ": X i Y koordinate moraju biti brojevi.");
	    } catch (IllegalAirportCode | IllegalAirportCoordinates | DuplicateAirportCode e) {
	        throw new FileException("Red " + lineNumber + ": " + e.getMessage());
	    }
	}

	private void readFlightLine(String[] parts, int lineNumber) throws FileException {
	    if (parts.length != 4) {
	        throw new FileException("Red " + lineNumber + ": očekivane su 4 kolone (FROM,TO,DEPARTURE,DURATION).");
	    }

	    String[] time = parts[2].trim().split(":");
	    if (time.length != 2) {
	        throw new FileException("Red " + lineNumber + ": vreme polaska mora biti u formatu SS:MM.");
	    }

	    try {
	        String from = parts[0].trim();
	        String to = parts[1].trim();
	        int hours = Integer.parseInt(time[0].trim());
	        int minutes = Integer.parseInt(time[1].trim());
	        int duration = Integer.parseInt(parts[3].trim());
	        Simulation.getInstance().addFlight(from, to, hours, minutes, duration);
	    } catch (NumberFormatException e) {
	        throw new FileException("Red " + lineNumber + ": vreme i trajanje moraju biti brojevi.");
	    } catch (UnknownAirportCode | InvalidFlightTime | InvalidFlightDuration e) {
	        throw new FileException("Red " + lineNumber + ": " + e.getMessage());
	    }
	}

}
