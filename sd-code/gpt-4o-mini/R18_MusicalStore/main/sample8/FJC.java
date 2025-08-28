import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer in the musical store.
 */
class Customer {
    private String name;
    private String address;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.rentals = new ArrayList<>();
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

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }
}

/**
 * Represents a musical tape available for rental.
 */
class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private List<Customer> requestedBy;

public Tape() {
        this.isAvailable = true;
        this.requestedBy = new ArrayList<>();
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requestedBy = new ArrayList<>();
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
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public List<Customer> getRequestedBy() {
        return requestedBy;
    }

    public void addRequest(Customer customer) {
        requestedBy.add(customer);
    }

    public void removeRequest(Customer customer) {
        requestedBy.remove(customer);
    }
}

/**
 * Represents a rental transaction between a customer and a tape.
 */
class Rental {
    private Customer customer;
    private Tape tape;
    private Date rentalDate;
    private Date dueDate;

public Rental() {
    }
    public Rental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }
}

/**
 * Handles tape requests and rental updates.
 */
class StoreAssistant {
    private List<Rental> rentals;
    private List<Tape> tapes;

    public StoreAssistant() {
        this.rentals = new ArrayList<>();
        this.tapes = new ArrayList<>();
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
        rental.getTape().setAvailable(false);
        rental.getCustomer().addRental(rental);
    }

    public void returnTape(Rental rental) {
        rental.getTape().setAvailable(true);
        rental.getCustomer().removeRental(rental);
        rentals.remove(rental);
    }

    /**
     * Checks availability of a requested tape.
     * @param tape The tape to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkAvailability(Tape tape) {
        return tape.isAvailable();
    }

    /**
     * Searches for the rental price of an available tape.
     * @param tape The tape to check.
     * @return The rental price of the tape, or 0 if not available.
     */
    public double searchRentalPrice(Tape tape) {
        return tape.isAvailable() ? tape.getRentalPrice() : 0;
    }
}

/**
 * Manages price changes and new tapes for the store.
 */
class StoreManagement {
    private List<Tape> tapes;

    public StoreManagement() {
        this.tapes = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    public void updateTapePrice(Tape tape, double newPrice) {
        tape.setRentalPrice(newPrice);
    }
}

/**
 * Produces rental reports for the store.
 */
class StoreAdministration {
    private List<Rental> rentals;

public StoreAdministration() {
    }
    public StoreAdministration(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Calculates total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places, or 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getTape().getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue tapes and creates overdue notifications.
     * @return List of overdue notifications or null if no overdue rentals exist.
     */
    public List<String> findOverdueCustomers() {
        List<String> notifications = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (rental.getDueDate().before(currentDate)) {
                notifications.add("Overdue Notification for " + rental.getCustomer().getName() + ": Tape " + rental.getTape().getTitle() + " is overdue.");
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determines the number of available tapes.
     * @param tapes The list of tapes to check.
     * @return The number of available tapes, or 0 if there are none.
     */
    public int countAvailableTapes(List<Tape> tapes) {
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
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Rental rental : rentals) {
            total += rental.getTape().getRentalPrice();
        }
        return Math.round((total / rentals.size()) * 100.0) / 100.0;
    }

    /**
     * Finds tapes requested by most customers.
     * @return List of tapes with the highest number of customer requests or an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (Tape tape : tapes) {
            requestCount.put(tape, tape.getRequestedBy().size());
        }
        int maxRequests = requestCount.values().stream().max(Integer::compare).orElse(0);
        List<Tape> mostRequestedTapes = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() == maxRequests) {
                mostRequestedTapes.add(entry.getKey());
            }
        }
        return mostRequestedTapes.isEmpty() ? new ArrayList<>() : mostRequestedTapes;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:40:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample8\src\FJC.java:271: 错误: 找不到符号
        for (Tape tape : tapes) {
                         ^
  符号:   变量 tapes
  位置: 类 StoreAdministration
1 个错误
=== END COMPILE LOG ===*/
