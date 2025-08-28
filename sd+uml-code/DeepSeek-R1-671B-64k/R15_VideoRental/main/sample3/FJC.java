import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Add a video tape rental for the customer after validating constraints.
     * Validates customer has less than 20 rentals, no past-due amounts, and tape availability.
     * Maintains bidirectional relationships between Customer, VideoRental, and Tape.
     * 
     * @param tape The tape to be rented
     * @param currentDate The current date for validation
     * @param rentalDays Number of days for the rental period
     * @return true if rental is successfully added, false otherwise
     */
    public boolean addVedioTapeRental(Tape tape, LocalDate currentDate, int rentalDays) {
        if (rentals.size() >= 20) {
            return false;
        }
        
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        
        VideoRental rental = new VideoRental();
        rental.setCustomer(this);
        rental.setTape(tape);
        rental.setRentalDate(currentDate);
        rental.setDueDate(currentDate.plusDays(rentalDays));
        
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieve unreturned tapes rented by this customer.
     * Filters rentals where return date is null.
     * 
     * @return List of unreturned tapes
     */
    public List<Tape> getUnreturnedTapes() {
        return rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .map(VideoRental::getTape)
            .collect(Collectors.toList());
    }

    /**
     * Calculate total past-due amount for all customer rentals.
     * Sums owned past-due amounts for each rental using current date.
     * 
     * @param currentDate Date to calculate overdue fees against
     * @return Total past-due amount rounded to two decimals
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        return rentals.stream()
            .mapToDouble(rental -> rental.calculateOwnedPastDueAmount(currentDate))
            .sum();
    }
}

class Tape {
    private String id;
    private String videoInformation;
    private VideoRental activeRental;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public void setVideoInformation(String videoInformation) {
        this.videoInformation = videoInformation;
    }

    public VideoRental getActiveRental() {
        return activeRental;
    }

    public void setActiveRental(VideoRental activeRental) {
        this.activeRental = activeRental;
    }

    /**
     * Check tape availability for a given date.
     * Tape is unavailable if it has an active rental without a return date.
     * 
     * @param currentDate Date to check availability against
     * @return true if tape is available, false otherwise
     */
    public boolean isAvailable(LocalDate currentDate) {
        return activeRental == null;
    }
}

class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private Customer customer;

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    /**
     * Set return date and clear active rental status.
     * Updates tape's activeRental to null when set.
     * 
     * @param returnDate Date the tape was returned
     */
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
        if (tape != null) {
            tape.setActiveRental(null);
        }
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public void setOwnedPastDueAmount(double ownedPastDueAmount) {
        this.ownedPastDueAmount = ownedPastDueAmount;
    }

    public Tape getTape() {
        return tape;
    }

    /**
     * Set tape and maintain bidirectional relationship.
     * Updates tape's active rental and clears previous tape's rental.
     * 
     * @param tape Tape associated with this rental
     */
    public void setTape(Tape tape) {
        if (this.tape != null) {
            this.tape.setActiveRental(null);
        }
        this.tape = tape;
        if (tape != null) {
            tape.setActiveRental(this);
        }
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

    private LocalDate rentalDate;

    /**
     * Calculate past-due amount for this rental.
     * Uses current date for unreturned tapes. Fee is $0.50 per overdue day.
     * 
     * @param currentDate Date to calculate overdue against
     * @return Overdue amount rounded to two decimals
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        if (returnDate != null && returnDate.isBefore(dueDate)) {
            ownedPastDueAmount = 0.0;
            return 0.0;
        }
        
        LocalDate endDate = (returnDate != null) ? returnDate : currentDate;
        if (endDate.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, endDate);
            double fee = daysOverdue * 0.5;
            ownedPastDueAmount = Math.round(fee * 100.0) / 100.0;
            return ownedPastDueAmount;
        }
        
        ownedPastDueAmount = 0.0;
        return 0.0;
    }
}

class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Calculate total price for this rental transaction.
     * Includes base fee ($1/day per rental) + customer's total past-due amount.
     * 
     * @param rentalDays Number of days for rental period
     * @param currentDate Date to calculate fees against
     * @return Total price rounded to two decimals
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseFee = rentals.size() * rentalDays * 1.0;
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseFee + overdueFees;
        totalPrice = Math.round(total * 100.0) / 100.0;
        return totalPrice;
    }
}