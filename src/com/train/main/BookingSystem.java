package com.train.main;

import com.train.dao.PassengerDAO;
import com.train.dao.TicketDAO;
import com.train.dao.TrainDAO;
import com.train.model.Passenger;
import com.train.model.Ticket;
import com.train.model.Train;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;

public class BookingSystem {
    
    private static PassengerDAO passengerDAO = new PassengerDAO();
    private static TicketDAO ticketDAO = new TicketDAO();
    private static TrainDAO trainDAO = new TrainDAO();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  TRAIN TICKET BOOKING SYSTEM");
        System.out.println("========================================");
        
        boolean exit = false;
        
        while (!exit) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addPassenger();
                    break;
                case 2:
                    viewPassengers();
                    break;
                case 3:
                    bookTicket();
                    break;
                case 4:
                    viewTickets();
                    break;
                case 5:
                    updateSeatOrDate();
                    break;
                case 6:
                    cancelTicket();
                    break;
                case 7:
                    viewAllTrains();
                    break;
                case 8:
                    exit = true;
                    System.out.println("\nThank you for using Train Ticket Booking System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            if (!exit) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("           MAIN MENU");
        System.out.println("========================================");
        System.out.println("1. Add Passenger");
        System.out.println("2. View All Passengers");
        System.out.println("3. Book Ticket");
        System.out.println("4. View All Tickets");
        System.out.println("5. Update Seat or Travel Date");
        System.out.println("6. Cancel Ticket");
        System.out.println("7. View All Trains");
        System.out.println("8. Exit");
        System.out.println("========================================");
    }
    
    private static void addPassenger() {
        System.out.println("\n--- Add New Passenger ---");
        scanner.nextLine(); // Clear buffer
        
        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();
        
        int age = getIntInput("Enter passenger age: ");
        
        Passenger passenger = new Passenger(name, age);
        int passengerId = passengerDAO.addPassenger(passenger);
        
        if (passengerId > 0) {
            System.out.println("\n✓ Passenger added successfully!");
            System.out.println("Passenger ID: " + passengerId);
        } else {
            System.out.println("\n✗ Failed to add passenger!");
        }
    }
    
    private static void viewPassengers() {
        System.out.println("\n--- All Passengers ---");
        List<Passenger> passengers = passengerDAO.viewAllPassengers();
        
        if (passengers.isEmpty()) {
            System.out.println("No passengers found!");
        } else {
            System.out.println("\n" + String.format("%-5s %-30s %-10s", "ID", "Name", "Age"));
            System.out.println("------------------------------------------------");
            for (Passenger p : passengers) {
                System.out.println(String.format("%-5d %-30s %-10d", 
                    p.getPassengerId(), p.getName(), p.getAge()));
            }
        }
    }
    
