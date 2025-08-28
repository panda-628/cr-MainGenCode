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
     * Adds a new video rental to the customer's account.
     * @param tape The tape to be rented.
     * @param currentDate The current date.
     * @return true if the rental is processed, false otherwise.
     */
    public boolean addVedioTapeRental(Tape tape, Date currentDate) {
        if (rentals.size() >= 20 || calculateTotalPastDueAmount(currentDate) > 0) {
            return false;
        }
        if (!tape.isAvailable(currentDate)) {
            return false;
        }
        VideoRental rental = new VideoRental(tape, currentDate);
        rentals.add(rental);
        tape.addRental(rental);
        return true;
    }

    /**
     * Retrieves a list of all unreturned tapes.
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
     * @param currentDate The current date.
     * @return The total past-due amount rounded to two decimal places.
     */
    public double calculateTotalPastDueAmount(Date currentDate) {
        double totalPastDue = 0.0;
        for (VideoRental rental : rentals) {
            totalPastDue += rental.calculateOwnedPastDueAmount(currentDate);
        }
        return Math.round(totalPastDue * 100.0) / 100.0;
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
     * @param currentDate The current date.
     * @return true if the tape is available, false otherwise.
     */
    public boolean isAvailable(Date currentDate) {
        for (VideoRental rental : rentals) {
            if (rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a rental to the tape's list of rentals.
     * @param rental The rental to be added.
     */
    public void addRental(VideoRental rental) {
        rentals.add(rental);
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
}

class VideoRental {
    private Date dueDate;
    private Date returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(Tape tape, Date dueDate) {
        this.tape = tape;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.ownedPastDueAmount = 0.0;
    }

    /**
     * Calculates the past-due amount for the rental based on the current date.
     * @param currentDate The current date.
     * @return The past-due amount rounded to two decimal places.
     */
    public double calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            returnDate = currentDate;
        }
        if (returnDate.compareTo(dueDate) <= 0) {
            return 0.0;
        }
        long overdueDays = (returnDate.getTime() - dueDate.getTime()) / (1000 * 60 * 60 * 24);
        return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
    }

    // Getters and Setters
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

    public void setTape(Tape tape) {
        this.tape = tape;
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
     * @param currentDate The current date.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double baseRentalFee = rentalDays * 1.0;
        double totalPastDue = customer.calculateTotalPastDueAmount(currentDate);
        double total = baseRentalFee + totalPastDue;
        return Math.round(total * 100.0) / 100.0;
    }

    // Getters and Setters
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
}

// Helper class to parse dates
class DateHelper {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static Date parseDate(String dateStr) throws ParseException {
        return DATE_FORMAT.parse(dateStr);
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
            Date dueDate = DateHelper.parseDate("2023-10-05");

            VideoRental rental1 = new VideoRental(tape1, dueDate);
            VideoRental rental2 = new VideoRental(tape2, dueDate);

            customer.addVedioTapeRental(tape1, currentDate);
            customer.addVedioTapeRental(tape2, currentDate);

            RentalTransaction transaction = new RentalTransaction(currentDate, customer);
            double totalPrice = transaction.calculateTotalPrice(5, currentDate);
            System.out.println("Total Price: " + totalPrice);

            List<Tape> unreturnedTapes = customer.getUnreturnedTapes();
            for (Tape tape : unreturnedTapes) {
                System.out.println("Unreturned Tape ID: " + tape.getId());
            }

            double totalPastDue = customer.calculateTotalPastDueAmount(currentDate);
            System.out.println("Total Past Due Amount: " + totalPastDue);

            rental1.setReturnDate(DateHelper.parseDate("2023-10-06"));
            rental2.setReturnDate(DateHelper.parseDate("2023-10-07"));

            totalPastDue = customer.calculateTotalPastDueAmount(currentDate);
            System.out.println("Total Past Due Amount after return: " + totalPastDue);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}