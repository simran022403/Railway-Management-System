import java.util.ArrayList;
import java.util.Scanner;

// Helper classes to replace DB tables
class Train {
    int trainId;
    String trainName;
    String source;
    String destination;
    String departureTime;
    String arrivalTime;
    String status;

    public Train(int trainId, String trainName, String source, String destination, String departureTime, String arrivalTime) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "On Time"; // Default status
    }
}

class Seat {
    int trainId;
    int totalSeats;
    int availableSeats;

    public Seat(int trainId, int totalSeats) {
        this.trainId = trainId;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }
}

class Booking {
    String passengerName;
    int trainId;
    int seatNumber;
    String status;

    public Booking(String passengerName, int trainId, int seatNumber, String status) {
        this.passengerName = passengerName;
        this.trainId = trainId;
        this.seatNumber = seatNumber;
        this.status = status;
    }
}

public class RailwaySystem {
    Scanner sc = new Scanner(System.in);
    
    // In-memory lists to store data instead of DB tables
    private ArrayList<Train> trainsList = new ArrayList<>();
    private ArrayList<Seat> seatsList = new ArrayList<>();
    private ArrayList<Booking> bookingsList = new ArrayList<>();
    
    private int trainIdCounter = 1; // Auto-increment replacement

    // 1. Add Train with Schedule
    public void addTrain() {
        try {
            System.out.println("\n--- Enter Train Details ---");
            System.out.print("Enter Train Name: ");
            String name = sc.nextLine();
            System.out.print("Source: ");
            String src = sc.nextLine();
            System.out.print("Destination: ");
            String dest = sc.nextLine();
            System.out.print("Departure Time (HH:MM:SS): ");
            String dep = sc.nextLine();
            System.out.print("Arrival Time (HH:MM:SS): ");
            String arr = sc.nextLine();
            System.out.print("Enter Total Seats: ");
            int totalSeats = sc.nextInt();
            sc.nextLine(); // consume newline

            // Simulate Insert into trains table
            Train newTrain = new Train(trainIdCounter, name, src, dest, dep, arr);
            trainsList.add(newTrain);

            // Simulate Insert into seats table using generated key
            Seat newSeat = new Seat(trainIdCounter, totalSeats);
            seatsList.add(newSeat);

            System.out.println("Train and Seats Added Successfully! (Train ID: " + trainIdCounter + ")");
            trainIdCounter++; // Increment for next train
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. View Trains with Real-time Status
    public void viewTrains() {
        try {
            if (trainsList.isEmpty()) {
                System.out.println("\nNo trains available right now!");
                return;
            }

            System.out.println("\n--- Train Schedule & Status ---");
            System.out.println("ID | Name | Route | Departure | Arrival | Status | Seats");
            
            for (Train t : trainsList) {
                // Find matching seat data
                int availableSeats = 0;
                for (Seat s : seatsList) {
                    if (s.trainId == t.trainId) {
                        availableSeats = s.availableSeats;
                        break;
                    }
                }
                
                System.out.println(t.trainId + " | " +
                        t.trainName + " | " +
                        t.source + "->" + t.destination + " | " +
                        t.departureTime + " | " +
                        t.arrivalTime + " | " +
                        t.status + " | " +
                        availableSeats);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Book Ticket with Automated Update
    public void bookTicket() {
        try {
            System.out.print("\nEnter Passenger Name: ");
            String pName = sc.nextLine();
            System.out.print("Enter Train ID: ");
            int tId = sc.nextInt();
            sc.nextLine();

            // Find the seat record for this Train ID
            Seat targetSeat = null;
            for (Seat s : seatsList) {
                if (s.trainId == tId) {
                    targetSeat = s;
                    break;
                }
            }

            if (targetSeat != null && targetSeat.availableSeats > 0) {
                int currentSeatNo = targetSeat.availableSeats;

                // Update seats (Automation)
                targetSeat.availableSeats = targetSeat.availableSeats - 1;

                // Book ticket and store in list
                Booking newBooking = new Booking(pName, tId, currentSeatNo, "Confirmed");
                bookingsList.add(newBooking);

                System.out.println("Ticket Booked Successfully for " + pName + "! Seat No: " + currentSeatNo);
            } else {
                System.out.println("No Seats Available or Invalid Train ID!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Update Train Status / Notifications
    public void updateTrainStatus() {
        try {
            System.out.print("\nEnter Train ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter New Status (e.g., Delayed 15m, Platform 4): ");
            String status = sc.nextLine();

            // Find train and update status
            boolean found = false;
            for (Train t : trainsList) {
                if (t.trainId == id) {
                    t.status = status;
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("Status Updated! Notification sent to passengers (Simulated).");
            } else {
                System.out.println("Train ID not found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}