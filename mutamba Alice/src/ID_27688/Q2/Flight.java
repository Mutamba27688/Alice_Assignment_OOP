package ID_27688.Q2;

import java.time.LocalDate;

public class Flight extends Airline {
    private String flightNumber;
    private String departure;   // IATA code or airport name
    private String destination; // IATA code or airport name
    private double baseFare;    // > 0

    public Flight(int id, LocalDate createdDate, LocalDate updatedDate,
                  String airportName, String airportCode, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, airportCode, location, airlineName, airlineCode, contactEmail);
        if (flightNumber == null || flightNumber.isEmpty()) throw new IllegalArgumentException("flightNumber required");
        if (departure == null || departure.isEmpty()) throw new IllegalArgumentException("departure required");
        if (destination == null || destination.isEmpty()) throw new IllegalArgumentException("destination required");
        if (baseFare <= 0) throw new IllegalArgumentException("baseFare must be > 0");
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public double getBaseFare() { return baseFare; }
}