    private static void bookTicket() {
        System.out.println("\n--- Book Ticket ---");
        
        // Display passengers first
        viewPassengers();
        
        int passengerId = getIntInput("\nEnter Passenger ID: ");
        
        // Check if passenger exists
        Passenger passenger = passengerDAO.getPassengerById(passengerId);
        if (passenger == null) {
            System.out.println("✗ Passenger not found!");
            return;
        }
        
        scanner.nextLine(); // Clear buffer
        
        // Get source and destination
        System.out.print("Enter From Station: ");
        String fromStation = scanner.nextLine().trim();
        
        System.out.print("Enter To Station: ");
        String toStation = scanner.nextLine().trim();
        
        // Search for available trains
        System.out.println("\n--- Searching for trains from " + fromStation + " to " + toStation + " ---");
        List<Train> availableTrains = trainDAO.searchTrainsByRoute(fromStation, toStation);
        
        if (availableTrains.isEmpty()) {
            System.out.println("✗ No trains found for this route!");
            System.out.println("\nAvailable stations:");
            List<String> stations = trainDAO.getAllStations();
            for (String station : stations) {
                System.out.println("  - " + station);
            }
            return;
        }
        
        // Display available trains
        System.out.println("\n✓ Available Trains:");
        System.out.println(String.format("\n%-4s %-12s %-25s %-12s %-12s %-15s %-10s", 
            "No.", "Train No.", "Train Name", "Departure", "Arrival", "Available", "Fare"));
        System.out.println("-----------------------------------------------------------------------------------------------------");
        
        for (int i = 0; i < availableTrains.size(); i++) {
            Train train = availableTrains.get(i);
            System.out.println(String.format("%-4d %-12s %-25s %-12s %-12s %-15d ₹%.2f", 
                (i + 1), train.getTrainNumber(), train.getTrainName(), 
                train.getDepartureTime(), train.getArrivalTime(), 
                train.getAvailableSeats(), train.getFare()));
        }
        
        // Select train
        int trainChoice = getIntInput("\nSelect train number (1-" + availableTrains.size() + "): ");
        
        if (trainChoice < 1 || trainChoice > availableTrains.size()) {
            System.out.println("✗ Invalid train selection!");
            return;
        }
        
        Train selectedTrain = availableTrains.get(trainChoice - 1);
        
        // Get travel date
        Date travelDate = getDateInput("Enter Travel Date (yyyy-MM-dd): ");
        if (travelDate == null) return;
        
        // Generate seat number
        System.out.print("Enter Seat Number (e.g., A1, B2): ");
        String seatNumber = scanner.nextLine().trim();
        
        // Create and book ticket
        Ticket ticket = new Ticket(passengerId, selectedTrain.getTrainId(), travelDate, seatNumber);
        
        if (ticketDAO.bookTicket(ticket)) {
            // Update available seats
            trainDAO.updateAvailableSeats(selectedTrain.getTrainId(), 1);
            
            System.out.println("\n" + "=".repeat(50));
            System.out.println("✓ TICKET BOOKED SUCCESSFULLY!");
            System.out.println("=".repeat(50));
            System.out.println("Ticket ID      : " + ticket.getTicketId());
            System.out.println("Passenger      : " + passenger.getName());
            System.out.println("Train          : " + selectedTrain.getTrainNumber() + " - " + selectedTrain.getTrainName());
            System.out.println("Route          : " + selectedTrain.getFromStation() + " → " + selectedTrain.getToStation());
            System.out.println("Travel Date    : " + travelDate);
            System.out.println("Seat Number    : " + seatNumber);
            System.out.println("Departure Time : " + selectedTrain.getDepartureTime());
            System.out.println("Arrival Time   : " + selectedTrain.getArrivalTime());
            System.out.println("Fare           : ₹" + String.format("%.2f", selectedTrain.getFare()));
            System.out.println("=".repeat(50));
        } else {
            System.out.println("\n✗ Failed to book ticket!");
        }
    }
    
    private static void viewTickets() {
        System.out.println("\n--- All Tickets ---");
        List<Ticket> tickets = ticketDAO.viewAllTickets();
        
        if (tickets.isEmpty()) {
            System.out.println("No tickets found!");
        } else {
            System.out.println("\n" + String.format("%-8s %-20s %-12s %-25s %-20s %-20s %-12s %-10s", 
                "Ticket", "Passenger", "Train No.", "Train Name", "From", "To", "Date", "Seat"));
            System.out.println("-".repeat(140));
            for (Ticket t : tickets) {
                System.out.println(String.format("%-8d %-20s %-12s %-25s %-20s %-20s %-12s %-10s", 
                    t.getTicketId(), t.getPassengerName(), t.getTrainNumber(), t.getTrainName(),
                    t.getFromStation(), t.getToStation(), t.getTravelDate(), t.getSeatNumber()));
            }
        }
    }
    
    private static void viewAllTrains() {
        System.out.println("\n--- All Available Trains ---");
        List<Train> trains = trainDAO.getAllTrains();
        
        if (trains.isEmpty()) {
            System.out.println("No trains found!");
        } else {
            System.out.println("\n" + String.format("%-12s %-25s %-20s %-20s %-12s %-12s %-10s %-10s", 
                "Train No.", "Train Name", "From", "To", "Departure", "Arrival", "Seats", "Fare"));
            System.out.println("-".repeat(130));
            for (Train train : trains) {
                System.out.println(String.format("%-12s %-25s %-20s %-20s %-12s %-12s %-10d ₹%.2f", 
                    train.getTrainNumber(), train.getTrainName(), 
                    train.getFromStation(), train.getToStation(),
                    train.getDepartureTime(), train.getArrivalTime(),
                    train.getAvailableSeats(), train.getFare()));
            }
        }
    }
    
