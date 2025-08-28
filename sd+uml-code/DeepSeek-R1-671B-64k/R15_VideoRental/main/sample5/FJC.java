import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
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
     * Add a video tape rental for this customer after validating:
     * - Customer has < 20 unreturned rentals
     * - Customer has no past-due amounts
     * - Tape is currently available
     * Creates rental with dueDate = currentDate + 7 days
     * 
     * @param tape Tape to be rented
     * @param currentDate Rental date
     * @return true if rental added successfully, false if checks fail
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (getUnreturnedTapes().size() >= 20) {
            return false;
        }
        
        if (calculateTotalPastDueAmount(currentDate) > 0.0) {
            return false;
        }
        
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        
        long dueTime = currentDate.getTime() + TimeUnit.DAYS.toMillis(7);
        Date dueDate = new Date(dueTime);
        VideoRental rental = new VideoRental(currentDate, dueDate, tape);
        rentals.add(rental);
        return true;
    }

    /**
     * Get all tapes currently rented but not returned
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
     * Calculate total past-due fees for all customer rentals
     * 
     * @param currentDate Date to use for active rentals
     * @return Total past-due amount rounded to two decimals
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = rentals.stream()
            .mapToDouble(rental -> rental.calculateOwnedPastDueAmount(currentDate))
            .sum();
        return Math.round(total * 100) / 100.0;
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
     * Check if tape is available for rental on given date
     * 
     * @param currentDate Date to check availability
     * @return true if no active rentals (returnDate null), false otherwise
     */
    public boolean isAvailable(Date currentDate) {
        return !rentals.stream()
            .anyMatch(rental -> rental.getReturnDate() == null);
    }
}

class VideoRental {
    private Date rentalDate;
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Date rentalDate, Date dueDate, Tape tape) {
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        setTape(tape);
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

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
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
     * Set associated tape and manage bidirectional relationship
     * 
     * @param tape Tape to associate with this rental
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
     * Calculate past-due fee for this rental:
     * - 0 if returned on time or not overdue
     * - $0.50 per day for each overdue day
     * Updates and returns ownedPastDueAmount
     * 
     * @param currentDate Date to use for active rentals
     * @return Past-due fee rounded to two decimals
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        double fee = 0.0;
        if (returnDate != null) {
            if (returnDate.after(dueDate)) {
                long diff = returnDate.getTime() - dueDate.getTime();
                long days = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                fee = days * 0.5;
            }
        } else if (currentDate.after(dueDate)) {
            long diff = currentDate.getTime() - dueDate.getTime();
            long days = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
            fee = days * 0.5;
        }
        
        fee = Math.round(fee * 100) / 100.0;
        this.ownedPastDueAmount = fee;
        return fee;
    }
}

class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals = new ArrayList<>();
    private Customer customer;

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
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
     * Calculate total price for rental transaction:
     * Base fee = rentalDays * $1 * number of tapes
     * + Total past-due fees for customer
     * 
     * @param rentalDays Rental duration in days
     * @param currentDate Date for past-due calculation
     * @return Total price rounded to two decimals
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseFee = rentalDays * 1.0 * rentals.size();
        double pastDue = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseFee + pastDue;
        return Math.round(total * 100) / 100.0;
    }
}