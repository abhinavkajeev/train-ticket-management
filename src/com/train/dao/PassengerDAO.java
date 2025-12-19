package com.train.dao;

import com.train.config.DBConnection;
import com.train.model.Passenger;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {
    
    // Add a new passenger
    public int addPassenger(Passenger passenger) {
        String sql = "INSERT INTO passengers (name, age) VALUES (?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, passenger.getName());
            pstmt.setInt(2, passenger.getAge());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    int passengerId = rs.getInt(1);
                    passenger.setPassengerId(passengerId);
                    System.out.println("Passenger added successfully! ID: " + passengerId);
                    return passengerId;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding passenger: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }
    
    // View all passengers
    public List<Passenger> viewAllPassengers() {
        List<Passenger> passengers = new ArrayList<>();
        String sql = "SELECT * FROM passengers";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Passenger passenger = new Passenger();
                passenger.setPassengerId(rs.getInt("passenger_id"));
                passenger.setName(rs.getString("name"));
                passenger.setAge(rs.getInt("age"));
                passengers.add(passenger);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving passengers: " + e.getMessage());
            e.printStackTrace();
        }
        return passengers;
    }
    
    // Get passenger by ID
    public Passenger getPassengerById(int passengerId) {
        String sql = "SELECT * FROM passengers WHERE passenger_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, passengerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Passenger passenger = new Passenger();
                passenger.setPassengerId(rs.getInt("passenger_id"));
                passenger.setName(rs.getString("name"));
                passenger.setAge(rs.getInt("age"));
                return passenger;
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving passenger: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    // Update passenger
    public boolean updatePassenger(Passenger passenger) {
        String sql = "UPDATE passengers SET name = ?, age = ? WHERE passenger_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, passenger.getName());
            pstmt.setInt(2, passenger.getAge());
            pstmt.setInt(3, passenger.getPassengerId());
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Passenger updated successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error updating passenger: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    // Delete passenger
    public boolean deletePassenger(int passengerId) {
        String sql = "DELETE FROM passengers WHERE passenger_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, passengerId);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Passenger deleted successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error deleting passenger: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}