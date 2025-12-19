package com.train.model;

import java.sql.Date;

public class Ticket {
    private int ticketId;
    private int passengerId;
    private int trainId;
    private Date travelDate;
    private String seatNumber;
    private String bookingStatus;
    
    // For joined query results
    private String passengerName;
    private String trainNumber;
    private String trainName;
    private String fromStation;
    private String toStation;
    
    public Ticket() {}
    
    public Ticket(int passengerId, int trainId, Date travelDate, String seatNumber) {
        this.passengerId = passengerId;
        this.trainId = trainId;
        this.travelDate = travelDate;
        this.seatNumber = seatNumber;
        this.bookingStatus = "CONFIRMED";
    }
    
    // Getters and Setters
    public int getTicketId() {
        return ticketId;
    }
    
    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }
    
    public int getPassengerId() {
        return passengerId;
    }
    
    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }
    
    public int getTrainId() {
        return trainId;
    }
    
    public void setTrainId(int trainId) {
        this.trainId = trainId;
    }
    
    public Date getTravelDate() {
        return travelDate;
    }
    
    public void setTravelDate(Date travelDate) {
        this.travelDate = travelDate;
    }
    
    public String getSeatNumber() {
        return seatNumber;
    }
    
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }
    
    public String getBookingStatus() {
        return bookingStatus;
    }
    
    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
    
    public String getPassengerName() {
        return passengerName;
    }
    
    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }
    
    public String getTrainNumber() {
        return trainNumber;
    }
    
    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }
    
    public String getTrainName() {
        return trainName;
    }
    
    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }
    
    public String getFromStation() {
        return fromStation;
    }
    
    public void setFromStation(String fromStation) {
        this.fromStation = fromStation;
    }
    
    public String getToStation() {
        return toStation;
    }
    
    public void setToStation(String toStation) {
        this.toStation = toStation;
    }
    
    @Override
    public String toString() {
        return "Ticket [ID=" + ticketId + ", Passenger ID=" + passengerId + 
               ", Train ID=" + trainId + ", From=" + fromStation + ", To=" + toStation +
               ", Date=" + travelDate + ", Seat=" + seatNumber + ", Status=" + bookingStatus + "]";
    }
}