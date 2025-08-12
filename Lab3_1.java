import java.util.Scanner;
class TravelBooking {
    public int calculateFare(int distance) {
        return 0;
    }
    public void showService() {
        System.out.println("Service: Generic Travel Booking");
    }
}
class BusBooking extends TravelBooking {
    @Override
    public int calculateFare(int distance) {
        return distance * 5;
    }
    @Override
    public void showService() {
        System.out.println("Service: Bus Booking");
    }
}
class TrainBooking extends TravelBooking {
    @Override
    public int calculateFare(int distance) {
        return distance * 8;
    }
    @Override
    public void showService() {
        System.out.println("Service: Train Booking");
    }
}
class FlightBooking extends TravelBooking {
    @Override
    public int calculateFare(int distance) {
        return distance * 15;
    }
    @Override
    public void showService() {
        System.out.println("Service: Flight Booking");
    }
}
public class BookingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TravelBooking booking = null;
        
        System.out.println("Select your mode of travel:");
        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Flight");
        System.out.print("Enter your choice (1-3): ");
        int choice = scanner.nextInt();

        System.out.print("Enter the travel distance (in km): ");
        int distance = scanner.nextInt();
        switch (choice) {
            case 1:
                booking = new BusBooking();
                break;
            case 2:
                booking = new TrainBooking();
                break;
            case 3:
                booking = new FlightBooking();
                break;
            default:
                System.out.println("Invalid choice. Please select a number between 1 and 3.");
                scanner.close();
                return;
        }
        System.out.println("\n--- Booking Details ---");
        booking.showService();
        int totalFare = booking.calculateFare(distance);
        System.out.println("Travel Distance: " + distance + " km");
        System.out.println("Total Fare: ₹" + totalFare);
        System.out.println("-----------------------");

        scanner.close();
    }
}
