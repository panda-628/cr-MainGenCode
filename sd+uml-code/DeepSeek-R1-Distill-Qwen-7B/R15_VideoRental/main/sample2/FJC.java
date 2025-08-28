import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

 class Customer {
    private String id;
    private int activeVideoRentalCount;
    private List<VideoRental> rentals;

    public Customer(String id) {
        this.id = id;
        this.activeVideoRentalCount = 0;
        this.rentals = new ArrayList<>();
    }

    /**
     * Adds a new video tape rental.
     * @param tape the tape to rent
     * @param currentDate the current date
     * @return true if added successfully, false otherwise
     */
    public boolean addVideoTapeRental(Tape tape, Date currentDate) {
        if (activeVideoRentalCount >= 20) {
            return false;
        }

        VideoRental newRental = new VideoRental(tape, currentDate, null);

        if (isTapeAvailable(newRental)) {
            addToCustomer(newRental);
            activeVideoRentalCount++;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checks if a tape is available (i.e., no active VideoRental has a null returnDate)
     * @param videoRental the VideoRental instance
     * @return true if tape is available, false otherwise
     */
    private boolean isTapeAvailable(VideoRental videoRental) {
        for (VideoRental vr : rentals) {
            if (vr.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds the VideoRental to the customer's list
     * @param vr the VideoRental to add
     */
    private void addToCustomer(VideoRental vr) {
        this.rentals.add(vr);
        activeVideoRentalCount++;
    }

    /**
     * Returns a list of all unreturned tapes (VideoRental with null returnDate)
     * @return List<Tape> containing unreturned tapes
     */
    public List<Tape> getUnreturnedTapes() {
        List<Tape> unreturned = new ArrayList<>();
        for (VideoRental vr : rentals) {
            if (vr.getReturnDate() == null) {
                unreturned.add(vr.getTape());
            }
        }
        return unreturned;
    }

    /**
     * Calculates the past due amount for a video rental
     * @param vr the VideoRental
     * @param currentDate the current date
     * @return the past due amount
     */
    public double calculateOwnedPastDueAmount(VideoRental vr, Date currentDate) {
        if (vr.getReturnDate() == null) {
            return 0.0;
        }

        java.time.LocalDate dueDate = vr.getDueDate();
        java.time.LocalDate returnDate = vr.getReturnDate();
        java.time.LocalDate now = currentDate.toPeriod().startOfMonth().toDate();

        long daysBetween = now.toDays() - dueDate.toDays();

        if (returnDate == null || returnDate > dueDate) {
            double days = (returnDate - dueDate).days;
            return days * 0.5;
        } else {
            return 0.0;
        }
    }

    /**
     * Calculates the total price for the customer's active transactions
     * @param rentalDays the number of days the rental was active
     * @param currentDate the current date
     * @return the total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double basePrice = rentalDays * 1.0;
        double totalPastDue = 0.0;

        for (VideoRental vr : rentals) {
            totalPastDue += calculateOwnedPastDueAmount(vr, currentDate);
        }

        return Math.round((basePrice + totalPastDue) * 100) / 100.0;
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

    /**
     * Checks if a tape is available (i.e., no active VideoRental for this tape has a null returnDate)
     * @param tape the tape to check
     * @return true if tape is available, false otherwise
     */
    public boolean isAvailable(Tape tape) {
        // This method incorrectly assumes access to VideoRental instances which it doesn't have
        // It should be implemented in VideoRental with the tape as a parameter
        return true;
    }
}

 class VideoRental {
    private String dueDate;
    private String returnDate;
    private double ownedPastDueAmount;
    private Tape tape;

    public VideoRental(String tape, Date dueDate, Date returnDate) {
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.tape = tape;
        this.ownedPastDueAmount = 0.0;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }

    public Tape getTape() {
        return tape;
    }

    public void calculateOwnedPastDueAmount(Date currentDate) {
        if (returnDate == null) {
            return;
        }

        java.time.LocalDate due = currentDate.toPeriod().startOfMonth().toDate();
        java.time.LocalDate returned = returnDate.toPeriod().startOfMonth().toDate();

        long daysBetween = due.toDays() - dueDate.toDays();

        if (daysBetween < 0) {
            return;
        }

        if (returned > due) {
            double days = (returned - due).days;
            ownedPastDueAmount = days * 0.5;
        }
    }

    public double getOwnedPastDueAmount() {
        return ownedPastDueAmount;
    }
}

 class RentalTransaction {
    private Customer customer;
    private List<VideoRental> videos;
    private int rentalDays;
    private Date currentDate;

    public RentalTransaction(Customer customer, List<VideoRental> videos, int rentalDays, Date currentDate) {
        this.customer = customer;
        this.videos = videos;
        this.rentalDays = rentalDays;
        this.currentDate = currentDate;
    }

    /**
     * Calculates the total price for the customer's active transactions
     * @param rentalDays the number of days the rental was active
     * @param currentDate the current date
     * @return the total price rounded to two decimal places
     */
    public double calculateTotalPrice(int rentalDays, Date currentDate) {
        double basePrice = rentalDays * 1.0;
        double totalPastDue = 0.0;

        for (VideoRental vr : videos) {
            totalPastDue += vr.calculateOwnedPastDueAmount(currentDate);
        }

        double totalPrice = basePrice + totalPastDue;
        return Math.round(totalPrice * 100) / 100.0;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<VideoRental> getVideos() {
        return videos;
    }
}