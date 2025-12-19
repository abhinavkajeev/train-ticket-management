package com.train.dao;

import com.train.config.DBConnection;
import com.train.model.Train;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainDAO {
    
    // Search trains by route (from and to stations)
    public List<Train> searchTrainsByRoute(String fromStation, String toStation) {
        List<Train> trains = new ArrayList<>();
        String sql = "SELECT * FROM trains WHERE LOWER(from_station) = LOWER(?) AND LOWER(to_station) = LOWER(?) AND available_seats > 0";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, fromStation.trim());
            pstmt.setString(2, toStation.trim());
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Train train = new Train();
                train.setTrainId(rs.getInt("train_id"));
                train.setTrainNumber(rs.getString("train_number"));
                train.setTrainName(rs.getString("train_name"));
                train.setFromStation(rs.getString("from_station"));
                train.setToStation(rs.getString("to_station"));
                train.setDepartureTime(rs.getTime("departure_time"));
                train.setArrivalTime(rs.getTime("arrival_time"));
                train.setTotalSeats(rs.getInt("total_seats"));
                train.setAvailableSeats(rs.getInt("available_seats"));
                train.setFare(rs.getDouble("fare"));
                trains.add(train);
            }
        } catch (SQLException e) {
            System.out.println("Error searching trains: " + e.getMessage());
            e.printStackTrace();
        }
        return trains;
    }
    
    // Get all trains
    public List<Train> getAllTrains() {
        List<Train> trains = new ArrayList<>();
        String sql = "SELECT * FROM trains ORDER BY from_station, to_station";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Train train = new Train();
                train.setTrainId(rs.getInt("train_id"));
                train.setTrainNumber(rs.getString("train_number"));
                train.setTrainName(rs.getString("train_name"));
                train.setFromStation(rs.getString("from_station"));
                train.setToStation(rs.getString("to_station"));
                train.setDepartureTime(rs.getTime("departure_time"));
                train.setArrivalTime(rs.getTime("arrival_time"));
                train.setTotalSeats(rs.getInt("total_seats"));
                train.setAvailableSeats(rs.getInt("available_seats"));
                train.setFare(rs.getDouble("fare"));
                trains.add(train);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving trains: " + e.getMessage());
            e.printStackTrace();
        }
        return trains;
    }
    
    // Get train by ID
    public Train getTrainById(int trainId) {
        String sql = "SELECT * FROM trains WHERE train_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, trainId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Train train = new Train();
                train.setTrainId(rs.getInt("train_id"));
                train.setTrainNumber(rs.getString("train_number"));
                train.setTrainName(rs.getString("train_name"));
                train.setFromStation(rs.getString("from_station"));
                train.setToStation(rs.getString("to_station"));
                train.setDepartureTime(rs.getTime("departure_time"));
                train.setArrivalTime(rs.getTime("arrival_time"));
                train.setTotalSeats(rs.getInt("total_seats"));
                train.setAvailableSeats(rs.getInt("available_seats"));
                train.setFare(rs.getDouble("fare"));
                return train;
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving train: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    // Get train by train number
    public Train getTrainByNumber(String trainNumber) {
        String sql = "SELECT * FROM trains WHERE train_number = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, trainNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Train train = new Train();
                train.setTrainId(rs.getInt("train_id"));
                train.setTrainNumber(rs.getString("train_number"));
                train.setTrainName(rs.getString("train_name"));
                train.setFromStation(rs.getString("from_station"));
                train.setToStation(rs.getString("to_station"));
                train.setDepartureTime(rs.getTime("departure_time"));
                train.setArrivalTime(rs.getTime("arrival_time"));
                train.setTotalSeats(rs.getInt("total_seats"));
                train.setAvailableSeats(rs.getInt("available_seats"));
                train.setFare(rs.getDouble("fare"));
                return train;
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving train: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    // Update available seats after booking
    public boolean updateAvailableSeats(int trainId, int seatsToReduce) {
        String sql = "UPDATE trains SET available_seats = available_seats - ? WHERE train_id = ? AND available_seats >= ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, seatsToReduce);
            pstmt.setInt(2, trainId);
            pstmt.setInt(3, seatsToReduce);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("Error updating seats: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    // Get all unique stations
    public List<String> getAllStations() {
        List<String> stations = new ArrayList<>();
        String sql = "SELECT DISTINCT from_station FROM trains UNION SELECT DISTINCT to_station FROM trains ORDER BY from_station";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                stations.add(rs.getString(1));
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving stations: " + e.getMessage());
            e.printStackTrace();
        }
        return stations;
    }
}