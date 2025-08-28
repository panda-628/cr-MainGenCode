import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void addVideoTapeRental(Tape tape, Date currentDate) {
        if (this.getNumberOfActiveRentals() >= 20 || this.calculateTotalPastDueAmount() > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental rental = new VideoRental(tape.getVideoInformation(), currentDate, currentDate, tape);
        rental.setTape(tape);
        this.rentals.add(rental);
        return true;
    }

    public List<Tape> getUnreturnedTapes() {
        return this.rentals.stream()
                .filter(rental -> rental.getReturnDate() == null)
                .map(rental -> rental.getTape())
                .collect(Collectors.toList());
    }

    public double calculateTotalPastDueAmount(Date currentDate) {
        double total = 0;
        for (VideoRental rental : this.rentals) {
            total += rental.getOwnedPastDueAmount();
        }
        return total;
    }

    private int getNumberOfActiveRentals() {
        return this.rentals.size();
    }
}

 class Tape {
    private String id;
    private String videoInformation;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
    }

    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : getVideoRentals(currentDate)) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    public void markAsAvailable() {
        // Implementation for marking a tape as available
    }
}

 class VideoRental {
    private String tapeId;
    private String dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;

    public VideoRental(String tapeId, String dueDate, Date returnDate, Tape tape) {
        this.tapeId = tapeId;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.tape = tape;
        this.ownedPastDueAmount = 0;
    }

    public String getTapeId() {
        return tapeId;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getReturnDate() {
        return returnDate.toString();
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    public void calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            Date now = currentDate;
            long diff = now.getTime() - dueDate.getTime();
            double days = diff / (24 * 60 * 60 * 1000);
            ownedPastDueAmount = (days > 0) ? days * 0.5 : 0;
        } else {
            Date returned = returnDate;
            long diff = returned.getTime() - dueDate.getTime();
            double days = diff / (24 * 60 * 60 * 1000);
            ownedPastDueAmount = (days > 0) ? days * 0.5 : 0;
        }
    }
}

 class RentalTransaction {
    private Customer customer;
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;

    public RentalTransaction(Customer customer, Date rentalDate, double totalPrice, List<VideoRental> rentals) {
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.totalPrice = totalPrice;
        this.rentals = rentals;
    }

    public String getCustomerId() {
        return customer.getId();
    }

    public String getRentalDate() {
        return rentalDate.toString();
    }

    public String getTotalPrice() {
        return String.format("$%.2f", totalPrice);
    }

    public String getCustomer() {
        return customer.toString();
    }

    public void calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double total = baseRentalFee;
        for (VideoRental rental : this.rentals) {
            total += rental.getOwnedPastDueAmount();
        }
        String formattedTotal = String.format("$%.2f", Math.round(total * 100) / 100);
        this.totalPrice = Double.parseDouble(formattedTotal);
    }
}

// Helper methods
private static List<VideoRental> getVideoRentals(Customer customer, Date currentDate) {
    List<VideoRental> list = new ArrayList<>();
    for (VideoRental rental : customer.getRentals()) {
        if (rental.getTape().isAvailable(currentDate)) {
            list.add(rental);
        }
    }
    return list;
}

private static int getNumberOfVideoRentals(Customer customer) {
    return customer.getRentals().size();
}

// Example of Javadoc comments
/**
 * Adds a new video tape rental for a customer.
 * @param customer - The customer to add the rental to
 * @param currentDate - The current date to record the rental
 * @return true if added successfully, false otherwise
 */
public boolean addVideoTapeRental(Tape tape, Date currentDate) {
    // Implementation
}

/**
 * Calculates the total past due amount for all active video rentals.
 * @param currentDate - The current date to calculate due dates
 * @return The total past due amount
 */
public double calculateTotalPastDueAmount(Date currentDate) {
    // Implementation
}