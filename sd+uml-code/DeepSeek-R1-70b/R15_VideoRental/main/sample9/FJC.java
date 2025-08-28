package com.video.rental.system;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * Represents a customer in the video rental system.
 */
class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    /**
     * Adds a video tape rental for this customer if all conditions are met.
     * @param tape The tape to be rented
     * @param currentDate The current date
     * @return True if rental was successful, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20) {
            return false;
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        VideoRental rental = new VideoRental(new Date(), null, 0.0, tape, this);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieves a list of all unreturned tapes for this customer.
     * @return List of unreturned tapes
     */
    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getTape());
            }
        }
        return unreturned;
    }

    /**
     * Calculates the total past-due amount for all active rentals.
     * @param currentDate The current date
     * @return Total past-due amount
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            total += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(total * 100.0) / 100.0;
    }
}

/**
 * Represents a video tape in the system.
 */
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

    public String getVideoInformation() {
        return videoInformation;
    }

    /**
     * Checks if the tape is available for rental on the given date.
     * @param currentDate The current date
     * @return True if available, false otherwise
     */
    public boolean isAvailable(Date currentDate) {
        // Assuming there's a way to check all active rentals
        // For simplicity, this implementation is omitted but would involve checking VideoRental records
        return true; // Placeholder logic
    }
}

/**
 * Represents a video rental transaction.
 */
class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private Customer customer;

    public VideoRental(Date rentalDate, Date dueDate, double ownedPastDueAmount, Tape tape, Customer customer) {
        this.dueDate = new Date(dueDate.getTime());
        this.returnDate = null;
        this.ownedPastDueAmount = ownedPastDueAmount;
        this.tape = tape;
        this.customer = customer;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public Tape getTape() {
        return tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Calculates the past-due amount for this rental.
     * @param currentDate The current date
     * @return Past-due amount
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate != null) {
            return 0.0;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date due = sdf.parse(sdf.format(dueDate));
            Date current = sdf.parse(sdf.format(currentDate));

            long diff = current.getTime() - due.getTime();
            int days = (int) (diff / (1000 * 60 * 60 * 24));
            if (days > 0) {
                return Math.round(days * 0.5 * 100.0) / 100.0;
            }
        } catch (ParseException e) {
            // Handle exception
        }
        return 0.0;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
}

/**
 * Represents a rental transaction.
 */
class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Adds a video rental to this transaction.
     * @param rental The video rental to add
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }

    /**
     * Calculates the total price for this transaction.
     * @param rentalDays Number of rental days
     * @param currentDate The current date
     * @return Total price
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseFee = rentalDays * 1.0;
        double pastDue = customer.calculateTotalPastDueAmount(currentDate);
        totalPrice = baseFee + pastDue;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
}