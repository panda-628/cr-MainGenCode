import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Customer {
    private String id;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a new video tape rental to the customer's list of rentals.
     * @param tape The tape to be rented.
     * @param currentDate The current date when the rental is being processed.
     * @return true if the rental is added successfully, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20 || calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental newRental = new VideoRental(tape, currentDate);
        rentals.add(newRental);
        tape.addRental(newRental);
        return true;
    }

    /**
     * Retrieves a list of all unreturned tapes for the customer.
     * @return A list of unreturned tapes.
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
     * Calculates the total past-due amount for all active rentals.
     * @param currentDate The current date to calculate past-due amounts.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDueAmount = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDueAmount += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDueAmount * 100.0) / 100.0;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }
}

class Tape {
    private String id;
    private String videoInformation;
    private List<VideoRental> rentals;

    public Tape(String id, String videoInformation) {
        this.id = id;
        this.videoInformation = videoInformation;
        this.rentals = new ArrayList<>();
    }

    /**
     * Checks if the tape is available for rental based on the current date.
     * @param currentDate The current date to check availability.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null && rental.getDueDate().after(currentDate)) {
                return false;
            }
        }
        return true;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getVideoInformation() {
        return videoInformation;
    }

    public List<VideoRental> getRentals() {
        return rentals;
    }

    public void setRentals(List<VideoRental> rentals) {
        this.rentals = rentals;
    }

    public void addRental(VideoRental rental) {
        rentals.add(rental);
    }
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, Date currentDate) {
        this.tape = tape;
        this.dueDate = addDays(currentDate, 7); // Assuming a 7-day rental period
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the past-due amount for the rental.
     * @param currentDate The current date to calculate the past-due amount.
     * @return The past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            returnDate = currentDate;
        }
        if (returnDate == null || returnDate.compareTo(dueDate) <= 0) {
            return 0.0;
        }
        long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        double overdueFee = overdueDays * 0.5;
        return Math.round(overdueFee * 100.0) / 100.0;
    }

    // Getters and Setters
    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public Tape getTape() {
        return tape;
    }

    public void setTape(Tape tape) {
        this.tape = tape;
    }

    private Date addDays(Date date, int days) {
        long time = date.getTime();
        long addedTime = time + (days * 24 * 60 * 60 * 1000);
        return new Date(addedTime);
    }
}

class RentalTransaction {
    private Date rentalDate;
    private double totalPrice;
    private List<VideoRental> rentals;
    private Customer customer;

    public RentalTransaction(Date rentalDate, Customer customer) {
        this.rentalDate = rentalDate;
        this.customer = customer;
        this.rentals = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    /**
     * Calculates the total price for the rental transaction.
     * @param rentalDays The number of days the tapes are rented.
     * @param currentDate The current date to calculate past-due amounts.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDueAmount = customer.calculateTotalPastDueAmount(currentDate);
        double totalPrice = baseRentalFee + totalPastDueAmount;
        this.totalPrice = Math.round(totalPrice * 100.0) / 100.0;
        return this.totalPrice;
    }

    // Getters and Setters
    public Date getRentalDate() {
        return rentalDate;
    }

    public double getTotalPrice() {
        return totalPrice;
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
}

// Helper class for date parsing
class DateHelper {
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public static Date parseDate(String dateStr) throws ParseException {
        return dateFormat.parse(dateStr);
    }

    public static String formatDate(Date date) {
        return dateFormat.format(date);
    }
}

// Example usage
 class Main {
    public static void main(String[] args) {
        try {
            Customer customer = new Customer("12345");
            Tape tape1 = new Tape("T001", "Video 1");
            Tape tape2 = new Tape("T002", "Video 2");

            Date currentDate = DateHelper.parseDate("2023-10-01");
            Date pastDate = DateHelper.parseDate("2023-09-25");

            // Add rentals
            boolean added1 = customer.addVedioTapeRental(tape1, currentDate);
            boolean added2 = customer.addVedioTapeRental(tape2, pastDate);

            // Mark return date
            tape1.getRentals().get(0).setReturnDate(DateHelper.parseDate("2023-10-08"));
            tape2.getRentals().get(0).setReturnDate(DateHelper.parseDate("2023-10-02"));

            // Calculate total past-due amount
            double totalPastDue = customer.calculateTotalPastDueAmount(currentDate);
            System.out.println("Total Past-Due Amount: " + totalPastDue);

            // Create rental transaction
            RentalTransaction transaction = new RentalTransaction(currentDate, customer);
            double totalCost = transaction.calculateTotalPrice(7, currentDate);
            System.out.println("Total Cost: " + totalCost);

            // List unreturned tapes
            List<Tape> unreturnedTapes = customer.getUnreturnedTapes();
            System.out.println("Unreturned Tapes: " + unreturnedTapes.stream().map(Tape::getId).toList());
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}