package ui;

import model.Flight;

import model.Passenger;
import model.Booking;
import service.FlightService;
import service.PassengerService;
import service.BookingService;
import util.InputValidator;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class AdminUi{

    public static void mainMenu() {
        Scanner sc = new Scanner(System.in);

        FlightService flightService = new FlightService();
        PassengerService passengerService = new PassengerService();
        BookingService bookingService = new BookingService();

        while (true) {
            System.out.println("\n========= AeroAdmin Panel =========");
            System.out.println("1. Add Flight");
            System.out.println("2. View Flights");
            System.out.println("3. Delete Flight");
            System.out.println("4. Add Passenger");
            System.out.println("5. View Passengers");
            System.out.println("6. Book Flight");
            System.out.println("7. View Bookings");
            System.out.println("8. Cancel Booking");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Flight Name: ");
                        String name = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidName(name)) {
                            System.out.println("Invalid flight name.");
                            break;
                        }

                        System.out.print("Source: ");
                        String source = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidName(source)) {
                            System.out.println("Invalid source.");
                            break;
                        }

                        System.out.print("Destination: ");
                        String dest = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidName(dest)) {
                            System.out.println("Invalid destination.");
                            break;
                        }

                        System.out.print("Departure Time: ");
                        String dep = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidTime(dep)) {
                            System.out.println("Invalid departure time.");
                            break;
                        }

                        System.out.print("Arrival Time: ");
                        String arr = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidTime(arr)) {
                            System.out.println("Invalid arrival time.");
                            break;
                        }

                        System.out.print("Total Seats: ");
                        int total = sc.nextInt();
                        System.out.println("_______________________________________");
                        sc.nextLine();

                        if (total <= 0) {
                            System.out.println("Seats must be positive.");
                            break;
                        }

                        Flight flight = new Flight(0, 
                        		name,
                        		source,
                        		dest,
                        		dep,
                        		arr, 
                        		total,
                        		total);
                        flightService.addFlight(flight);
                        System.out.println("----------------------------------------------------------------");
                        System.out.println("-----------------Flight added successfully.---------------------");
                        System.out.println("----------------------------------------------------------------");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                

                case 2: 
                    try {
                        List<Flight> flights = flightService.getAllFlights();
                        for (Flight f : flights) {
                            System.out.println(f);
                        }
                        System.out.println("---------------------------------------");                                      
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                

                case 3: 
                    try {
                        System.out.print("Enter Flight ID to delete: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("_______________________________________");
                        flightService.deleteFlight(id);
                        System.out.println("Flight deleted.");
                        System.out.println("---------------------------------------");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                

                case 4: {
                    try {
                        System.out.print("Passenger Name: ");
                        String name = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidName(name)) {
                            System.out.println("Invalid name.");
                            break;
                        }

                        System.out.print("Gender: ");
                        String gender = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidName(gender)) {
                            System.out.println("Invalid gender.");
                            break;
                        }

                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidAge(age)) {
                            System.out.println("Invalid age.");
                            break;
                        }

                        System.out.print("Contact: ");
                        String contact = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidContact(contact)) {
                            System.out.println("Invalid contact number.");
                            break;
                        }

                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.println("_______________________________________");
                        if (!InputValidator.isValidEmail(email)) {
                            System.out.println("Invalid email.");
                            break;
                        }

                        Passenger p = new Passenger(0, name, gender, age, contact, email);
                        passengerService.addPassenger(p);
                        System.out.println("Passenger added.");
                        System.out.println("---------------------------------------");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }

                case 5:
                    try {
                        List<Passenger> list = passengerService.getAllPassengers();
                        for (Passenger p : list) {
                            System.out.println(p);
                        }
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                

                case 6:
                    try {
                        System.out.print("Enter Flight ID: ");
                        int flightId = sc.nextInt();
                        System.out.println("_______________________________________");
                        System.out.print("Enter Passenger ID: ");
                        int passengerId = sc.nextInt();
                        System.out.println("_______________________________________");
                        System.out.print("Enter Seat Count: ");
                        int seats = sc.nextInt();
                        sc.nextLine();
                        System.out.println("_______________________________________");

                        if (seats <= 0) {
                            System.out.println("Invalid seat count.");
                            break;
                        }

                        bookingService.bookFlight(flightId, passengerId, seats);
                        System.out.println("Flight booked successfully.");
                        System.out.println("---------------------------------------");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                

                case 7:
                    try {
                        List<Booking> list = bookingService.getAllBookings();
                        for (Booking b : list) {
                            System.out.println(b);
                        }
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                

                case 8 : 
                    try {
                        System.out.print("Enter Booking ID to cancel: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("_______________________________________");
                        bookingService.cancelBooking(id);
                        System.out.println("Booking canceled.");
                        System.out.println("---------------------------------------");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
              

                case 9: 
                    System.out.println("Exiting...............................................................");
                    System.out.println("----------------------------------------------------------- Thank you!");
                    System.out.println("For Visiting..........................................................");
                    return;
                

                default:
                	System.out.println("Invalid choice. Try again.");
                	 System.out.println("---------------------------------------");
            }
        }
    }
}
