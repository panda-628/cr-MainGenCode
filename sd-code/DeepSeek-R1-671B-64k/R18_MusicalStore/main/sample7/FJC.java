import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

 class MusicalStore {
    private List<Tape> tapes = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

public MusicalStore() {
    }
    public List<Tape> getTapes() {
        return tapes;
    }

    public void setTapes(List<Tape> tapes) {
        this.tapes = tapes;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public void receiveRequest(Customer customer, Tape tape) {
        Request request = new Request(customer, tape, LocalDate.now());
        requests.add(request);
        customer.addRequest(request);
    }

    public void receiveNewTape(Tape tape) {
        tapes.add(tape);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
        rental.getTape().setCurrentRental(rental);
        rental.getTape().setAvailable(false);
        rental.getCustomer().addRental(rental);
    }

    public void returnRental(Rental rental, LocalDate returnDate) {
        rental.setReturnDate(returnDate);
        rental.getTape().setCurrentRental(null);
        rental.getTape().setAvailable(true);
    }

    public List<String> sendOverdueNotices() {
        List<OverdueNotice> notices = findOverdueRentalsAndCreateNotices();
        if (notices == null) {
            return Collections.emptyList();
        }
        List<String> messages = new ArrayList<>();
        for (OverdueNotice notice : notices) {
            String message = "Overdue notice for customer: " + notice.getCustomer().getName() +
                    ", Tape: " + notice.getRental().getTape().getTitle() +
                    ", Due Date: " + notice.getRental().getDueDate();
            messages.add(message);
        }
        return messages;
    }

    /**
     * Calculates the total revenue from all returned rentals.
     * Revenue per rental is computed as (number of days rented) * (tape's rental price per day).
     * 
     * @return total revenue rounded to 2 decimal places, or 0.00 if there are no returned rentals.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            if (rental.getReturnDate() != null) {
                long diffInMillis = rental.getReturnDate().atStartOfDay().toEpochSecond(java.time.ZoneOffset.UTC) * 1000
                        - rental.getRentalDate().atStartOfDay().toEpochSecond(java.time.ZoneOffset.UTC) * 1000;
                long days = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
                total += days * rental.getTape().getRentalPrice();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Finds overdue rentals and creates an overdue notice for each.
     * An overdue rental is unreturned and has a due date strictly before the current date.
     * 
     * @return a list of OverdueNotice objects for overdue rentals, or null if none exist.
     */
    public List<OverdueNotice> findOverdueRentalsAndCreateNotices() {
        List<OverdueNotice> notices = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().isBefore(LocalDate.now())) {
                notices.add(new OverdueNotice(rental.getCustomer(), rental));
            }
        }
        if (notices.isEmpty()) {
            return null;
        }
        return notices;
    }

    /**
     * Counts the number of tapes currently available for rental.
     * 
     * @return the count of available tapes, or 0 if none are available.
     */
    public int getAvailableTapesCount() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average rental price per returned rental.
     * 
     * @return average rental price, or 0.0 if there are no returned rentals.
     */
    public double calculateAverageRentalPrice() {
        int count = 0;
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.getReturnDate() != null) {
                long diffInMillis = rental.getReturnDate().atStartOfDay().toEpochSecond(java.time.ZoneOffset.UTC) * 1000
                        - rental.getRentalDate().atStartOfDay().toEpochSecond(java.time.ZoneOffset.UTC) * 1000;
                long days = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
                totalRevenue += days * rental.getTape().getRentalPrice();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return totalRevenue / count;
    }

    /**
     * Finds the tape(s) with the highest number of customer requests.
     * 
     * @return a list of most requested tapes, or an empty list if no requests exist.
     */
    public List<Tape> getMostRequestedTapes() {
        Map<Tape, Integer> tapeRequestCount = new HashMap<>();
        for (Request request : requests) {
            Tape tape = request.getTape();
            tapeRequestCount.put(tape, tapeRequestCount.getOrDefault(tape, 0) + 1);
        }

        if (tapeRequestCount.isEmpty()) {
            return new ArrayList<>();
        }

        int maxCount = Collections.max(tapeRequestCount.values());
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : tapeRequestCount.entrySet()) {
            if (entry.getValue() == maxCount) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }
}

class Tape {
    private int id;
    private String title;
    private double rentalPrice;
    private boolean available;
    private Rental currentRental;

public Tape() {
        this.available = true;
    }
    public Tape(int id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Rental getCurrentRental() {
        return currentRental;
    }

    public void setCurrentRental(Rental currentRental) {
        this.currentRental = currentRental;
    }
}

class Customer {
    private int id;
    private String name;
    private String address;
    private List<Rental> rentals = new ArrayList<>();
    private List<Request> requests = new ArrayList<>();

public Customer() {
    }
    public Customer(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void addRequest(Request request) {
        requests.add(request);
    }
}

class Request {
    private int id;
    private Customer customer;
    private Tape tape;
    private LocalDate requestDate;

public Request() {
    }
    public Request(Customer customer, Tape tape, LocalDate requestDate) {
        this.customer = customer;
        this.tape = tape;
        this.requestDate = requestDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }
}

class Rental {
    private int id;
    private Tape tape;
    private Customer customer;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public Rental() {
    }
    public Rental(int id, Tape tape, Customer customer, LocalDate rentalDate, LocalDate dueDate) {
        this.id = id;
        this.tape = tape;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}

class OverdueNotice {
    private Customer customer;
    private Rental rental;

public OverdueNotice() {
    }
    public OverdueNotice(Customer customer, Rental rental) {
        this.customer = customer;
        this.rental = rental;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}

class StoreAssistant {
    private MusicalStore store;

public StoreAssistant() {
    }
    public StoreAssistant(MusicalStore store) {
        this.store = store;
    }

    public boolean checkAvailability(Tape tape) {
        return tape.isAvailable();
    }

    public List<Tape> searchAvailableTapes() {
        List<Tape> availableTapes = new ArrayList<>();
        for (Tape tape : store.getTapes()) {
            if (tape.isAvailable()) {
                availableTapes.add(tape);
            }
        }
        return availableTapes;
    }

    public double getRentalPrice(Tape tape) {
        return tape.getRentalPrice();
    }

    public String checkTapeStatus(Tape tape) {
        if (tape.isAvailable()) {
            return "Available";
        } else {
            return "Rented, due on: " + tape.getCurrentRental().getDueDate();
        }
    }

    public void recordRental(Rental rental) {
        store.addRental(rental);
    }

    public String askAddress(Customer customer) {
        return customer.getAddress();
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:09:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
