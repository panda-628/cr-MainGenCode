package musicalstore;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Tape {
    private double price;
    private boolean isAvailable;

    public Tape(double price) {
        this.price = price;
    }

    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}

 class TapeRequest {
    private Tape tape;
    private Customer customer;

    public TapeRequest(Tape tape, Customer customer) {
        this.tape = tape;
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}

 class Customer {
    private List<Tape> requestedTapes = new ArrayList<>();

    public List<Tape> getRequestedTapes() {
        return requestedTapes;
    }

    public void addRequestedTape(Tape tape) {
        requestedTapes.add(tape);
    }

    public void removeRequestedTape(Tape tape) {
        requestedTapes.remove(tape);
    }

    public void setRequestedTapes(List<Tape> tapes) {
        this.requestedTapes = tapes;
    }
}

 class Rental {
    private Date due;
    private Date actualReturnDate;

    public Rental(Date due, Date actualReturnDate) {
        this.due = due;
        this.actualReturnDate = actualReturnDate;
    }

    public Date getDueDate() {
        return due;
    }

    public void setDueDate(Date due) {
        this.due = due;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }
}

 class Store {
    private List<Tape> tapes;
    private List<Customer> customers;
    private List<Rental> rentals;
    private List<OverdueNotification> overdueNotifications;

    public Store() {
        tapes = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
        overdueNotifications = new ArrayList<>();
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape.isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t.isAvailable() && t == tape) {
                return t;
            }
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        for (Rental r : rentals) {
            if (r.getDueDate().equals(tape.due)) {
                return r.getDueDate().getDate();
            }
        }
        return 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.actualReturnDate != null;
    }

    public void recordRental(Rental rental) {
        if (rental.checkTapeReturnStatus()) {
            Tape tape = rental.getTape();
            TapeRequest request = new TapeRequest(tape, rental.getCustomer());
            request.setTape(tape);
            request.setCustomer(rental.getCustomer());
            request.setTape(tape);
            request.setCustomer(rental.getCustomer());
            int index = tapes.indexOf(tape);
            if (index >= 0) {
                tapes.set(index, new Tape(tape.price, false));
            }
            rental.setActualReturnDate(null);
        } else {
            int index = tapes.indexOf(tape);
            if (index >= 0) {
                tapes.set(index, new Tape(tape.price, true));
            }
            rental.setActualReturnDate(null);
        }
    }

    public double calculateTotalRentalRevenue() {
        double total = 0.0;
        for (Rental r : rentals) {
            total += r.getDueDate().getDate() * 0.02;
        }
        return Math.round(total * 100) / 100.0;
    }

    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> customers = new ArrayList<>();
        for (Rental r : rentals) {
            if (r.getDueDate() < currentDate) {
                Customer customer = r.getCustomer();
                customers.add(customer);
            }
        }
        return customers;
    }

    public int getNumberOfAvailableTapes() {
        int count = 0;
        for (Tape t : tapes) {
            if (t.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental r : rentals) {
            total += r.getDueDate().getDate();
        }
        return Math.round(total / rentals.size() * 100) / 100.0;
    }

    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> count = new HashMap<>();
        for (Tape t : tapes) {
            count.put(t, count.getOrDefault(t, 0) + 1);
        }
        if (count.isEmpty()) {
            return new ArrayList<>();
        }
        int max = Integer.MIN_VALUE;
        for (int c : count.values()) {
            if (c > max) {
                max = c;
            }
        }
        List<Tape> result = new ArrayList<>();
        for (Tape t : tapes) {
            if (count.get(t) == max) {
                result.add(t);
            }
        }
        return result;
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }

    public void addNewTapes(List<Tape> tapes) {
        tapes.addAll(tapes);
    }
}