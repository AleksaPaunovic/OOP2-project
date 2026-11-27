package io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

import airport.Simulation;
import exceptions.DuplicateAirportCode;
import exceptions.FileException;
import exceptions.IllegalAirportCode;
import exceptions.IllegalAirportCoordinates;
import exceptions.InvalidFlightDuration;
import exceptions.InvalidFlightTime;
import exceptions.UnknownAirportCode;

public class JSONParser implements Parser {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private static class AirportDto {
        String code;
        String name;
        int x;
        int y;

        AirportDto(String code, String name, int x, int y) {
            this.code = code;
            this.name = name;
            this.x = x;
            this.y = y;
        }
    }

    private static class FlightDto {
        String from;
        String to;
        String departure;
        int duration;

        FlightDto(String from, String to, String departure, int duration) {
            this.from = from;
            this.to = to;
            this.departure = departure;
            this.duration = duration;
        }
    }

    private static class DataDto {
        List<AirportDto> airports;
        List<FlightDto> flights;
    }

    public void save(File file) throws FileException {
        DataDto data = new DataDto();
        data.airports = new ArrayList<>();
        for (airport.Airport a : Simulation.getInstance().getAirports()) {
            data.airports.add(new AirportDto(a.getCode(), a.getName(), a.getX(), a.getY()));
        }

        data.flights = new ArrayList<>();
        for (airport.Flight f : Simulation.getInstance().getFlights()) {
            String departure = String.format("%02d:%02d", f.getDepartureHours(), f.getDepartureMinutes());
            data.flights.add(new FlightDto(f.getFrom(), f.getTo(), departure, f.getDuration()));
        }

        Path path = file.toPath();
        try (BufferedWriter bw = Files.newBufferedWriter(path)) {
            bw.write(gson.toJson(data));
        } catch (IOException e) {
            throw new FileException("Ne mogu da sačuvam fajl \"" + file.getName()
                    + "\". Proverite da li imate dozvolu za upis ili da li je fajl otvoren u drugom programu.");
        }
    }

    public void load(File file) throws FileException {
        Path path = Paths.get(file.getPath());

        if (!Files.exists(path)) {
            throw new FileException("Fajl \"" + file.getName() + "\" ne postoji.");
        }

        DataDto data;
        try (BufferedReader br = Files.newBufferedReader(path)) {
            data = gson.fromJson(br, DataDto.class);
        } catch (IOException e) {
            throw new FileException("Fajl \"" + file.getName() + "\" ne može da se pročita.");
        } catch (JsonSyntaxException e) {
            throw new FileException("Fajl \"" + file.getName() + "\" nije ispravan JSON. Proverite format.");
        }

        if (data == null || data.airports == null || data.flights == null) {
            throw new FileException(
                    "Fajl nema očekivanu strukturu — nedostaje \"airports\" ili \"flights\" niz.");
        }

        Simulation.getInstance().clear();

        for (AirportDto a : data.airports) {
            readAirport(a);
        }

        for (FlightDto f : data.flights) {
            readFlight(f);
        }
    }

    private void readAirport(AirportDto a) throws FileException {
        if (a.code == null || a.name == null) {
            throw new FileException("Aerodrom u fajlu nema popunjen kod ili naziv.");
        }
        try {
            Simulation.getInstance().addAirport(a.name, a.code, a.x, a.y);
        } catch (IllegalAirportCode | IllegalAirportCoordinates | DuplicateAirportCode e) {
            throw new FileException("Aerodrom \"" + a.code + "\": " + e.getMessage());
        }
    }

    private void readFlight(FlightDto f) throws FileException {
        if (f.departure == null) {
            throw new FileException("Let " + f.from + " -> " + f.to + " nema popunjeno vreme polaska.");
        }

        String[] time = f.departure.split(":");
        if (time.length != 2) {
            throw new FileException("Let " + f.from + " -> " + f.to + ": vreme polaska mora biti u formatu SS:MM.");
        }

        try {
            int hours = Integer.parseInt(time[0].trim());
            int minutes = Integer.parseInt(time[1].trim());
            Simulation.getInstance().addFlight(f.from, f.to, hours, minutes, f.duration);
        } catch (NumberFormatException e) {
            throw new FileException("Let " + f.from + " -> " + f.to + ": vreme mora sadržati brojeve.");
        } catch (UnknownAirportCode | InvalidFlightTime | InvalidFlightDuration e) {
            throw new FileException("Let " + f.from + " -> " + f.to + ": " + e.getMessage());
        }
    }
}