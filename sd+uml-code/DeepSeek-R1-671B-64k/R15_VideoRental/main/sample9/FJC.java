import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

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
     * Add a video tape rental for this customer.
     * Verifies the customer has less than 20 active rentals, no past-due amount, and the tape is available.
     * 
     * @param tape The tape to be rented
     * @param currentDate The current date for validation
     * @return true if the rental is added successfully, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, LocalDate currentDate) {
        long activeRentalCount = rentals.stream()
                .filter(rental -> rental.getReturnDate() == null)
                .count();
        if (activeRentalCount >= 20) {
            return false;
        }

        if (calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }

        if (!tape.isAvailable(currentDate)) {
            return false;
        }

        VideoRental rental = new VideoRental();
        rental.setTape(tape);
        rentals.add(rental);
        tape.setActiveRental(rental);
        return true;
    }

    /**
     * Retrieve a list of unreturned tapes for this customer.
     * 
     * @return List of unreturned tapes
     */
    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturnedTapes = new ArrayList<>();
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getTape());
            }
        }
        return unreturnedTapes;
    }

    /**
     * Calculate the total past-due amount for all active rentals.
     * 
     * @param currentDate The current date to calculate overdue fees
     * @return Total past-due amount rounded to two decimal places
     */
    public double calculateTotalPastDueAmount(LocalDate currentDate) {
        double total = 0.0;
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                total += rental.calculateOverdueAmount(currentDate);
            }
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Return a tape by setting the return date and updating tape availability.
     * 
     * @param tapeId The ID of the tape to return
     * @param returnDate The return date
     * @return true if the tape was found and returned, false otherwise
     */
    public boolean returnTape(String tapeId, LocalDate returnDate) {
        for (VideoRental rental : rentals) {
            Tape tape = rental.getTape();
            if (tape != null && tape.getId().equals(tapeId) && rental.getReturnDate() == null) {
                rental.setReturnDate(returnDate);
                tape.setActiveRental(null);
                return true;
            }
        }
        return false;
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
     * Check if the tape is available for rental on the given date.
     * 
     * @param currentDate The date to check availability
     * @return true if the tape is available, false otherwise
     */
    public boolean isAvailable(LocalDate currentDate) {
        return activeRental == null;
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

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    /**
     * Calculate the overdue amount for this rental.
     * 
     * @param currentDate The current date for calculation
     * @return Overdue amount rounded to two decimal places
     */
    public double calculateOverdueAmount(LocalDate currentDate) {
        if (returnDate != null && returnDate.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, returnDate);
            return Math.round(daysOverdue * 0.5 * 100) / 100.0;
        } else if (returnDate == null && currentDate.isAfter(dueDate)) {
            long daysOverdue = ChronoUnit.DAYS.between(dueDate, currentDate);
            return Math.round(daysOverdue * 0.5 * 100) / 100.0;
        }
        return 0.0;
    }
}

 class RentalTransaction {
    private LocalDate rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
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
     * Calculate the total price for the rental transaction.
     * 
     * @param rentalDays Number of rental days
     * @param currentDate Current date for overdue calculation
     * @return Total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, LocalDate currentDate) {
        double baseFee = rentals.size() * rentalDays * 1.0;
        double totalOverdue = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseFee + totalOverdue;
        return Math.round(total * 100) / 100.0;
    }
}