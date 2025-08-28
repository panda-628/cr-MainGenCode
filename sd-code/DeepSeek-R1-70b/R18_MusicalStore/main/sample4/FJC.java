import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Customer {
    private int id;
    private String name;
    private String address;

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
}

class Tape {
    private int id;
    private String title;
    private double rentalPrice;
    private boolean isAvailable;
    private int requestedCount;

public Tape() {
        this.isAvailable = true;
        this.requestedCount = 0;
    }
    public Tape(int id, String title, double rentalPrice) {
        this.id = id;
        this.title = title;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true;
        this.requestedCount = 0;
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
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public int getRequestedCount() {
        return requestedCount;
    }

    public void setRequestedCount(int requestedCount) {
        this.requestedCount = requestedCount;
    }

    public void incrementRequestedCount() {
        this.requestedCount++;
    }
}

class Rental {
    private int id;
    private Customer customer;
    private Tape tape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean isReturned;
    private double rentalPrice;

public Rental() {
        this.returnDate = null;
        this.isReturned = false;
    }
    public Rental(int id, Customer customer, Tape tape, LocalDate rentalDate, LocalDate dueDate, double rentalPrice) {
        this.id = id;
        this.customer = customer;
        this.tape = tape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.isReturned = false;
        this.rentalPrice = rentalPrice;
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

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }
}

class OverdueNotification {
    private String customerName;
    private String tapeTitle;
    private LocalDate dueDate;

public OverdueNotification() {
    }
    public OverdueNotification(String customerName, String tapeTitle, LocalDate dueDate) {
        this.customerName = customerName;
        this.tapeTitle = tapeTitle;
        this.dueDate = dueDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getTapeTitle() {
        return tapeTitle;
    }

    public void setTapeTitle(String tapeTitle) {
        this.tapeTitle = tapeTitle;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}

 class Store {
    private List<Tape> tapes;
    private List<Rental> rentals;

    public Store() {
        this.tapes = new ArrayList<>();
        this.rentals = new ArrayList<>();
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

    // Helper method to add a tape
    public void addTape(Tape tape) {
        this.tapes.add(tape);
    }

    // Helper method to add a rental
    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }

    /**
     * Calculate total revenue from all rentals for the store.
     * @return A double value representing total revenue rounded to 2 decimal places.
     */
    public double calculateTotalRevenue() {
        double total = 0.0;
        for (Rental rental : rentals) {
            if (rental.isReturned()) {
                total += rental.getRentalPrice();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Find customers with overdue tapes and create an overdue notification for each.
     * @return A list of OverdueNotification objects or null if no overdue rentals exist.
     */
    public List<OverdueNotification> findOverdueRentals() {
        List<OverdueNotification> notifications = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Rental rental : rentals) {
            if (!rental.isReturned() && rental.getDueDate().isBefore(today)) {
                OverdueNotification notification = new OverdueNotification(
                        rental.getCustomer().getName(),
                        rental.getTape().getTitle(),
                        rental.getDueDate()
                );
                notifications.add(notification);
            }
        }
        return notifications.isEmpty() ? null : notifications;
    }

    /**
     * Determine the number of available tapes.
     * @return The count of available tapes.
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
     * Calculate the average rental price for the store.
     * @return The average rental price or 0.0 if no rentals exist.
     */
    public double calculateAverageRentalPrice() {
        double total = 0.0;
        int count = 0;
        for (Rental rental : rentals) {
            if (rental.isReturned()) {
                total += rental.getRentalPrice();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    /**
     * Find tapes requested by the most customers.
     * @return A list of tapes with the highest request count or an empty list if no requests exist.
     */
    public List<Tape> findMostRequestedTapes() {
        if (tapes.isEmpty()) {
            return new ArrayList<>();
        }
        int maxRequests = Integer.MIN_VALUE;
        for (Tape tape : tapes) {
            if (tape.getRequestedCount() > maxRequests) {
                maxRequests = tape.getRequestedCount();
            }
        }
        List<Tape> mostRequested = new ArrayList<>();
        for (Tape tape : tapes) {
            if (tape.getRequestedCount() == maxRequests && maxRequests != 0) {
                mostRequested.add(tape);
            }
        }
        return mostRequested;
    }

    // Helper method to increment requested count for a tape
    public void requestTape(Tape tape) {
        tape.incrementRequestedCount();
    }

    // Helper method to rent a tape
    public void rentTape(Customer customer, Tape tape, LocalDate rentalDate, LocalDate dueDate) {
        if (tape.isAvailable()) {
            tape.setAvailable(false);
            Rental rental = new Rental(
                    rentals.size() + 1,
                    customer,
                    tape,
                    rentalDate,
                    dueDate,
                    tape.getRentalPrice()
            );
            this.addRental(rental);
        }
    }

    // Helper method to return a tape
    public void returnTape(Rental rental) {
        if (!rental.isReturned()) {
            rental.setReturned(true);
            rental.setReturnDate(LocalDate.now());
            rental.getTape().setAvailable(true);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:49:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
