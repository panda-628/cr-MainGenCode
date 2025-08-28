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
     * Add a video rental for the customer after validating constraints.
     * 
     * @param tape The tape to be rented
     * @param currentDate The current date for validation
     * @return true if rental is added successfully, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, LocalDate currentDate) {
        // Check if customer has < 20 unreturned rentals
        if (getUnreturnedTapes().size() >= 20) {
            return false;
        }

        // Check if customer has any past-due amount
        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }

        // Check if the tape is available
        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        VideoRental rental = new VideoRental();
        rental.setTape(tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Retrieve all unreturned tapes for the customer.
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
     * Calculate the total past-due amount for all rentals of the customer.
     * 
     * @param currentDate The current date for calculations
     * @return Total past-due amount rounded to two decimal places
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double total = rentals.stream()
                             .mapToDouble(rental -> rental.calculateOverdueAmount(currentDate))
                             .sum();
        return Math.round(total * 100.0) / 100.0;
    }
}

 class Tape {
    private String id;
    private String videoInformation;
    private List<VideoRental> rentals = new ArrayList<>();

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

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

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Check if the tape is available for rent on a given date.
     * 
     * @param currentDate The date to check availability
     * @return true if available, false otherwise
     */
    public boolean isAvailable(LocalDate currentDate) {
        return rentals.stream()
                      .noneMatch(rental -> rental.getReturnDate() == null);
    }
}

 class VideoRental {
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Tape tape;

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

    public Tape getTape() {
        return tape;
    }

    /**
     * Set the tape for this rental and update bidirectional relationships.
     * 
     * @param tape The tape to associate with this rental
     */
    public void setTape(Tape tape) {
        if (this.tape != null) {
            this.tape.getRentals().remove(this);
        }
        this.tape = tape;
        if (tape != null && !tape.getRentals().contains(this)) {
            tape.getRentals().add(this);
        }
    }

    /**
     * Calculate the overdue amount for this rental.
     * 
     * @param currentDate The current date for calculations
     * @return Overdue amount rounded to two decimal places
     */
    public double calculateOverdueAmount(LocalDate currentDate) {
        if (returnDate == null) {
            if (dueDate != null && currentDate.isAfter(dueDate)) {
                long days = ChronoUnit.DAYS.between(dueDate, currentDate);
                return Math.round(days * 0.5 * 100.0) / 100.0;
            }
            return 0.0;
        }

        if (returnDate.isAfter(dueDate)) {
            long days = ChronoUnit.DAYS.between(dueDate, returnDate);
            return Math.round(days * 0.5 * 100.0) / 100.0;
        }

        return 0.0;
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
     * Calculate the total price for the rental transaction.
     * 
     * @param rentalDays Number of days for the rental period
     * @param currentDate Current date for overdue calculations
     * @return Total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        // Set due dates for rentals
        LocalDate dueDate = rentalDate.plusDays(rentalDays);
        for (VideoRental rental : rentals) {
            rental.setDueDate(dueDate);
        }

        // Calculate base fee
        double baseFee = rentals.size() * rentalDays * 1.0;

        // Add overdue fees from customer's existing rentals
        double overdueFees = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseFee + overdueFees;
        return Math.round(total * 100.0) / 100.0;
    }
}