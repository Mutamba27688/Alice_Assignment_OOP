package ID_27688.Q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27688";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Flight Booking System - Q2. Student ID: " + STUDENT_ID);

            // Airport info
            System.out.print("Enter airport name: ");
            String airportName = sc.nextLine().trim();
            System.out.print("Enter airport code (3 uppercase letters): ");
            String airportCode = sc.nextLine().trim().toUpperCase();
            System.out.print("Enter airport location: ");
            String airportLocation = sc.nextLine().trim();

            // Airline info
            System.out.print("Enter airline name: ");
            String airlineName = sc.nextLine().trim();
            System.out.print("Enter airline code (2-4 letters): ");
            String airlineCode = sc.nextLine().trim();
            System.out.print("Enter airline contact email: ");
            String airlineEmail = sc.nextLine().trim();

            // Flight info
            System.out.print("Enter flight number: ");
            String flightNumber = sc.nextLine().trim();
            System.out.print("Enter departure (airport/IATA): ");
            String departure = sc.nextLine().trim();
            System.out.print("Enter destination (airport/IATA): ");
            String destination = sc.nextLine().trim();
            System.out.print("Enter base fare (double, >0): ");
            double baseFare = Double.parseDouble(sc.nextLine().trim());

            // Pilot info
            System.out.print("Enter pilot name: ");
            String pilotName = sc.nextLine().trim();
            System.out.print("Enter pilot license number: ");
            String licenseNumber = sc.nextLine().trim();
            System.out.print("Enter pilot experience years (>=2): ");
            int expYears = Integer.parseInt(sc.nextLine().trim());

            // Cabin crew
            System.out.print("Enter cabin crew name: ");
            String crewName = sc.nextLine().trim();
            System.out.print("Enter role (e.g., Attendant): ");
            String role = sc.nextLine().trim();
            System.out.print("Enter shift (Day/Night): ");
            String shift = sc.nextLine().trim();

            // Passenger info
            System.out.print("Enter passenger name: ");
            String passengerName = sc.nextLine().trim();
            System.out.print("Enter passenger age (>0): ");
            int age = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter passenger gender (Male/Female/Other): ");
            String gender = sc.nextLine().trim();
            System.out.print("Enter passenger contact: ");
            String contact = sc.nextLine().trim();

            // Booking info
            LocalDate bookingDate = LocalDate.now();
            System.out.print("Enter seat number (e.g., 12A): ");
            String seatNumber = sc.nextLine().trim();
            System.out.print("Enter travel class (Economy/Business/First): ");
            String travelClass = sc.nextLine().trim();

            // Payment info
            LocalDate paymentDate = LocalDate.now();
            System.out.print("Enter payment method (e.g., Card, Cash): ");
            String paymentMethod = sc.nextLine().trim();

            // Create Ticket (chain of constructors)
            // Note: we must pass many parameters because of the inheritance chain.
            // Use ids and dates as simple values.
            int id = 1;
            LocalDate now = LocalDate.now();

            System.out.print("Enter amount being paid now (must be > 0): ");
            double amountPaid = Double.parseDouble(sc.nextLine().trim());

            Ticket ticket = new Ticket(
                    id, now, now,
                    airportName, airportCode, airportLocation,
                    airlineName, airlineCode, airlineEmail,
                    flightNumber, departure, destination, baseFare,
                    pilotName, licenseNumber, expYears,
                    crewName, role, shift,
                    passengerName, age, gender, contact,
                    bookingDate, seatNumber, travelClass,
                    paymentDate, paymentMethod, amountPaid,
                    now // issueDate
            );

            // calculate fare
            double computedFare = ticket.calculateFare();

            // Output ticket summary — per output rule append STUDENT_ID (27688)
            System.out.println("=== TICKET SUMMARY " + STUDENT_ID + " ===");
            System.out.println("Ticket Number: " + ticket.getTicketNumber() + " " + STUDENT_ID);
            System.out.println("Issue Date: " + ticket.getIssueDate() + " " + STUDENT_ID);
            System.out.println("Passenger: " + ticket.getPassengerName() + " " + STUDENT_ID);
            System.out.println("Flight: " + ticket.getFlightNumber() + " (" + ticket.getDeparture() + " -> " + ticket.getDestination() + ") " + STUDENT_ID);
            System.out.println("Seat: " + ticket.getSeatNumber() + " Class: " + ticket.getTravelClass() + " " + STUDENT_ID);
            System.out.println("Base Fare: " + ticket.getBaseFare() + " " + STUDENT_ID);
            System.out.println("Calculated Fare (with taxes & discounts): " + computedFare + " " + STUDENT_ID);
            System.out.println("Amount Paid: " + ticket.getAmountPaid() + " " + STUDENT_ID);
            if (ticket.getAmountPaid() < computedFare) {
                System.out.println("Balance due: " + (computedFare - ticket.getAmountPaid()) + " " + STUDENT_ID);
            } else {
                System.out.println("Change/Overpayment: " + (ticket.getAmountPaid() - computedFare) + " " + STUDENT_ID);
            }
            System.out.println("=== END OF TICKET " + STUDENT_ID + " ===");

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage() + " " + STUDENT_ID);
            ex.printStackTrace();
        } finally {
            sc.close();
        }
    }
}