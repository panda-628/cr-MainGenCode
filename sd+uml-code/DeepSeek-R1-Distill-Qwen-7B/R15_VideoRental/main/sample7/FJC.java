package com.example视频;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.calendar.Calendar;

 class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public void setVideoInformation(String videoInformation) {
        this.videoInformation = videoInformation;
    }

    public boolean isAvailable(Date currentDate) {
        // Implementation to check availability
    }
}

 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;

    public VideoRental(Date dueDate, Date returnDate, double ownedPastDueAmount) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = ownedPastDueAmount;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public void setOwnedPastDueAmount(double ownedPastDueAmount) {
        this.ownedPastDueAmount = ownedPastDueAmount;
    }

    public boolean isAvailable(Date currentDate) {
        // Check if the tape is available
    }

    public double calculateOwnedPastDueAmount(Date currentDate) {
        // Calculate the past due amount
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }
}

 class Customer {
    private String id;
    private List<VideoRental> activeRental;

    public Customer(String id) {
        this.id = id;
        this.activeRental = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getActiveRental() {
        return activeRental;
    }

    public void setActiveRental(List<VideoRental> activeRental) {
        this.activeRental = activeRental;
    }

    public void addVedioTapeRental(Tape tape, Date currentDate) {
        // Check if customer has less than 20 active rentals
        // Check if tape is available
        // Add the rental to the customer
    }

    public List<Tape> getUnreturnedTapes() {
        // Return tapes not returned yet
    }

    public double calculateTotalPastDueAmount(Date currentDate) {
        // Calculate total past due amount
    }
}

 class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
    }

    public void addVideoRental(VideoRental videoRental) {
        // Add the rental to the transaction
    }

    public double calculateTotalPrice(int rentalDays) {
        // Calculate total price
    }
}