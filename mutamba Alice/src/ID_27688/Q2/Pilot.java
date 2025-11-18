package ID_27688.Q2;

import java.time.LocalDate;

public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears; // >= 2

    public Pilot(int id, LocalDate createdDate, LocalDate updatedDate,
                 String airportName, String airportCode, String location,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, airportCode, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare);
        if (pilotName == null || pilotName.isEmpty()) throw new IllegalArgumentException("pilotName required");
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("licenseNumber required");
        if (experienceYears < 2) throw new IllegalArgumentException("experienceYears must be >= 2");
        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }

    public String getPilotName() { return pilotName; }
    public String getLicenseNumber() { return licenseNumber; }
    public int getExperienceYears() { return experienceYears; }
}

