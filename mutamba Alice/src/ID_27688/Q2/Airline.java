package ID_27688.Q2;

import java.time.LocalDate;

public class Airline extends Airport {
    private String airlineName;
    private String airlineCode; // 2-4 letters
    private String contactEmail; // valid email

    public Airline(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String airportCode, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, airportCode, location);
        if (airlineName == null || airlineName.isEmpty()) throw new IllegalArgumentException("airlineName required");
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) throw new IllegalArgumentException("airlineCode must be 2-4 letters");
        if (contactEmail == null || !contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new IllegalArgumentException("invalid contactEmail");
        this.airlineName = airlineName;
        this.airlineCode = airlineCode.toUpperCase();
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
    public String getContactEmail() { return contactEmail; }
}

