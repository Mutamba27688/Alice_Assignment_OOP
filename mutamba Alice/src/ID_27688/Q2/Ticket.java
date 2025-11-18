package ID_27688.Q2;

import java.time.LocalDate;
import java.util.UUID;

public final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDate createdDate, LocalDate updatedDate,
                  String airportName, String airportCode, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  LocalDate bookingDate, String seatNumber, String travelClass,
                  LocalDate paymentDate, String paymentMethod, double amountPaid,
                  LocalDate issueDate) {
        super(id, createdDate, updatedDate, airportName, airportCode, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift, passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        if (issueDate == null) throw new IllegalArgumentException("issueDate required");
        this.issueDate = issueDate;
        this.ticketNumber = generateTicketNumber();
    }

    private String generateTicketNumber() {
        // simple unique ticket number using UUID substring
        return "TKT-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }

    public String getTicketNumber() { return ticketNumber; }
    public LocalDate getIssueDate() { return issueDate; }

    /**
     * calculateFare() uses:
     * - start from baseFare (from Flight)
     * - taxes = 15% of baseFare
     * - classDiscount: Economy=0%, Business=10%, First=15%
     * returns final fare (double)
     */
    public double calculateFare() {
        double base = getBaseFare();
        double taxes = base * 0.15;
        double subtotal = base + taxes;
        double discountPct = 0.0;
        String cls = getTravelClass();
        if (cls.equalsIgnoreCase("Business")) discountPct = 0.10;
        else if (cls.equalsIgnoreCase("First")) discountPct = 0.15;
        double discount = subtotal * discountPct;
        double finalFare = subtotal - discount;
        return Math.round(finalFare * 100.0) / 100.0; // round to 2 decimals
    }
}
