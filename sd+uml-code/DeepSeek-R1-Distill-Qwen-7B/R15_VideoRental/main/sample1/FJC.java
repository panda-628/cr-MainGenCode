package com.example视频租借系统;

import java.util.Date;
import java.util.List;

 class Customer {
    private String id;
    private final List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public void addVideoTapeRental(Tape tape, Date currentDate) {
        if (this.getActiveRentalsCount() >= 20 || this.getPastDueAmountsSum() > 0) {
            return false;
        }
        VideoRental rental = new VideoRental(currentDate, null, 0.0, tape);
        rental视频信息 = tape.videoInformation;
        this.rentals.add(rental);
        return true;
    }

    public List<Tape> getUnreturnedTapes() {
        return this.rentals.stream()
                .filter(rental -> rental.returnDate == null)
                .collect(Collectors.toList());
    }

    private int getActiveRentalsCount() {
        return this.rentals.stream()
                .filter(rental -> rental.returnDate == null)
                .count();
    }

    private double getPastDueAmountsSum() {
        return this.rentals.stream()
                .mapToDouble(rental -> rental.ownedPastDueAmount)
                .sum();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    @Override
    public String toString() {
        return String.format("Customer ID: %s, Rentals: %d", id, getActiveRentalsCount());
    }

    @todo "Implement toString method"
}

 class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : getRentals()) {
            if (rental.getTape().id.equals(id)) {
                if (rental.returnDate == null) {
                    return false;
                }
            }
        }
        return true;
    }

    @todo "Implement isAvailable method"
}

 class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Date dueDate, Date returnDate, double ownedPastDueAmount, Tape tape) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.ownedPastDueAmount = ownedPastDueAmount;
        this.tape = tape;
    }

    public double calculateOwnedPastDueAmount(Date currentDate) {
        double daysLate = 0;
        if (returnDate == null) {
            daysLate = (currentDate - dueDate).days;
        } else {
            daysLate = (returnDate - dueDate).days;
        }
        if (daysLate > 0) {
            return Math.round(daysLate * 0.5 * 100) / 100.0;
        } else {
            return 0.0;
        }
    }

    @todo "Implement isPastDue method"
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

    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double base = rentalDays * 1.0;
        double totalPastDue = 0.0;
        for (VideoRental rental : this.rentals) {
            totalPastDue += rental.getOwnedPastDueAmount(currentDate);
        }
        return Math.round((base + totalPastDue) * 100) / 100.0;
    }

    @todo "Implement calculateTotalPrice method"
}

// Helper methods
private static java.util.Date today() {
    return new java.util.Date(System.currentTimeMillis());
}

private static void debug(String message) {
    System.out.println(message);
}

// Example usage
 class Program {
    public static void main(String[] args) {
        Customer customer = new Customer("C001");
        VideoRental rental = new VideoRental(today(), null, 0.0, new Tape("VR1", "Video Rental"));
        customer.addVideoTapeRental(rental, today());
        System.out.println(customer.getUnreturnedTapes());
    }
}