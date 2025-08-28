package com.example.musicstore;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
    }

    /** @param price The rental price of the tape */
    public double getPrice() {
        return price;
    }

    /** @param newPrice The new price to set */
    public void setPrice(double newPrice) {
        this.price = newPrice;
    }

    /** @param available The availability status of the tape */
    public boolean isAvailable() {
        return isAvailable;
    }

    /** @param newAvailable The new availability status */
    public void setAvailable(boolean newAvailable) {
        this.isAvailable = newAvailable;
    }
}

 class TapeRequest {
    private Tape tape;

    public TapeRequest(Tape tape) {
        this.tape = tape;
    }

    /** @param tape The requested tape */
    public Tape getTape() {
        return tape;
    }

    /** @param tape The requested tape */
    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

 class Customer {
    private Date birthday;

    public Customer(Date birthday) {
        this.birthday = birthday;
    }

    /** @param birthday The customer's birthday */
    public Date getBirthday() {
        return birthday;
    }

    /** @param birthday The customer's birthday */
    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }
}

 class Rental {
    private Date dueDate;
    private Date actualReturnDate;

    public Rental(Date dueDate, Date actualReturnDate) {
        this.dueDate = dueDate;
        this.actualReturnDate = actualReturnDate;
    }

    /** @param dueDate The due date of the rental */
    public Date getDueDate() {
        return dueDate;
    }

    /** @param newDueDate The new due date */
    public void setDueDate(Date newDueDate) {
        this.dueDate = newDueDate;
    }

    /** @param actualReturnDate The actual return date */
    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    /** @param newActualReturnDate The new actual return date */
    public void setActualReturnDate(Date newActualReturnDate) {
        this.actualReturnDate = newActualReturnDate;
    }
}

 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;
    private List<TapeRequest> tapeRequests;

    public Store() {
        this.tapes = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
        this.tapeRequests = new ArrayList<>();
    }

    /** @param newTapes A list of new tapes */
    public void addNewTapes(List<Tape> newTapes) {
        for (Tape tape : newTapes) {
            addTape(tape);
        }
    }

    /** @param tape The tape to add */
    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /** @param request The tape request */
    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        if (!tape.isAvailable()) {
            tape.setAvailable(true);
            return true;
        } else {
            tape.setAvailable(false);
            return false;
        }
    }

    /** @param request The tape request */
    public Tape searchForAvailableTape(TapeRequest request) {
        Tape tape = request.getTape();
        if (tape.isAvailable()) {
            return tape;
        } else {
            tape.setAvailable(false);
            return null;
        }
    }

    /** @param request The tape request */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.price;
    }

    /** @param rental The rental */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.actualReturnDate.before(rental.dueDate);
    }

    public void recordRental(Rental rental) {
        // Logic to record the rental
    }

    /** @param due The due date */
    public double calculateTotalRentalRevenue(double due) {
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getDueDate().compareTo(due) < 0 ? rental.price : 0.0;
        }
        return total < 1.0 ? 0.00 : total;
    }

    /** @param currentDate The current date */
    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> customers = new ArrayList<>();
        for (Rental rental : rentals) {
            Customer customer = rental.getTape().getRequestingCustomer();
            if (currentDate.compareTo(rental.getDueDate()) < 0) {
                customers.add(customer);
            }
        }
        return customers;
    }

    /** @param currentDate The current date */
    public int getNumberOfAvailableTapes(Date currentDate) {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /** @param currentDate The current date */
    public double calculateAverageRentalPrice(Date currentDate) {
        double total = 0.0;
        int count = 0;
        for (Rental rental : rentals) {
            if (currentDate.compareTo(rental.getDueDate()) < 0) {
                total += rental.price;
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requests = new HashMap<>();
        for (TapeRequest tapeRequest : tapeRequests) {
            Tape tape = tapeRequest.getTape();
            requests.put(tape, requests.getOrDefault(tape, 0) + 1);
        }
        if (requests.isEmpty()) {
            return new ArrayList<>();
        }
        int max = Collections.max(requests.values());
        List<Tape> result = new ArrayList<>();
        for (Tape tape : requests.keySet()) {
            if (requests.get(tape) == max) {
                result.add(tape);
            }
        }
        return result;
    }
}