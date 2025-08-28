import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class Customer {
    private String id;
    private List<VideoRental> rentals = new ArrayList<>();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }

    /**
     * Checks if a tape can be added to customer's active rentals.
     * Verifies: <20 active rentals, no past-due amounts, and tape availability.
     * 
     * @param tape The tape to be rented
     * @param currentDate The current date for availability and past-due checks
     * @return true if rental conditions are satisfied, false otherwise
     */
    public boolean canRentTape(Tape tape, LocalDate currentDate) {
        if (rentals.size() >= 20) return false;
        if (calculateTotalPastDueAmount(currentDate) > 0) return false;
        return tape.isAvailable(currentDate);
    }

    /**
     * Calculates total past-due amount for all active rentals.
     * 
     * @param currentDate The date to use for unreturned tapes
     * @return Total overdue fees rounded to two decimal places
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        return rentals.stream()
            .mapToDouble(rental -> rental.calculateOwnedPastDueAmount(currentDate))
            .sum();
    }

    /**
     * Retrieves all unreturned tapes rented by this customer.
     * 
     * @return List of unreturned tapes (empty list if none)
     */
    public List<Tape> getUnreturnedTapes() {
        return rentals.stream()
            .filter(rental -> rental.getReturnDate() == null)
            .map(VideoRental::getTape)
            .collect(Collectors.toList());
    }
}

 class Tape {
    private String id;
    private String videoInformation;
    private VideoRental currentRental; // Tracks active rental

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getVideoInformation() { return videoInformation; }
    public void setVideoInformation(String videoInformation) { this.videoInformation = videoInformation; }
    public VideoRental getCurrentRental() { return currentRental; }
    public void setCurrentRental(VideoRental currentRental) { this.currentRental = currentRental; }

    /**
     * Checks tape availability for a given date.
     * Tape is unavailable if part of any active rental (return date null).
     * 
     * @param currentDate The date to check availability for (unused in current logic)
     * @return true if tape is available, false otherwise
     */
    public boolean isAvailable(LocalDate currentDate) {
        return currentRental == null;
    }
}

 class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double ownedPastDueAmount;
    private Tape tape;
    private RentalTransaction rentalTransaction;

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public double getOwnedPastDueAmount() { return ownedPastDueAmount; }
    public void setOwnedPastDueAmount(double ownedPastDueAmount) { this.ownedPastDueAmount = ownedPastDueAmount; }
    public Tape getTape() { return tape; }
    public void setTape(Tape tape) { this.tape = tape; }
    public RentalTransaction getRentalTransaction() { return rentalTransaction; }
    public void setRentalTransaction(RentalTransaction rentalTransaction) { this.rentalTransaction = rentalTransaction; }

    /**
     * Calculates overdue fees for this rental.
     * If returnDate ≤ dueDate: $0.00
     * If returnDate > dueDate: $0.50 per overdue day
     * For unreturned tapes (returnDate null): uses currentDate
     * 
     * @param currentDate Date to use for unreturned tapes
     * @return Overdue fee rounded to two decimal places
     */
    public double calculateOwnedPastDueAmount(LocalDate currentDate) {
        LocalDate endDate = (returnDate != null) ? returnDate : currentDate;
        if (endDate.isBefore(dueDate) || endDate.isEqual(dueDate)) {
            return 0.00;
        }
        
        long overdueDays = ChronoUnit.DAYS.between(dueDate, endDate);
        double fee = overdueDays * 0.5;
        return Math.round(fee * 100.0) / 100.0;
    }
}

 class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public List<VideoRental> getRentals() { return rentals; }
    public void setRentals(List<VideoRental> rentals) { this.rentals = rentals; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    /**
     * Processes a tape rental if valid.
     * Creates rental record and updates tape state.
     * 
     * @param tape Tape to be rented
     * @param rentalDays Duration of rental in days
     * @return true if rental processed successfully, false otherwise
     */
    public boolean addTapeToTransaction(Tape tape, int rentalDays) {
        if (!customer.canRentTape(tape, rentalDate)) {
            return false;
        }
        
        VideoRental rental = new VideoRental();
        rental.setDueDate(rentalDate.plusDays(rentalDays));
        rental.setTape(tape);
        rental.setRentalTransaction(this);
        
        tape.setCurrentRental(rental);
        rentals.add(rental);
        customer.getRentals().add(rental);
        
        return true;
    }

    /**
     * Calculates total price for rental transaction.
     * Includes base fee ($1/day) and any past-due amounts.
     * 
     * @param rentalDays Rental duration for base fee
     * @param currentDate Date for overdue calculations
     * @return Total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseFee = rentalDays * 1.0;
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseFee + overdueFees;
        return Math.round(total * 100.0) / 100.0;
    }
}