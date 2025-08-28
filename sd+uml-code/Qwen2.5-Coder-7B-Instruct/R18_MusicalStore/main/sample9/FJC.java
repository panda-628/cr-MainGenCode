import java.util.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;

/**
 * Represents a musical tape with a price and availability status.
 */
class Tape {
    private double price;
    private boolean isAvailable;

    /**
     * Creates a new tape with the given price and availability status.
     * @param price The price of the tape.
     * @param isAvailable The availability status of the tape.
     */
    public Tape(double price, boolean isAvailable) {
        this.price = price;
        this.isAvailable = isAvailable;
    }

    /**
     * Returns the price of the tape.
     * @return The price of the tape.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the tape.
     * @param price The new price of the tape.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Returns the availability status of the tape.
     * @return The availability status of the tape.
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Sets the availability status of the tape.
     * @param isAvailable The new availability status of the tape.
     */
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}

/**
 * Represents a customer who can request and return tapes.
 */
class Customer {
    private List<TapeRequest> requests = new ArrayList<>();

    /**
     * Requests a tape from the store.
     * @param tape The tape to request.
     * @return A tape request object.
     */
    public TapeRequest requestTape(Tape tape) {
        TapeRequest request = new TapeRequest(tape);
        requests.add(request);
        return request;
    }

    /**
     * Returns a tape to the store.
     * @param tape The tape to return.
     * @param currentDate The current date.
     * @return True if the tape was returned successfully, false otherwise.
     */
    public boolean returnTape(Tape tape, LocalDate currentDate) {
        for (TapeRequest request : requests) {
            if (request.getTape().equals(tape)) {
                request.setReturnDate(currentDate);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a tape request made by a customer.
 */
class TapeRequest {
    private Tape tape;
    private LocalDate requestDate;
    private LocalDate returnDate;

    /**
     * Creates a new tape request for the given tape.
     * @param tape The tape to request.
     */
    public TapeRequest(Tape tape) {
        this.tape = tape;
        this.requestDate = LocalDate.now();
    }

    /**
     * Returns the tape associated with the request.
     * @return The tape associated with the request.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Returns the request date of the tape.
     * @return The request date of the tape.
     */
    public LocalDate getRequestDate() {
        return requestDate;
    }

    /**
     * Returns the return date of the tape.
     * @return The return date of the tape.
     */
    public LocalDate getReturnDate() {
        return returnDate;
    }

    /**
     * Sets the return date of the tape.
     * @param returnDate The new return date of the tape.
     */
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}

/**
 * Represents a rental of a tape by a customer.
 */
class Rental {
    private Tape tape;
    private LocalDate due;
    private LocalDate actualReturnDate;

    /**
     * Creates a new rental for the given tape and due date.
     * @param tape The tape to rent.
     * @param due The due date for the rental.
     */
    public Rental(Tape tape, LocalDate due) {
        this.tape = tape;
        this.due = due;
    }

    /**
     * Returns the tape associated with the rental.
     * @return The tape associated with the rental.
     */
    public Tape getTape() {
        return tape;
    }

    /**
     * Returns the due date for the rental.
     * @return The due date for the rental.
     */
    public LocalDate getDueDate() {
        return due;
    }

    /**
     * Returns the actual return date of the rental.
     * @return The actual return date of the rental.
     */
    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }

    /**
     * Sets the actual return date of the rental.
     * @param actualReturnDate The new actual return date of the rental.
     */
    public void setActualReturnDate(LocalDate actualReturnDate) {
        this.actualReturnDate = actualReturnDate;
    }
}

/**
 * Represents a notification for an overdue rental.
 */
class OverdueNotification {
    private Rental rental;

    /**
     * Creates a new overdue notification for the given rental.
     * @param rental The rental that is overdue.
     */
    public OverdueNotification(Rental rental) {
        this.rental = rental;
    }

    /**
     * Returns the rental associated with the notification.
     * @return The rental associated with the notification.
     */
    public Rental getRental() {
        return rental;
    }
}

/**
 * Represents the musical store with tapes, customers, rental requests, rentals, and overdue notifications.
 */
class Store {
    private List<Tape> tapes = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<TapeRequest> requests = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<OverdueNotification> notifications = new ArrayList<>();

    /**
     * Calculates the total revenue from all rentals for the store.
     * @return The total revenue from all rentals, rounded to 2 decimal places.
     */
    public double calculateTotalRentalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() != null) {
                totalRevenue += rental.getTape().getPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes and creates an overdue notification for each overdue rental.
     * @param currentDate The current date.
     * @return A list of overdue notifications.
     */
    public List<OverdueNotification> findOverdueCustomers(LocalDate currentDate) {
        List<OverdueNotification> overdueNotifications = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() == null && rental.getDueDate().isBefore(currentDate)) {
                overdueNotifications.add(new OverdueNotification(rental));
            }
        }
        return overdueNotifications;
    }

    /**
     * Returns the number of available tapes.
     * @return The number of available tapes.
     */
    public int getNumberOfAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average rental price for the store.
     * @return The average rental price, or 0.0 if there are no rentals.
     */
    public double calculateAverageRentalPrice() {
        double totalRevenue = 0.0;
        int rentalCount = 0;
        for (Rental rental : rentals) {
            if (rental.getActualReturnDate() != null) {
                totalRevenue += rental.getTape().getPrice();
                rentalCount++;
            }
        }
        return rentalCount > 0 ? totalRevenue / rentalCount : 0.0;
    }

    /**
     * Finds tapes requested by most customers.
     * @return A list of tapes requested by the most customers.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestMap = new HashMap<>();
        for (TapeRequest request : requests) {
            requestMap.put(request.getTape(), requestMap.getOrDefault(request.getTape(), 0) + 1);
        }
        return requestMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .map(Map.Entry::getKey)
                .toList();
    }

    /**
     * Adds new tapes to the store.
     * @param tapes The list of tapes to add.
     */
    public void addNewTapes(List<Tape> tapes) {
        this.tapes.addAll(tapes);
    }

    /**
     * Checks the availability of the requested tape.
     * @param request The tape request to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(TapeRequest request) {
        return request.getTape().isAvailable();
    }

    /**
     * Searches for an available tape for the given request.
     * @param request The tape request to search for.
     * @return The available tape, or null if no tape is available.
     */
    public Tape searchForAvailableTape(TapeRequest request) {
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                tape.setAvailable(false);
                return tape;
            }
        }
        return null;
    }

    /**
     * Searches for the rental price of the available tape for the given request.
     * @param request The tape request to search for.
     * @return The rental price of the available tape.
     */
    public double searchRentalPrice(TapeRequest request) {
        Tape tape = searchForAvailableTape(request);
        return tape != null ? tape.getPrice() : 0.0;
    }

    /**
     * Checks the status of the tape to be returned by the customer.
     * @param rental The rental to check.
     * @return True if the tape is overdue, false otherwise.
     */
    public boolean checkTapeReturnStatus(Rental rental) {
        return rental.getActualReturnDate() == null && rental.getDueDate().isBefore(LocalDate.now());
    }

    /**
     * Records a rental by updating the rental list.
     * @param rental The rental to record.
     */
    public void recordRental(Rental rental) {
        rentals.add(rental);
    }
}