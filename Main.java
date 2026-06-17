import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RailwaySystem rs = new RailwaySystem();
        Scanner sc = new Scanner(System.in);

        // Security hatadi hai, ab direct menu khulega
        while (true) {
            System.out.println("\n* RAILWAY MANAGEMENT SYSTEM         *");
            System.out.println("1. Add Train & Schedule");
            System.out.println("2. View Trains & Real-time Status");
            System.out.println("3. Book Ticket (Auto-Update Seats)");
            System.out.println("4. Update Train Status (Notifications)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            // Error handling agar user string daal de
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next(); 
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    rs.addTrain();
                    break;
                case 2:
                    rs.viewTrains();
                    break;
                case 3:
                    rs.bookTicket();
                    break;
                case 4:
                    rs.updateTrainStatus();
                    break;
                case 5:
                    System.out.println("Exiting System. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}