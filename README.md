# OOP2-project
# Airport and Flight Visualization (Java)

A Java desktop application for entering, managing, and visualizing airports and flights, built as a university project for the Object-Oriented Programming 2 course at the School of Electrical Engineering, University of Belgrade (ETF). The project has three phases; this repository implements **Phase A and Phase B**.

## Features

### Phase A: Data entry and display
- Enter airports with a name, a unique three-letter uppercase code, and coordinates (x in [-180, 180], y in [-90, 90])
- Enter flights with a departure airport, arrival airport, departure time, and duration in minutes
- Airports and flights are shown in lists inside the application
- Save and load data in **CSV** and **JSON** formats from the File menu
- Validation with specific error messages: illegal airport code, duplicate code, coordinates out of range, unknown airport in a flight, wrong time format, invalid duration, empty fields
- Clear error dialogs for file problems (unreadable file, wrong format)
- Automatic shutdown after 60 seconds of inactivity, with a countdown dialog in the last 5 seconds that lets the user continue working

### Phase B: Map visualization
- Airports are drawn on a map at positions computed from their coordinates, with the airport code next to each one
- Clicking an airport selects it and makes it blink red; clicking it again deselects it
- A side list of all airports with a checkbox that shows or hides each airport on the map
- The inactivity timer is paused while an airport is selected

## Architecture

The code is organized into packages with clear responsibilities:

| Package | Responsibility |
|---|---|
| `airport` | Data model (`Airport`, `Flight`) and the `Simulation` class that holds all data |
| `exceptions` | Custom exceptions for each kind of invalid input or file problem |
| `gui` | Windows, forms, lists, menu, error dialog, and the map (`MainFrame`, `AirportMap`, ...) |
| `io` | File handling: a `Parser` interface with `CSVParser` and `JSONParser` implementations |
| `timer` | `InactivityTimer`, which runs in its own thread |

Design choices:
- **Singleton:** `Simulation` and `InactivityTimer` each have a single shared instance.
- **Observer:** `Simulation` notifies listeners (`DataChangeListener`) when data changes, so the lists and the map update without being tightly coupled to the model.
- **Interchangeable parsers:** CSV and JSON loading and saving both implement the same `Parser` interface, so the menu code does not depend on the file format.
- **Threads:** one thread drives the blinking of the selected airport, and another measures inactivity. Shared data access is synchronized.
- **Exceptions:** all validation and file errors are thrown as custom exceptions and shown to the user as clear messages.

## Tech stack

- Java (JDK 8 or newer)
- AWT for the graphical interface
- [Gson 2.10](https://github.com/google/gson) for JSON (included in `lib/`)

## File formats

**CSV:** one file with two sections.
```
# AIRPORTS
CODE,NAME,X,Y
BEG,Belgrade Nikola Tesla,10,45
# FLIGHTS
FROM,TO,DEPARTURE,DURATION
BEG,IST,06:45,95
```

**JSON:** an object with `airports` and `flights` arrays.
```json
{
  "airports": [{"code": "BEG", "name": "Belgrade Nikola Tesla", "x": 10, "y": 45}],
  "flights": [{"from": "BEG", "to": "IST", "departure": "06:45", "duration": 95}]
}
```
