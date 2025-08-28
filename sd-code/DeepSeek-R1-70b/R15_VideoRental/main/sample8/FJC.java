import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with account information and rental history.
 */
class Customer {
    private String id;
    private String accountNumber;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String accountNumber) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public List<Rental> getRentals() { return rentals; }

    /**
     * Adds a rental to the customer's rental list.
     * @param rental the rental to add
     */
    public void addRental(Rental rental) {
        this.rentals.add(rental);
    }
}

/**
 * Represents a video tape with title, ID, and daily price.
 */
class VideoTape {
    private String id;
    private String title;
    private BigDecimal dailyPrice;

public VideoTape() {
    }
    public VideoTape(String id, String title, BigDecimal dailyPrice) {
        this.id = id;
        this.title = title;
        this.dailyPrice = dailyPrice;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public BigDecimal getDailyPrice() { return dailyPrice; }
}

/**
 * Represents a rental transaction with associated dates and fees.
 */
class Rental {
    private Customer customer;
    private VideoTape videoTape;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Customer customer, VideoTape videoTape, LocalDate rentalDate, LocalDate dueDate) {
        this.customer = customer;
        this.videoTape = videoTape;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
    }

    // Getters and Setters
    public Customer getCustomer() { return customer; }
    public VideoTape getVideoTape() { return videoTape; }
    public LocalDate getRentalDate() { return rentalDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    /**
     * Calculates the past-due amount for this rental.
     * @param returnDate the date the tape was returned
     * @return the past-due fee
     */
    public BigDecimal calculatePastDueAmount(LocalDate returnDate) {
        if (returnDate == null) {
            returnDate = LocalDate.now();
        }
        
        if (returnDate.isBefore(this.dueDate) || returnDate.equals(this.dueDate)) {
            return BigDecimal.ZERO;
        }
        
        long overdueDays = java.time.Duration.between(this.dueDate.atStartOfDay(), 
                returnDate.atStartOfDay()).toDays();
        return BigDecimal.valueOf(overdueDays * 0.5).setScale(2);
    }
}

/**
 * Manages the video tape rentals and related operations.
 */
class VideoRentalStore {
    private List<Customer> customers;
    private List<VideoTape> videoTapes;

    public VideoRentalStore() {
        this.customers = new ArrayList<>();
        this.videoTapes = new ArrayList<>();
    }

    // Getters and Setters
    public List<Customer> getCustomers() { return customers; }
    public List<VideoTape> getVideoTapes() { return videoTapes; }

    /**
     * Checks if a video tape is available for rental.
     * @param videoTape the tape to check
     * @return true if available, false otherwise
     */
    public boolean isVideoTapeAvailable(VideoTape videoTape) {
        for (Customer customer : customers) {
            for (Rental rental : customer.getRentals()) {
                if (rental.getVideoTape().equals(videoTape) && rental.getReturnDate() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Adds a new video tape rental for a customer.
     * @param customer the renting customer
     * @param videoTape the tape to rent
     * @param rentalDate the rental date
     * @param dueDate the due date
     * @return true if rental was successful, false otherwise
     */
    public boolean addVideoTapeRental(Customer customer, VideoTape videoTape, 
            LocalDate rentalDate, LocalDate dueDate) {
        if (customer.getRentals().size() >= 20) {
            return false;
        }
        
        if (!isVideoTapeAvailable(videoTape)) {
            return false;
        }
        
        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        
        Rental newRental = new Rental(customer, videoTape, rentalDate, dueDate);
        customer.addRental(newRental);
        return true;
    }

    /**
     * Returns unreturned tapes for a customer.
     * @param customer the customer to check
     * @return list of unreturned tapes
     */
    public List<VideoTape> listUnreturnedTapes(Customer customer) {
        List<VideoTape> unreturned = new ArrayList<>();
        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideoTape());
            }
        }
        return unreturned;
    }

    /**
     * Calculates the total price for a customer's rental transaction.
     * @param customer the customer
     * @return total price
     */
    public BigDecimal calculateTotalPrice(Customer customer) {
        BigDecimal total = BigDecimal.ZERO;
        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                long rentalDays = java.time.Duration.between(rental.getRentalDate().atStartOfDay(), 
                        LocalDate.now().atStartOfDay()).toDays();
                total.add(BigDecimal.valueOf(rentalDays));
                
                BigDecimal overdueFee = rental.calculatePastDueAmount(null);
                total.add(overdueFee);
            }
        }
        return total.setScale(2);
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:40:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
