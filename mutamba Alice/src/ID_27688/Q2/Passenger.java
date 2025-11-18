package ID_27688.Q2;

import java.time.LocalDate;

public class Passenger extends CabinCrew {
    private String passengerName;
    private int age;        // > 0
    private String gender;  // "Male","Female","Other"
    private String contact; // not empty

    public Passenger(int id, LocalDate createdDate, LocalDate updatedDate,
                     String airportName, String airportCode, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {
        super(id, createdDate, updatedDate, airportName, airportCode, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift);
        if (passengerName == null || passengerName.isEmpty()) throw new IllegalArgumentException("passengerName required");
        if (age <= 0) throw new IllegalArgumentException("age must be > 0");
        if (gender == null || !(gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other")))
            throw new IllegalArgumentException("gender must be Male/Female/Other");
        if (contact == null || contact.isEmpty()) throw new IllegalArgumentException("contact required");
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }

    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }
}

