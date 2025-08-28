// Customer.java
package com.example.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with their video rentals and associated charges.
 */
 class Customer {
    private String id;
    private int activeRentalCount;
    private List<VideoRental> activeRentalList;

    /**
     * Retrieves a customer's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the customer's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the number of active video rentals.
     */
    public int getActiveRentalCount() {
        return activeRentalCount;
    }

    /**
     * Sets the number of active video rentals.
     */
    public void setActiveRentalCount(int activeRentalCount) {
        this.activeRentalCount = activeRentalCount;
    }

    /**
     * Adds a new video rental to the customer.
     * @param tape the video tape to be rented
     * @param currentDate the current date
     * @return true if added successfully, false otherwise
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (activeRentalCount >= 20 || 
            activeRentalList.stream().anyMatch(vr -> vr.getOwnedPastDueAmount() > 0)) {
            return false;
        }
        VideoRental newRental = new VideoRental();
        newRental.setDueDate(currentDate);
        newRental.setReturnDate(null);
        newRental.setTape(tape);
        newRental.setOwnedPastDueAmount(0.0);
        activeRentalList.add(newRental);
        activeRentalCount++;
        return true;
    }

    /**
     * Retrieves all unreturned video tapes for the customer.
     * @return list of tapes that have not been returned
     */
    public List<Tape> getUnreturnedTapes() {
        return activeRentalList.stream()
                .filter(vr -> vr.getReturnDate() == null)
                .map(vr -> vr.getTape())
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total past due amount for the customer's active rentals.
     * @param currentDate the current date for calculating due dates
     * @return total past due amount rounded to two decimal places
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental vr : activeRentalList) {
            total += vr.getOwnedPastDueAmount();
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

// Tape.java
package com.example.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a video tape with its inventory information.
 */
 class Tape {
    private String id;
    private String videoInformation;

    /**
     * Retrieves the tape's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the tape's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves the video information.
     */
    public String getVideoInformation() {
        return videoInformation;
    }

    /**
     * Sets the video information.
     */
    public void setVideoInformation(String videoInformation) {
        this.videoInformation = videoInformation;
    }

    /**
     * Checks if the tape is available for rent.
     * @param currentDate the current date
     * @return true if available, false otherwise
     */
    public boolean isAvailable(Date currentDate) {
        return isAvailable(currentDate);
    }

    /**
     * Checks if the tape is available for rent.
     * @param currentDate the current date
     * @return true if available, false otherwise
     */
    public boolean isAvailable(Date currentDate) {
        return currentDate == null || 
               (currentDate.getValue() < dueDate ||
                (currentDate.getValue() == dueDate && returnDate == null));
    }
}

// VideoRental.java
package com.example.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a video rental with its due date, return date, and associated fees.
 */
 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    /**
     * Retrieves the due date.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Retrieves the return date.
     */
    public Date getReturnDate() {
        return returnDate;
    }

    /**
     * Sets the return date.
     */
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Retrieves the tape associated with this rental.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Sets the tape associated with this rental.
     */
    public void setTape(Tape tape) {
        this.tape = tape;
    }

    /**
     * Calculates the owned past due amount for this rental.
     * @param currentDate the current date for calculating due dates
     * @return the owned past due amount
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            // Calculate days from due date to now
            long difference = CalendarUtils日期差(currentDate, dueDate);
            if (difference > 0) {
                ownedPastDueAmount = difference * 0.5;
            }
        } else if (returnDate > dueDate) {
            // Calculate days between due date and return date
            long difference = CalendarUtils日期差(returnDate, dueDate);
            ownedPastDueAmount = difference * 0.5;
        }
        return ownedPastDueAmount;
    }
}

// RentalTransaction.java
package com.example.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer's rental transaction including all active video rentals.
 */
 class RentalTransaction {
    private Customer customer;
    private List<VideoRental> rentals;
    private Date totalPriceDate;

    /**
     * Retrieves the customer associated with the rental transaction.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer associated with the rental transaction.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Retrieves the list of video rentals for the customer.
     */
    public List<VideoRental> getRentals() {
        return rentals;
    }

    /**
     * Sets the list of video rentals for the customer.
     */
    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Retrieves the total price for the rental transaction.
     * @param currentDate the current date for calculating the total price
     * @return total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, Date totalPriceDate) {
        double basePrice = rentalDays * 1.0;
        double pastDueAmount = 0.0;
        for (VideoRental vr : rentals) {
            pastDueAmount += vr.calculateOwnedPastDueAmount(totalPriceDate);
        }
        double totalPrice = basePrice + pastDueAmount;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}