import java.util.*;

 interface Tape {
    double getPrice();
    boolean isAvailable();
}

 interface TapeRequest {
    void request(Tape tape, Customer customer);
    boolean isAvailable();
    double getPrice();
    Date getDueDate();
}

 interface Rental {
    boolean isAvailable();
    Date getActualReturnDate();
    double getPrice();
}

 class Customer {
    private String name;
    private Store store;

    public Customer(String name, Store store) {
        this.name = name;
        this.store = store;
    }

    public void requestTape(Tape tape) {
        if (tapeRequests.containsKey(tape)) {
            TapeRequest request = (TapeRequest) tapeRequests.get(tape);
            request.getStore().notifyCustomer(request.customer);
            tapeRequests.remove(tape);
        } else {
            tapeRequests.put(tape, this);
            store.notifyCustomer(this);
        }
    }

    public boolean isAvailable() {
        return store.getNumberOfAvailableTapes() > 0;
    }

    public void notifyCustomer(Customer customer) {
        System.out.println("Notifying customer " + customer.getName() + " for tape " + customer.getStore().getNumberOfAvailableTapes());
    }
}

 class Tape {
    private double price;
    private boolean isAvailable;

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}

 class TapeRequest {
    private Store store;
    private Customer customer;

    public TapeRequest(Store store, Customer customer) {
        this.store = store;
        this.customer = customer;
    }

    public void getStore() { return store; }

    public void setStore(Store store) { this.store = store; }

    public Customer getClient() { return customer; }

    public void setClient(Customer customer) { this.customer = customer; }

    public boolean isAvailable() {
        return store.getNumberOfAvailableTapes() > 0;
    }

    public double getPrice() {
        return client.getTape().getPrice();
    }

    public Date getDueDate() {
        return getDueDate();
    }
}

 class Rental {
    private Store store;
    private Tape tape;
    private Date actualReturnDate;
    private double price;

    public Rental(Store store, Tape tape, Date actualReturnDate, double price) {
        this.store = store;
        this.tape = tape;
        this.actualReturnDate = actualReturnDate;
        this.price = price;
    }

    public Store getStore() { return store; }

    public void setStore(Store store) { this.store = store; }

    public Tape getTape() { return tape; }

    public void setTape(Tape tape) { this.tape = tape; }

    public boolean isAvailable() {
        return actualReturnDate == null || actualReturnDate.before(getDueDate());
    }

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public double getPrice() {
        return price;
    }
}

 class Store {
    private final Map<Tape, Customer> tapeRequests = new HashMap<>();
    private final List<Tape> allTapes = new ArrayList<>();
    private final List<TapeRequest> addedTapesList = new ArrayList<>();
    private final Map<Tape, Integer> requestCounts = new HashMap<>();

    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            if (tapeRequests.containsKey(tape)) {
                Customer customer = tapeRequests.get(tape);
                notifyCustomer(customer);
                tapeRequests.remove(tape);
            } else {
                tapeRequests.put(tape, this);
                notifyCustomer(this);
                tape.setAvailable(true);
            }
        }
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        if (tapeRequests.containsKey(tape)) {
            TapeRequest requestObj = (TapeRequest) request;
            Rental rental = getRental(requestObj.getRental());
            return rental.isAvailable() && (actualReturnDate == null || actualReturnDate.before(request.getDue()));
        }
        return false;
    }

    public Tape searchForAvailableTape() {
        for (Tape tape : allTapes) {
            if (tape.isAvailable() && tape.getActualReturnDate() == null) {
                return tape;
            }
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        Tape tape = request.getTape();
        if (tapeRequests.containsKey(tape)) {
            TapeRequest requestObj = (TapeRequest) request;
            Rental rental = getRental(requestObj.getRental());
            if (rental.isAvailable() && (actualReturnDate == null || actualReturnDate.before(request.getDue()))) {
                return rental.getPrice();
            }
        }
        return 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() != null;
    }

    public void recordRental(Rental rental) {
        allTapes.add(rental);
        Tape tape = rental.getTape();
        if (tapeRequests.containsKey(tape)) {
            Customer customer = tapeRequests.get(tape);
            notifyCustomer(customer);
            tapeRequests.remove(tape);
        } else {
            tapeRequests.put(tape, this);
            notifyCustomer(this);
        }
        tape.setAvailable(false);
    }

    public double calculateTotalRentalRevenue() {
        double total = 0.0;
        for (Rental rental : allTapes) {
            if (rental.getTape().isAvailable()) {
                total += rental.getPrice();
            }
        }
        return total;
    }

    public List<Customer> findOverdueCustomers(Date currentDate) {
        List<Customer> overdue = new ArrayList<>();
        for (Rental rental : allTapes) {
            if (rental.getTape().isAvailable()) { // Tape availability does not affect overdue status
                if (rental.getActualReturnDate() == null || rental.getActualReturnDate().before(currentDate)) {
                    overdue.add(rental.getTape().getRequest().getCustomer());
                }
            }
        }
        return overdue.isEmpty() ? null : overdue;
    }

    public int getNumberOfAvailableTapes() {
        int count = 0;
        for (Tape tape : allTapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public double calculateAverageRentalPrice() {
        double sum = 0.0;
        int count = 0;
        for (Rental rental : allTapes) {
            if (rental.getTape().isAvailable()) {
                sum += rental.getPrice();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public List<Tape> findMostRequestedTapes() {
        List<Tape> most-requested = new ArrayList<>();
        if (requestCounts.isEmpty()) {
            return most-requested;
        }
        int maxCount = Integer.MIN_VALUE;
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
            }
        }
        if (maxCount == Integer.MIN_VALUE) {
            return most-requested;
        }
        for (Map.Entry<Tape, Integer> entry : requestCounts.entrySet()) {
            if (entry.getValue() == maxCount) {
                most-requested.add(entry.getKey());
            }
        }
        return most-requested;
    }
}