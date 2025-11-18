package ID_27688.Q2;

import java.time.LocalDate;

public class Payment extends Booking {
    private LocalDate paymentDate;
    private String paymentMethod; // not empty
    private double amountPaid;    // > 0

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String airportCode, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   LocalDate bookingDate, String seatNumber, String travelClass,
                   LocalDate paymentDate, String paymentMethod, double amountPaid) {
        super(id, createdDate, updatedDate, airportName, airportCode, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift, passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass);
        if (paymentDate == null) throw new IllegalArgumentException("paymentDate required");
        if (paymentMethod == null || paymentMethod.isEmpty()) throw new IllegalArgumentException("paymentMethod required");
        if (amountPaid <= 0) throw new IllegalArgumentException("amountPaid must be > 0");
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
    }

    public LocalDate getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }
}
