import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a customer of the video rental store.
 */
 class Customer {
    private String accountNumber;
    private String idCard;
    private List<Rental> rentals = new ArrayList<>();

public Customer() {
    }
    public Customer(String accountNumber, String idCard) {
        this.accountNumber = accountNumber;
        this.idCard = idCard;
    }

    // Getters and setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Adds a rental to the customer's list of rentals and sets the back-reference.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        Objects.requireNonNull(rental, "Rental cannot be null");
        if (!this.rentals.contains(rental)) {
            this.rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from the customer's list and clears the back-reference.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        if (rental != null && this.rentals.remove(rental)) {
            rental.setCustomer(null);
        }
    }

    /**
     * Retrieves all active rentals (unreturned tapes) for this customer.
     * @return List of active rentals.
     */
    public List<Rental> getActiveRentals() {
        List<Rental> activeRentals = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                activeRentals.add(rental);
            }
        }
        return activeRentals;
    }

    /**
     * Lists bar codes of all unreturned tapes for this customer.
     * @return List of bar codes of unreturned tapes.
     */
    public List<String> listUnreturnedTapes() {
        List<String> unreturned = new ArrayList<>();
        for (Rental rental : getActiveRentals()) {
            unreturned.add(rental.getVideo().getBarCodeId());
        }
        return unreturned;
    }

    /**
     * Calculates the total past-due fees for all active rentals.
     * @return Total overdue fees rounded to two decimal places.
     */
    public double calculateTotalPastDueFees() {
        double total = 0.0;
        for (Rental rental : getActiveRentals()) {
            total += rental.calculateOverdueFee();
        }
        return Math.round(total * 100) / 100.0;
    }
}

/**
 * Represents a video tape available for rental.
 */
 class Video {
    private String barCodeId;
    private String title;
    private List<Rental> rentals = new ArrayList<>();

public Video() {
    }
    public Video(String barCodeId, String title) {
        this.barCodeId = barCodeId;
        this.title = title;
    }

    // Getters and setters
    public String getBarCodeId() { return barCodeId; }
    public void setBarCodeId(String barCodeId) { this.barCodeId = barCodeId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Adds a rental to the video's history and sets the back-reference.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        Objects.requireNonNull(rental, "Rental cannot be null");
        if (!this.rentals.contains(rental)) {
            this.rentals.add(rental);
            rental.setVideo(this);
        }
    }

    /**
     * Removes a rental from the video's history and clears the back-reference.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        if (rental != null && this.rentals.remove(rental)) {
            rental.setVideo(null);
        }
    }

    /**
     * Checks if the video is available for rental on a given date.
     * @param date The date to check availability for.
     * @return true if available, false otherwise.
     */
    public boolean isAvailableOn(LocalDate date) {
        for (Rental rental : rentals) {
            if (rental.isActiveOn(date)) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a rental transaction for a single video tape.
 */
 class Rental {
    private Video video;
    private Customer customer;
    private LocalDate rentalDate;
    private int rentalDays;
    private LocalDate dueDate;
    private LocalDate returnDate;

public Rental() {
    }
    public Rental(Video video, Customer customer, LocalDate rentalDate, int rentalDays) {
        setVideo(video);
        setCustomer(customer);
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.dueDate = rentalDate.plusDays(rentalDays);
    }

    // Getters and setters with bidirectional relationship maintenance
    public Video getVideo() { return video; }
    public void setVideo(Video video) {
        if (this.video != video) {
            Video oldVideo = this.video;
            this.video = video;
            if (oldVideo != null) oldVideo.removeRental(this);
            if (video != null) video.addRental(this);
        }
    }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) {
        if (this.customer != customer) {
            Customer oldCustomer = this.customer;
            this.customer = customer;
            if (oldCustomer != null) oldCustomer.removeRental(this);
            if (customer != null) customer.addRental(this);
        }
    }

    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { 
        this.rentalDate = rentalDate; 
        this.dueDate = rentalDate.plusDays(rentalDays);
    }

    public int getRentalDays() { return rentalDays; }
    public void setRentalDays(int rentalDays) { 
        this.rentalDays = rentalDays; 
        this.dueDate = rentalDate.plusDays(rentalDays);
    }

    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    /**
     * Checks if the rental is active on a given date.
     * @param date The date to check.
     * @return true if active, false otherwise.
     */
    public boolean isActiveOn(LocalDate date) {
        if (date.isBefore(rentalDate)) {
            return false;
        }
        if (returnDate == null) {
            return true;
        }
        return date.isBefore(returnDate);
    }

    /**
     * Calculates the overdue fee for this rental.
     * @return Overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee() {
        LocalDate effectiveReturnDate = (returnDate == null) ? LocalDate.now() : returnDate;
        if (effectiveReturnDate.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, effectiveReturnDate);
            double fee = daysOverdue * 0.5;
            return Math.round(fee * 100) / 100.0;
        }
        return 0.0;
    }
}

/**
 * Manages video rental transactions for a customer.
 */
 class RentalOrder {
    private String transactionId;
    private Customer customer;
    private LocalDate orderDate;
    private int rentalDays;
    private List<Rental> rentals = new ArrayList<>();

public RentalOrder() {
        this.orderDate = LocalDate.now();
    }
    public RentalOrder(String transactionId, Customer customer, int rentalDays) {
        this.transactionId = transactionId;
        this.customer = customer;
        this.orderDate = LocalDate.now();
        this.rentalDays = rentalDays;
    }

    // Getters and setters
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public int getRentalDays() { return rentalDays; }
    public void setRentalDays(int rentalDays) { this.rentalDays = rentalDays; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Adds a video rental to this order after verifying constraints.
     * @param video The video to rent.
     * @return true if rental was added, false if constraints are violated.
     */
    public boolean addRental(Video video) {
        // Check customer active rentals (<20) and no past-due
        if (customer.getActiveRentals().size() + rentals.size() >= 20) {
            return false;
        }
        if (customer.calculateTotalPastDueFees() > 0) {
            return false;
        }
        // Check tape availability for rental date
        if (!video.isAvailableOn(orderDate)) {
            return false;
        }
        // Create and add rental
        Rental rental = new Rental(video, customer, orderDate, rentalDays);
        rentals.add(rental);
        return true;
    }

    /**
     * Calculates the total price for this rental transaction.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice() {
        double baseFee = rentals.size() * rentalDays * 1.0;
        double pastDueFees = customer.calculateTotalPastDueFees();
        double total = baseFee + pastDueFees;
        return Math.round(total * 100) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:40:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
