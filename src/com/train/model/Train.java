package com.train.model;

import java.sql.Time;

public class Train {
    private int trainId;
    private String trainNumber;
    private String trainName;
    private String fromStation;
    private String toStation;
    private Time departureTime;
    private Time arrivalTime;
    private int totalSeats;
    private int availableSeats;
    private double fare;
    
    public Train() {}
    
    public Train(String trainNumber, String trainName, String fromStation, String toStation,
                 Time departureTime, Time arrivalTime, int totalSeats, int availableSeats, double fare) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.fare = fare;
    }
    
    // Getters and Setters
    public int getTrainId() {
        return trainId;
    }
    
    public void setTrainId(int trainId) {
        this.trainId = trainId;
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
    
    public Time getDepartureTime() {
        return departureTime;
    }
    
    public void setDepartureTime(Time departureTime) {
        this.departureTime = departureTime;
    }
    
    public Time getArrivalTime() {
        return arrivalTime;
    }
    
    public void setArrivalTime(Time arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    
    public int getTotalSeats() {
        return totalSeats;
    }
    
    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }
    
    public int getAvailableSeats() {
        return availableSeats;
    }
    
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    
    public double getFare() {
        return fare;
    }
    
    public void setFare(double fare) {
        this.fare = fare;
    }
    
    @Override
    public String toString() {
        return String.format("Train [%s - %s] %s → %s | Dep: %s, Arr: %s | Fare: ₹%.2f | Seats: %d/%d",
                trainNumber, trainName, fromStation, toStation, 
                departureTime, arrivalTime, fare, availableSeats, totalSeats);
    }
}