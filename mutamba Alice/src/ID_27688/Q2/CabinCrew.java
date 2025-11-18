package ID_27688.Q2;

import java.time.LocalDate;

public class CabinCrew extends Pilot {
    private String crewName;
    private String role;  // not empty
    private String shift; // "Day" or "Night"

    public CabinCrew(int id, LocalDate createdDate, LocalDate updatedDate,
                     String airportName, String airportCode, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, createdDate, updatedDate, airportName, airportCode, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears);
        if (crewName == null || crewName.isEmpty()) throw new IllegalArgumentException("crewName required");
        if (role == null || role.isEmpty()) throw new IllegalArgumentException("role required");
        if (shift == null || !(shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")))
            throw new IllegalArgumentException("shift must be 'Day' or 'Night'");
        this.crewName = crewName;
        this.role = role;
        this.shift = shift.equalsIgnoreCase("Day") ? "Day" : "Night";
    }

    public String getCrewName() { return crewName; }
    public String getRole() { return role; }
    public String getShift() { return shift; }
}

