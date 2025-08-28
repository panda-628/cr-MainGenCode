import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Represents a musical tape
class Tape {
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private List<Rental> rentalHistory;

public Tape() {
        this.isAvailable = true;
        this.rentalHistory = new ArrayList<>();
    }
    public Tape(String title, double rentalPrice) {
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.rentalHistory = new ArrayList<>();
    }

    // Getters and setters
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

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public List<Rental> getRentalHistory() {
        return rentalHistory;
    }

    public void addRental(Rental rental) {
        rentalHistory.add(rental);
    }
}

// Represents a customer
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

    // Getters and setters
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
}

// Represents a rental transaction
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

    // Getters and setters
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

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
}

// Represents the store assistant
class StoreAssistant {
    private List<Tape> tapes;

    public StoreAssistant() {
        this.tapes = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Checks the availability of a requested tape.
     * @param title Title of the tape to check.
     * @return True if the tape is available, false otherwise.
     */
    public boolean checkTapeAvailability(String title) {
        for (Tape tape : tapes) {
            if (tape.getTitle().equals(title)) {
                return tape.isAvailable();
            }
        }
        return false;
    }

    /**
     * Records a rental transaction and updates the tape's availability.
     * @param customer The customer renting the tape.
     * @param tape The tape being rented.
     * @param rentalDate The date of rental.
     * @param dueDate The due date for returning the tape.
     * @return A message indicating the rental was successful or failed.
     */
    public String recordRental(Customer customer, Tape tape, Date rentalDate, Date dueDate) {
        if (tape.isAvailable()) {
            tape.setAvailable(false);
            Rental rental = new Rental(customer, tape, rentalDate, dueDate);
            customer.addRental(rental);
            tape.addRental(rental);
            return "Rental recorded successfully.";
        } else {
            return "Tape is not available for rental.";
        }
    }

    /**
     * Searches for the rental price of an available tape.
     * @param title Title of the tape to search for.
     * @return The rental price of the tape, or -1 if not found.
     */
    public double searchRentalPrice(String title) {
        for (Tape tape : tapes) {
            if (tape.getTitle().equals(title) && tape.isAvailable()) {
                return tape.getRentalPrice();
            }
        }
        return -1;
    }
}

// Represents the store management
class StoreManagement {
    private List<Tape> tapes;

    public StoreManagement() {
        this.tapes = new ArrayList<>();
    }

    public void addTape(Tape tape) {
        tapes.add(tape);
    }

    /**
     * Submits a price change for a tape.
     * @param title Title of the tape to change.
     * @param newPrice The new rental price.
     * @return A message indicating success or failure.
     */
    public String submitPriceChange(String title, double newPrice) {
        for (Tape tape : tapes) {
            if (tape.getTitle().equals(title)) {
                tape.setRentalPrice(newPrice);
                return "Price updated successfully.";
            }
        }
        return "Tape not found.";
    }
}

// Represents the store administration
class StoreAdministration {
    private List<Rental> rentals;

    public StoreAdministration() {
        this.rentals = new ArrayList<>();
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Calculates the total revenue from all rentals.
     * @return Total revenue rounded to 2 decimal places, or 0.00 if no rentals exist.
     */
    public double calculateTotalRevenue() {
        double totalRevenue = 0.0;
        for (Rental rental : rentals) {
            totalRevenue += rental.getTape().getRentalPrice();
        }
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    /**
     * Finds customers with overdue rentals and creates notifications.
     * @return A list of overdue notifications, or null if no overdue rentals exist.
     */
    public List<String> findOverdueCustomers() {
        List<String> notifications = new ArrayList<>();
        Date currentDate = new Date();
        for (Rental rental : rentals) {
            if (!rental.getDueDate().after(currentDate)) {
                notifications.add("Overdue notice for customer: " + rental.getCustomer().getName() + 
                                  ", Tape: " + rental.getTape().getTitle());
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determines the number of available tapes.
     * @return The count of available tapes, or 0 if none available.
     */
    public int countAvailableTapes() {
        int count = 0;
        for (Tape tape : tapes) {
            if (tape.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average rental price.
     * @return The average rental price, or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        if (rentals.isEmpty()) {
            return 0.0;
        }
        
        double totalRentalPrice = 0.0;
        for (Rental rental : rentals) {
            totalRentalPrice += rental.getTape().getRentalPrice();
        }
        return totalRentalPrice / rentals.size();
    }

    /**
     * Finds tapes requested by the most customers.
     * @return A list of tapes with the highest number of requests, or an empty list if none exist.
     */
    public List<Tape> findMostRequestedTapes() {
        Map<Tape, Integer> requestCount = new HashMap<>();
        for (Rental rental : rentals) {
            requestCount.put(rental.getTape(), requestCount.getOrDefault(rental.getTape(), 0) + 1);
        }

        int maxRequests = 0;
        List<Tape> mostRequested = new ArrayList<>();
        for (Map.Entry<Tape, Integer> entry : requestCount.entrySet()) {
            if (entry.getValue() > maxRequests) {
                mostRequested.clear();
                mostRequested.add(entry.getKey());
                maxRequests = entry.getValue();
            } else if (entry.getValue() == maxRequests) {
                mostRequested.add(entry.getKey());
            }
        }
        return mostRequested;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:40:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R18_MusicalStore_sample9\src\FJC.java:277: 错误: 找不到符号
        for (Tape tape : tapes) {
                         ^
  符号:   变量 tapes
  位置: 类 StoreAdministration
1 个错误
=== END COMPILE LOG ===*/
