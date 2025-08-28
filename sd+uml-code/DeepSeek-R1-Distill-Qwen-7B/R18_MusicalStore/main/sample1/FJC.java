import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.utilComparisons;

 class Tape {
    private double price;
    private boolean isAvailable;

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setIsAvailable(boolean available) {
        this.isAvailable = available;
    }
}

 class Rental {
    private Date dueDate;
    private Date actualReturnDate;

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }
}

 class Customer {
    private RequestTape requestTape;
    private CustomerCustomer customer;

    public Customer(CustomerCustomer customer) {
        this.customer = customer;
        this.requestTape = new RequestTape();
    }

    public Tape requestTape(Tape tape) {
        TapeRequest request = new TapeRequest();
        request.setTape(tape);
        if (requestCounts.containsKey(tape)) {
            requestCounts.put(tape, requestCounts.get(tape) + 1);
        } else {
            requestCounts.put(tape, 1);
        }
        return request;
    }

    public boolean returnTape(Tape tape, Date currentDate) {
        if (!tape.isAvailable()) {
            return false;
        }
        tape.setAvailable(false);
        activeTapes.remove(tape);
        return true;
    }
}

 class Store {
    private List<Tape> activeTapes;
    private Map<Tape, Integer> requestCounts;

    public Store() {
        activeTapes = new ArrayList<>();
        requestCounts = new HashMap<>();
    }

    public void addNewTapes(List<Tape> tapes) {
        for (Tape tape : tapes) {
            Tape availableTape = new Tape(tape.price, true);
            activeTapes.add(availableTape);
            if (requestCounts.containsKey(tape)) {
                requestCounts.put(tape, requestCounts.get(tape) + 1);
            } else {
                requestCounts.put(tape, 1);
            }
        }
    }

    public boolean checkOverdueCustomers(Date currentDate) {
        List<Customer> overdue = new ArrayList<>();
        for (Tape tape : activeTapes) {
            if (tape.getActualReturnDate() != null && tape.getActualReturnDate() > tape.getDueDate()) {
                overdue.add(tape.getCustomer());
            }
        }
        return overdue;
    }

    public int getNumberOfAvailableTapes() {
        return activeTapes.size();
    }

    public double calculateTotalRentalPrice() {
        double total = 0.0;
        for (Tape tape : activeTapes) {
            total += tape.price;
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<Tape> findMostRequestedTapes() {
        if (requestCounts.isEmpty()) {
            return Collections.emptyList();
        }
        List<Map.Entry<Tape, Integer>> sorted = new ArrayList<>(requestCounts.entrySet());
        sorted.sort((a, b) -> (b.getValue() - a.getValue()));
        int maxCount = sorted.get(0).getValue();
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : sorted) {
            if (entry.getValue() == maxCount) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }
}