    private static void updateSeatOrDate() {
        System.out.println("\n--- Update Seat or Travel Date ---");
        
        // Display tickets first
        viewTickets();
        
        int ticketId = getIntInput("\nEnter Ticket ID to update: ");
        
        // Check if ticket exists
        Ticket ticket = ticketDAO.getTicketById(ticketId);
        if (ticket == null) {
            System.out.println("✗ Ticket not found!");
            return;
        }
        
        if (ticket.getBookingStatus().equals("CANCELLED")) {
            System.out.println("✗ Cannot update cancelled ticket!");
            return;
        }
        
        System.out.println("\nCurrent Details:");
        System.out.println("Seat: " + ticket.getSeatNumber());
        System.out.println("Travel Date: " + ticket.getTravelDate());
        
        System.out.println("\nWhat do you want to update?");
        System.out.println("1. Seat Number");
        System.out.println("2. Travel Date");
        System.out.println("3. Both");
        
        int updateChoice = getIntInput("Enter choice: ");
        
        boolean success = false;
        
        switch (updateChoice) {
            case 1:
                scanner.nextLine(); // Clear buffer
                System.out.print("Enter new Seat Number: ");
                String newSeat = scanner.nextLine();
                success = ticketDAO.updateSeat(ticketId, newSeat);
                break;
                
            case 2:
                Date newDate = getDateInput("Enter new Travel Date (yyyy-MM-dd): ");
                if (newDate != null) {
                    success = ticketDAO.updateTravelDate(ticketId, newDate);
                }
                break;
                
            case 3:
                scanner.nextLine(); // Clear buffer
                System.out.print("Enter new Seat Number: ");
                String newSeat2 = scanner.nextLine();
                Date newDate2 = getDateInput("Enter new Travel Date (yyyy-MM-dd): ");
                if (newDate2 != null) {
                    success = ticketDAO.updateSeatAndDate(ticketId, newSeat2, newDate2);
                }
                break;
                
            default:
                System.out.println("Invalid choice!");
                return;
        }
        
        if (success) {
            System.out.println("\n✓ Ticket updated successfully!");
        } else {
            System.out.println("\n✗ Failed to update ticket!");
        }
    }
    
    private static void cancelTicket() {
        System.out.println("\n--- Cancel Ticket ---");
        
        // Display tickets first
        viewTickets();
        
        int ticketId = getIntInput("\nEnter Ticket ID to cancel: ");
        
        // Check if ticket exists
        Ticket ticket = ticketDAO.getTicketById(ticketId);
        if (ticket == null) {
            System.out.println("✗ Ticket not found!");
            return;
        }
        
        if (ticket.getBookingStatus().equals("CANCELLED")) {
            System.out.println("✗ Ticket is already cancelled!");
            return;
        }
        
        System.out.println("\nTicket Details:");
        System.out.println("Passenger: " + ticket.getPassengerName());
        System.out.println("Train: " + ticket.getTrainNumber() + " - " + ticket.getTrainName());
        System.out.println("Route: " + ticket.getFromStation() + " → " + ticket.getToStation());
        System.out.println("Date: " + ticket.getTravelDate());
        System.out.println("Seat: " + ticket.getSeatNumber());
        
        scanner.nextLine(); // Clear buffer
        System.out.print("\nAre you sure you want to cancel this ticket? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (ticketDAO.cancelTicket(ticketId)) {
                // Restore seat availability
                trainDAO.updateAvailableSeats(ticket.getTrainId(), -1);
                System.out.println("\n✓ Ticket cancelled successfully!");
            } else {
                System.out.println("\n✗ Failed to cancel ticket!");
            }
        } else {
            System.out.println("Cancellation aborted.");
        }
    }
    
    // Helper method to get integer input
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    // Helper method to get date input
    private static Date getDateInput(String prompt) {
        scanner.nextLine(); // Clear buffer
        System.out.print(prompt);
        String dateStr = scanner.nextLine();
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false);
            java.util.Date utilDate = sdf.parse(dateStr);
            return new Date(utilDate.getTime());
        } catch (ParseException e) {
            System.out.println("✗ Invalid date format! Please use yyyy-MM-dd");
            return null;
        }
    }
}