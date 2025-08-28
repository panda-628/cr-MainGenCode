import java.util.ArrayList;
import java.util.List;

 class Tape {
    private double price;
    private boolean isAvailable;

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
}

 class TapeRequest {
    private Store store;
    private Customer customer;
    private Tape tape;

    public Store getStore() {
        return store;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }
}

 class Customer {
    private List<Tape> requestedTapes;

    public List<Tape> getRequestedTapes() {
        return requestedTapes;
    }

    public void setRequestedTapes(List<Tape> tapes) {
        this.requestedTapes = tapes;
    }
}

 class Store {
    private List<Tape> tapes;

    public List<Tape> getTapes() {
        return tapes;
    }

    public void addNewTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t == tape && t.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        Tape tape = request.getTape();
        for (Tape t : tapes) {
            if (t == tape && t.isAvailable()) {
                for (Customer c : t.getRequestedTapes()) {
                    if (c == request.getCustomer()) {
                        return t;
                    }
                }
            }
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        Tape foundTape = searchForAvailableTape(request);
        if (foundTape != null) {
            return foundTape.getPrice();
        } else {
            return 0.0;
        }
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null && 
               rental.getActualReturnDate().isAfter(rental.getDueDate());
    }

    public void recordRental(Rental rental) {
        Tape tape = rental.getTape();
        tape.setAvailable(false);
        tape.setDueDate(rental.getDueDate());
        store.addNewTapes(new Tape[]{tape});
        // Assuming actualReturnDate is set in the Rental
        tape.setActualReturnDate(rental.getActualReturnDate());
    }
}

 class Rental {
    private Date dueDate;
    private Date actualReturnDate;
    private double price;

    public Date getDueDate() {
        return dueDate;
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public double getPrice() {
        return price;
    }

    public void setDueDate(Date due) {
        this.dueDate = due;
    }

    public void setActualReturnDate(Date actual) {
        this.actualReturnDate = actual;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

 class Customer {
    private List<Tape> requestedTapes;

    public void requestTape(Tape tape) {
        TapeRequest request = new TapeRequest();
        request.setTape(tape);
        request.setStore(this);
        request.setCustomer(this);
        this.requestedTapes.add(tape);
        return request;
    }

    public boolean returnTape(Tape tape, Date currentDate) {
        if (tape.isAvailable() && currentDate.isAfter(tape.getDueDate())) {
            tape.setAvailable(false);
            return true;
        } else {
            return false;
        }
    }
}