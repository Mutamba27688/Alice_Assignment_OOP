package ID_27688.Q2;

import java.time.LocalDate;

public class Booking extends Passenger {
    private LocalDate bookingDate;
    private String seatNumber;
    private String travelClass; // Economy/Business/First

    public Booking(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String airportCode, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   LocalDate bookingDate, String seatNumber, String travelClass) {
        super(id, createdDate, updatedDate, airportName, airportCode, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift, passengerName, age, gender, contact);
        if (bookingDate == null) throw new IllegalArgumentException("bookingDate required");
        if (seatNumber == null || seatNumber.isEmpty()) throw new IllegalArgumentException("seatNumber required");
        if (travelClass == null || !(travelClass.equalsIgnoreCase("Economy") || travelClass.equalsIgnoreCase("Business") || travelClass.equalsIgnoreCase("First")))
            throw new IllegalArgumentException("travelClass must be Economy/Business/First");
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = capitalize(travelClass);
    }

    private String capitalize(String s) {
        return s.substring(0,1).toUpperCase() + s.substring(1).toLowerCase();
    }

    public LocalDate getBookingDate() { return bookingDate; }
    public String getSeatNumber() { return seatNumber; }
    public String getTravelClass() { return travelClass; }
}
