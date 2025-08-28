import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();
    
    public Customer(String id) {
        this.id = id;
    }

    /**
     * Add a video tape rental after validating constraints.
     * @param tape The tape to rent
     * @param rentalDays Number of days to rent
     * @param currentDate Current date for validation
     * @return true if rental is successful, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, int rentalDays, LocalDate currentDate) {
        if (rentals.size() >= 20) {
            return false; // Max 20 rentals
        }
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false; // Past due amount exists
        }
        if (!tape.isAvailable(currentDate)) {
            return false; // Tape unavailable
        }
        
        VideoRental rental = new VideoRental(tape, currentDate, rentalDays);
        rentals.add(rental);
        return true;
    }

    /**
     * Get all unreturned tapes for this customer.
     * @return List of unreturned tapes
     */
    public List<Tape> getUnreturnedTapes() {
        return rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .map(VideoRental::getTape)
            .collect(Collectors.toList());
    }

    /**
     * Calculate total past-due amount for all rentals.
     * @param currentDate Date to calculate overdue fees
     * @return Total overdue amount rounded to 2 decimals
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        return rentals.stream()
            .mapToDouble(rental -> rental.calculateOwedPastDueAmount(currentDate))
            .sum();
    }
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
}

 class Tape {
    private String id;
    private String videoInformation;
    
    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    /**
     * Check tape availability for given date.
     * @param currentDate Date to check availability
     * @return true if available, false otherwise
     */
    public boolean isAvailable(LocalDate currentDate) {
        return VideoRental.getActiveRentals().stream()
            .noneMatch(rental -> 
                rental.getTape().equals(this) && 
                rental.getReturnDate() == null
            );
    }
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getVideoInformation() { return videoInformation; }
    public void setVideoInformation(String videoInformation) { this.videoInformation = videoInformation; }
}

 class VideoRental {
    private static final List<VideoRental> activeRentals = new ArrayList<>();
    
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Tape tape;
    
    public VideoRental(Tape tape, LocalDate rentalDate, int rentalDays) {
        this.tape = tape;
        this.dueDate = rentalDate.plusDays(rentalDays);
        activeRentals.add(this);
    }

    /**
     * Calculate owed past-due amount.
     * @param currentDate Date to calculate overdue
     * @return Overdue amount rounded to 2 decimals
     */
    public double calculateOwedPastDueAmount(LocalDate currentDate) {
        LocalDate referenceDate = (returnDate != null) ? returnDate : currentDate;
        
        if (referenceDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, referenceDate);
            double fee = overdueDays * 0.5;
            return Math.round(fee * 100.0) / 100.0;
        }
        return 0.0;
    }

    // Static helper methods
    public static List<VideoRental> getActiveRentals() {
        return new ArrayList<>(activeRentals);
    }
    
    // Getters and setters with back-reference management
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
        if (returnDate != null) {
            activeRentals.remove(this);
        }
    }
    
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { 
        if (this.tape != null) this.tape = null;
        this.tape = tape;
    }
}

 class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;
    
    public RentalTransaction(Customer customer, LocalDate rentalDate) {
        this.customer = customer;
        this.rentalDate = rentalDate;
    }

    /**
     * Calculate total rental price.
     * @param rentalDays Rental duration in days
     * @param currentDate Date for fee calculation
     * @return Total price rounded to 2 decimals
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        // Base rental fee
        double baseFee = rentals.size() * rentalDays * 1.0;
        
        // Overdue fees for existing rentals
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        
        totalPrice = baseFee + overdueFees;
        return Math.round(totalPrice * 100.0) / 100.0;
    }
    
    /**
     * Process payment for the transaction.
     * @param amountPaid Payment amount
     * @param currentDate Transaction date
     * @return Change amount or -1 if insufficient payment
     */
    public double processPayment(double amountPaid, LocalDate currentDate) {
        double total = calculateTotalPrice(0, currentDate); // 0 days as base fee already included
        if (amountPaid < total) return -1;
        return Math.round((amountPaid - total) * 100.0) / 100.0;
    }
    
    // Getters and setters
    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }
    public double getTotalPrice() { return totalPrice; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}