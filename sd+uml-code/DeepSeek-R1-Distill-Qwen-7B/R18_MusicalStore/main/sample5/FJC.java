import java.util.*;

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
        isAvailable = available;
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

    public Date getActualReturnDate() {
        return actualReturnDate;
    }

    public void setActualReturnDate(Date actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }

    public boolean checkTapeReturnStatus(Date currentDate) {
        if (actualReturnDate == null || actualReturnDate.before(currentDate)) {
            return false;
        }
        return true;
    }
}

 class TapeRequest {
    private Tape tape;

    public TapeRequest(Tape tape) {
        this.tape = tape;
    }

    public void requestTape(Tape tape) {
        this.tape = tape;
    }

    public Tape getTape() {
        return tape;
    }
}

 class Customer {
    private final Map<Tape, Integer> tapeRequests;

    public Customer(Map<Tape, Integer> tapeRequests) {
        this.tapeRequests = tapeRequests;
    }

    public void requestTape(Tape tape) {
        tapeRequests.put(tape, 1);
    }

    public void returnTape(Tape tape, Date currentDate) {
        tapeRequests.remove(tape);
        TapeRequest request = new TapeRequest(tape);
        Rental rental = getStore().getTapeRentalMap().get(tape);
        if (rental != null) {
            rental.setActualReturnDate(currentDate);
            tape.setAvailable(false);
            getStore().tapeRentalMap.remove(tape);
        }
    }
}

 class Store {
    private final Map<Tape, Rental> tapeRentalMap;
    private final Set<Tape> availableTapes;

    public Store() {
        tapeRentalMap = new HashMap<>();
        availableTapes = new HashSet<>();
    }

    public void addNewTapes(List<Tape> newTapes) {
        for (Tape tape : newTapes) {
            tape.setAvailable(true);
            tapeRentalMap.put(tape, new Rental(tape));
            availableTapes.add(tape);
        }
    }

    public boolean checkTapeAvailability(Tape tape) {
        return tapeRentalMap.containsKey(tape) && tapeRentalMap.get(tape).getTape().isAvailable();
    }

    public Collection<Tape> searchForAvailableTape() {
        return new ArrayList<>(availableTapes);
    }

    public Collection<Rental> searchRentalPrice(Tape tape) {
        for (Rental rental : tapeRentalMap.values()) {
            if (tapeRentalMap.get(tape) == rental) {
                return Collections.singletonList(rental);
            }
        }
        return Collections.emptyList();
    }

    public Collection<Rental> searchRentalPrice(Tape tape, Tape requestTape) {
        Tape actualTape = getStore().getTapeRentalMap().get(tape);
        if (actualTape != null) {
            return Collections.singletonList(actualTape);
        }
        return Collections.emptyList();
    }

    public boolean checkTapeReturnStatus(Rental rental, Date currentDate) {
        return rental.getActualReturnDate() != null && rental.getActualReturnDate().before(currentDate);
    }

    public int getNumberOfAvailableTapes() {
        int count = 0;
        for (Rental rental : tapeRentalMap.values()) {
            if (rental.getTape().isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public double calculateTotalRentalRevenue() {
        double sum = 0.0;
        for (Rental rental : tapeRentalMap.values()) {
            sum += rental.getTape().getPrice();
        }
        return Math.round(sum * 100.0) / 100.0;
    }

    public List<Rental> findOverdueCustomers(Date currentDate) {
        List<Rental> overdue = new ArrayList<>();
        for (Rental rental : tapeRentalMap.values()) {
            if (!rental.getTape().isAvailable() || 
                rental.getActualReturnDate() == null ||
                rental.getActualReturnDate().before(currentDate)) {
                overdue.add(rental);
            }
        }
        return overdue;
    }

    public int findMostRequestedTapes() {
        if (tapeRentalMap == null || tapeRentalMap.size() == 0) {
            return 0;
        }
        Map<Tape, Integer> countMap = new HashMap<>();
        for (Rental rental : tapeRentalMap.values()) {
            Tape tape = rental.getTape();
            countMap.put(tape, countMap.getOrDefault(tape, 0) + 1);
        }
        int maxCount = Collections.max(countMap.values());
        List<Tape> mostCounted = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostCounted.add(entry.getKey());
            }
        }
        return mostCounted;
    }

    public void requestTape(Tape tape, TapeRequest requestTape) {
        tape.setAvailable(false);
        tapeRentalMap.put(tape, new Rental(tape));
    }

    public void searchForAvailableTape(Tape tape, TapeRequest requestTape) {
        Tape actualTape = getStore().tapeRentalMap.get(tape);
        if (actualTape != null) {
            tapeRentalMap.put(tape, actualTape);
            tape.setAvailable(true);
        }
    }
}