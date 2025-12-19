package com.train.dao;

import com.train.config.DBConnection;
import com.train.model.Ticket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    
    // Add/Book a new ticket
    public boolean bookTicket(Ticket ticket) {
        String sql = "INSERT INTO tickets (passenger_id, train_id, travel_date, seat_number, booking_status) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, ticket.getPassengerId());
            pstmt.setInt(2, ticket.getTrainId());
            pstmt.setDate(3, ticket.getTravelDate());
            pstmt.setString(4, ticket.getSeatNumber());
            pstmt.setString(5, "CONFIRMED");
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    ticket.setTicketId(rs.getInt(1));
                    System.out.println("Ticket booked successfully! Ticket ID: " + ticket.getTicketId());
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error booking ticket: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    // View all tickets with joined information
    public List<Ticket> viewAllTickets() {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT t.*, p.name as passenger_name, tr.train_number, tr.train_name, " +
                     "tr.from_station, tr.to_station " +
                     "FROM tickets t " +
                     "JOIN passengers p ON t.passenger_id = p.passenger_id " +
                     "JOIN trains tr ON t.train_id = tr.train_id " +
                     "WHERE t.booking_status != 'CANCELLED' " +
                     "ORDER BY t.ticket_id DESC";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Ticket ticket = new Ticket();
                ticket.setTicketId(rs.getInt("ticket_id"));
                ticket.setPassengerId(rs.getInt("passenger_id"));
                ticket.setTrainId(rs.getInt("train_id"));
                ticket.setTravelDate(rs.getDate("travel_date"));
                ticket.setSeatNumber(rs.getString("seat_number"));
                ticket.setBookingStatus(rs.getString("booking_status"));
                ticket.setPassengerName(rs.getString("passenger_name"));
                ticket.setTrainNumber(rs.getString("train_number"));
                ticket.setTrainName(rs.getString("train_name"));
                ticket.setFromStation(rs.getString("from_station"));
                ticket.setToStation(rs.getString("to_station"));
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving tickets: " + e.getMessage());
            e.printStackTrace();
        }
        return tickets;
    }
    
    // Get ticket by ID
    public Ticket getTicketById(int ticketId) {
        String sql = "SELECT t.*, p.name as passenger_name, tr.train_number, tr.train_name, " +
                     "tr.from_station, tr.to_station " +
                     "FROM tickets t " +
                     "JOIN passengers p ON t.passenger_id = p.passenger_id " +
                     "JOIN trains tr ON t.train_id = tr.train_id " +
                     "WHERE t.ticket_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, ticketId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Ticket ticket = new Ticket();
                ticket.setTicketId(rs.getInt("ticket_id"));
                ticket.setPassengerId(rs.getInt("passenger_id"));
                ticket.setTrainId(rs.getInt("train_id"));
                ticket.setTravelDate(rs.getDate("travel_date"));
                ticket.setSeatNumber(rs.getString("seat_number"));
                ticket.setBookingStatus(rs.getString("booking_status"));
                ticket.setPassengerName(rs.getString("passenger_name"));
                ticket.setTrainNumber(rs.getString("train_number"));
                ticket.setTrainName(rs.getString("train_name"));
                ticket.setFromStation(rs.getString("from_station"));
                ticket.setToStation(rs.getString("to_station"));
                return ticket;
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving ticket: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    // Update seat number
    public boolean updateSeat(int ticketId, String newSeat) {
        String sql = "UPDATE tickets SET seat_number = ? WHERE ticket_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newSeat);
            pstmt.setInt(2, ticketId);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Seat updated successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error updating seat: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    // Update travel date
    public boolean updateTravelDate(int ticketId, Date newDate) {
        String sql = "UPDATE tickets SET travel_date = ? WHERE ticket_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, newDate);
            pstmt.setInt(2, ticketId);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Travel date updated successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error updating travel date: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    // Update both seat and travel date
    public boolean updateSeatAndDate(int ticketId, String newSeat, Date newDate) {
        String sql = "UPDATE tickets SET seat_number = ?, travel_date = ? WHERE ticket_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newSeat);
            pstmt.setDate(2, newDate);
            pstmt.setInt(3, ticketId);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Seat and travel date updated successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error updating ticket: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    // Cancel ticket
    public boolean cancelTicket(int ticketId) {
        String sql = "UPDATE tickets SET booking_status = 'CANCELLED' WHERE ticket_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, ticketId);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Ticket cancelled successfully!");
                return true;
            } else {
                System.out.println("Ticket not found!");
            }
        } catch (SQLException e) {
            System.out.println("Error cancelling ticket: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}