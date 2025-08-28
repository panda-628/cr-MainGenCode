import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a customer in the store.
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

    /**
     * Generates overdue notices for unreturned rentals.
     * @return List of overdue notices or null if no overdue rentals exist.
     */
    public List<String> getOverdueNotices() {
        List<String> notices = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && LocalDate.now().isAfter(rental.getDueDate())) {
                notices.add("Overdue notice for " + rental.getTape().getTitle());
            }
        }
        return notices.isEmpty() ? null : notices;
    }
}

/**
 * Represents a tape in the store.
 */
class Tape {
    private String title;
    private double price;
    private boolean isAvailable;
    private List<Rental> rentals;

public Tape() {
        this.isAvailable = true;
        this.rentals = new ArrayList<>();
    }
    public Tape(String title, double price) {
        this.title = title;
        this.price = price;
        this.isAvailable = true;
        this.rentals = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public double getRentalPrice() {
        return price;
    }
}

/**
 * Represents a rental transaction for a tape.
 */
class Rental {
    private Customer customer;
    private Tape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private boolean returned;

public Rental() {
        this.returned = false;
    }
    public Rental(Customer customer, Tape tape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Tape getTape() {
        return tape;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void returnTape() {
        this.returned = true;
    }
}

/**
 * Manages tape requests and rental transactions.
 */
class StoreAssistant {
    private List<Tape> tapes;
    private List<Rental> rentals;

    public StoreAssistant() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Checks if a requested tape is available.
     * @param tapeTitle Title of the tape to check.
     * @return True if available, otherwise false.
     */
    public boolean checkAvailability(String tapeTitle) {
        for (Tape tape : tapes) {
            if (tape.getTitle().equalsIgnoreCase(tapeTitle) && tape.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Records a rental transaction.
     * @param customer The customer renting the tape.
     * @param tape The tape being rented.
     * @param rentalDate The date of rental.
     * @param dueDate The due date for the rental.
     * @return Message indicating the result of the operation.
     */
    public String recordRental(Customer customer, Tape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (tape.isAvailable()) {
            tape.setAvailable(false);
            Rental rental = new Rental(customer, tape, rentalDate, dueDate);
            customer.addRental(rental);
            rentals.add(rental);
            return "Rental recorded for " + customer.getName() + " for tape " + tape.getTitle();
        }
        return "Tape " + tape.getTitle() + " is not available.";
    }

    /**
     * Calculates total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places, or 0.00 if there are no rentals.
     */
    public double calculateTotalRevenue() {
        if (rentals.isEmpty()) {
            return 0.00;
        }
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            if (rental.isReturned()) {
                totalRevenue += rental.getTape().getPrice();
            }
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Calculates the average rental price for the store.
     * @return Average rental price, or 0.0 if there are no rentals.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        double totalPrice = 0.0;
        int count = 0;
        for (Rental rental : rentals) {
            if (rental.isReturned()) {
                totalPrice += rental.getTape().getPrice();
                count++;
            }
        }
        return count == 0 ? 0.0 : totalPrice / count;
    }

    /**
     * Finds and returns overdue notifications for customers with unreturned tapes.
     * @return List of overdue notifications or null if none exist.
     */
    public List<String> generateOverdueNotices() {
        List<String> overdueNotices = new ArrayList<>();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && LocalDate.now().isAfter(rental.getDueDate())) {
                overdueNotices.add("Overdue notice for " + rental.getCustomer().getName() + " for tape " + rental.getTape().getTitle());
            }
        }
        return overdueNotices.isEmpty() ? null : overdueNotices;
    }
}

/**
 * Represents the store management responsible for managing the store's operations.
 */
class StoreManagement {
    private List<Tape> tapes;

    public StoreManagement() {
        this.tapes = new ArrayList<>();
    }

    /**
     * Submits a new tape to the store.
     * @param tape The tape to be added.
     */
    public void submitNewTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Submits a price change for a tape.
     * @param tape The tape for which the price is changing.
     * @param newPrice The new price of the tape.
     */
    public void submitPriceChange(Tape tape, double newPrice) {
        tape.setPrice(newPrice);
    }
}

/**
 * Represents the store which aggregates all components.
 */
class Store {
    private StoreAssistant assistant;
    private StoreManagement management;

    public Store() {
        this.assistant = new StoreAssistant();
        this.management = new StoreManagement();
    }

    /**
     * Returns the number of available tapes in the store.
     * @return Number of available tapes, or 0 if none are available.
     */
    public int getNumberOfAvailableTapes() {
        int count = 0;
        for (Tape tape : assistant.getTapes()) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds the tape(s) requested by the most customers.
     * @return List of tapes with the highest number of requests.
     */
    public List<Tape> getMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (Rental rental : assistant.getRentals()) {
            requestCount.put(rental.getTape(), requestCount.getOrDefault(rental.getTape(), 0) + 1);
        }
        int maxRequests = 0;
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() > maxRequests) {
                maxRequests = entry.getValue();
                mostRequested.clear();
                mostRequested.add(entry.getKey());
            } else if (entry.getValue() == maxRequests) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:40:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample5\src\FJC.java:298: 错误: 找不到符号
        for (Tape tape : assistant.getTapes()) {
                                  ^
  符号:   方法 getTapes()
  位置: 类型为StoreAssistant的变量 assistant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample5\src\FJC.java:312: 错误: 找不到符号
        for (Rental rental : assistant.getRentals()) {
                                      ^
  符号:   方法 getRentals()
  位置: 类型为StoreAssistant的变量 assistant
2 个错误
=== END COMPILE LOG ===*/
