import java.util.ArrayList;
import java.util.List;

 class Store {
    private final List<Tape> tapesList;
    private final List<Rental> rentalsList;
    private final Map<Tape, Integer> tapeRequestsMap;

    public Store() {
        tapesList = new ArrayList<>();
        rentalsList = new ArrayList<>();
        tapeRequestsMap = new HashMap<>();
    }

    public void addNewTapes(LessThanOrEqualRentalDueDate dueDate, List<Tape> tapes) {
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                tapeList.add(tape);
                tapeRequestsMap.put(tape, tapeRequestsMap.getOrDefault(tape, 0) + 1);
            }
        }
    }

    public boolean checkTapeAvailability(TapeRequest request) {
        Tape tape = request.getTape();
        return tape != null && tape.isAvailable();
    }

    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : tapesList) {
            if (tape.getRequest() == request && tape.isAvailable()) {
                return tape;
            }
        }
        return null;
    }

    public double searchRentalPrice(TapeRequest request) {
        for (Tape tape : tapesList) {
            if (tape.getRequest() == request) {
                return tape.getPrice();
            }
        }
        return 0.0;
    }

    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() < rental.getDueDate();
    }

    public void recordRental(Rental rental) {
        rental.setActualReturnDate(currentDate);
        if (realtapeRequestsMap.get(rental) != null && rental.getActualReturnDate() < rental.getDueDate()) {
            OverdueNotification notification = new OverdueNotification(rental.getDueDate(), currentDate);
            Customer customer = rental.getCustomer();
            if (customer != null) {
                customer.addOverdueNotification(notification);
            }
        }
    }

    public List<Tapes> getNumberOfAvailableTapes() {
        int count = 0;
        for (Tape tape : tapesList) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public double calculateTotalRentalRevenue() {
        double total = 0.0;
        for (Rental rental : rentalsList) {
            total += rental.getPrice();
        }
        return total;
    }

    public List<Tape> findMostRequestedTapes() {
        if (tapeRequestsMap.isEmpty()) {
            return new ArrayList<>();
        }
        int maxCount = -1;
        for (Map.Entry<Tape, Integer> entry : tapeRequestsMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
            }
        }
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : tapeRequestsMap.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }

    public double calculateAverageRentalPrice() {
        if (rentalsList.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Rental rental : rentalsList) {
            sum += rental.getPrice();
        }
        return sum / rentalsList.size();
    }
}

interface TapeRequest {
    String getTape() : String;
}

 class Tape {
    private final String tape;
    private final double price;

    public Tape() {
        this.tape = "";
        this.price = 0.0;
    }

    public String getTape() : String {
        return tape;
    }

    public double getPrice() : double {
        return price;
    }

    public void setAvailable(boolean available : boolean) {
        this.available = available;
    }

    public boolean isAvailable() : boolean {
        return available;
    }

    public String toString() : String {
        return "tape(" + tape + ")";
    }
}

 class TapeRequest {
    private final String tape;

    public TapeRequest(String tape) {
        this.tape = tape;
    }

    @Override
    public String toString() {
        return "tape(" + tape + ")";
    }

    public String getTape() : String {
        return tape;
    }
}

 class Rental {
    private final String dueDate;
    private final Date actualReturnDate;
    private final Customer customer;

    public Rental(String dueDate, Date actualReturnDate, Customer customer) {
        this.dueDate = dueDate;
        this.actualReturnDate = actualReturnDate;
        this.customer = customer;
    }

    @Override
    public String toString() {
        return "Rental(dueDate=" + dueDate + ", actualReturnDate=" + actualReturnDate + ", customer=" + customer + ")";
    }

    public String getDueDate() : String {
        return dueDate;
    }

    public String getActualReturnDate() : String {
        return actualReturnDate.toString();
    }

    public String getCustomer() : Customer {
        return customer;
    }

    public boolean isOverdue() {
        return actualReturnDate != null && actualReturnDate < dueDate;
    }

    public void setDueDate(String dueDate) : String {
        this.dueDate = dueDate;
    }

    public void setActualReturnDate(Date actualReturnDate) : Date {
        this.actualReturnDate = actualReturnDate;
    }
}

 class Customer {
    private final String name;
    private final List<TapeRequest> requests;

    public Customer(String name) {
        this.name = name;
        this.requests = new ArrayList<>();
    }

    public String getName() : String {
        return name;
    }

    public void addRequest(TapeRequest request) {
        this.requests.add(request);
    }

    public List<TapeRequest> getRequests() : List<TapeRequest> {
        return requests;
    }

    public String getNumberOfRequests() : int {
        return requests.size();
    }

    public void addNewRequest(TapeRequest request) {
        this.requests.add(request);
    }

    public void returnTape(TapeRequest tapeRequest, Tape tape, boolean available) {
        TapeRequest request = tapeRequest;
        String tapeId = tape.getTape();
        String dueDate = tape.getDueDate();
        String actualReturnDate = tape.getActualReturnDate();
        String customerName = request.getTape();

        if (tape.getAvailable()) {
            tape.setAvailable(false);
            request.setAvailable(false);
            if (!available) {
                addNewRequest(tapeRequest);
            }
        } else {
            addNewRequest(tapeRequest);
        }

        if (actualReturnDate != null && actualReturnDate < dueDate) {
            OverdueNotification notification = new OverdueNotification(dueDate, actualReturnDate);
            Customer customer = new Customer(customerName);
            if (customer != null) {
                customer.addOverdueNotification(notification);
            }
        }
    }
}

 interface OverdueNotification {
    void addOverdueNotification(Rental rental);
}

 class OverdueNotification {
    private final String dueDate;
    private final String actualReturnDate;

    public OverdueNotification(String dueDate, String actualReturnDate) {
        this.dueDate = dueDate;
        this.actualReturnDate = actualReturnDate;
    }

    public void addOverdueNotification(Rental rental) {
        rental.setOverdue(true);
    }
}