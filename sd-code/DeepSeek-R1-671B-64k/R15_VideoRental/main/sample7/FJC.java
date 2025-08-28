import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the video rental system.
 */
 class Customer {
    private String accountNumber;
    private String idCardBarcode;
    private List<Rental> rentals = new ArrayList<>();

    // Getters and Setters
public Customer() {
    }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getIdCardBarcode() { return idCardBarcode; }
    public void setIdCardBarcode(String idCardBarcode) { this.idCardBarcode = idCardBarcode; }
    public List<Rental> getRentals() { return rentals; }
    public void setRentals(List<Rental> rentals) { this.rentals = rentals; }

    /**
     * Add a rental to the customer's history. Maintains bidirectional relationship.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        if (rental != null) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Remove a rental from the customer's history. Maintains bidirectional relationship.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        if (rental != null) {
            rentals.remove(rental);
            if (rental.getCustomer() == this) {
                rental.setCustomer(null);
            }
        }
    }

    /**
     * Retrieve all outstanding rental items (unreturned tapes) for the customer.
     * @return List of outstanding RentalItem objects.
     */
    public List<RentalItem> getOutstandingRentalItems() {
        List<RentalItem> outstanding = new ArrayList<>();
        for (Rental rental : rentals) {
            for (RentalItem item : rental.getRentalItems()) {
                if (item.getReturnDate() == null) {
                    outstanding.add(item);
                }
            }
        }
        return outstanding;
    }

    /**
     * Calculate total overdue fees for the customer's outstanding rentals.
     * @param currentDate The current date in "yyyy-MM-dd" format.
     * @return Total overdue fees rounded to two decimal places.
     */
    public double calculateTotalOverdueFees(String currentDate) {
        double total = 0.0;
        for (RentalItem item : getOutstandingRentalItems()) {
            total += item.calculateOverdueFee(currentDate);
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Process a new video rental for the customer after validation.
     * Checks: 
     *   - Outstanding tapes + new tapes ≤ 20.
     *   - No past-due amount.
     *   - All videos are available.
     * @param videos List of videos to rent.
     * @param rentalDate Rental date in "yyyy-MM-dd" format.
     * @param rentalDays Rental duration in days.
     * @return true if rental succeeds; false otherwise.
     */
    public boolean rentVideos(List<Video> videos, String rentalDate, int rentalDays) {
        // Check outstanding tapes limit
        int outstandingCount = getOutstandingRentalItems().size();
        if (outstandingCount + videos.size() > 20) {
            return false;
        }

        // Check for past-due amount
        if (calculateTotalOverdueFees(rentalDate) > 0) {
            return false;
        }

        // Check video availability
        for (Video video : videos) {
            if (!video.isAvailable()) {
                return false;
            }
        }

        // Create rental
        Rental rental = new Rental();
        rental.setRentalDate(rentalDate);
        rental.setRentalDays(rentalDays);
        addRental(rental);

        // Add rental items
        for (Video video : videos) {
            RentalItem item = new RentalItem();
            item.setVideo(video);
            item.setDueDate(calculateDueDate(rentalDate, rentalDays));
            rental.addRentalItem(item);
        }
        return true;
    }

    /**
     * Calculate the total price for a new rental transaction.
     * Includes: 
     *   - Base fee (number of tapes × rental days × $1/day).
     *   - Total overdue fees for outstanding rentals.
     * @param videos List of videos to rent.
     * @param rentalDays Rental duration in days.
     * @param currentDate Current date in "yyyy-MM-dd" format.
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPriceForNewRental(List<Video> videos, int rentalDays, String currentDate) {
        double baseFee = videos.size() * rentalDays * 1.0;
        double overdueFees = calculateTotalOverdueFees(currentDate);
        return Math.round((baseFee + overdueFees) * 100) / 100.0;
    }

    /**
     * List barcode IDs of unreturned tapes for the customer.
     * @return List of barcode IDs; empty if none.
     */
    public List<String> listUnreturnedTapes() {
        List<String> tapeIds = new ArrayList<>();
        for (RentalItem item : getOutstandingRentalItems()) {
            tapeIds.add(item.getVideo().getBarcodeId());
        }
        return tapeIds;
    }

    // Helper: Calculate due date from rental date + rental days
    private String calculateDueDate(String rentalDate, int rentalDays) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.parse(rentalDate, formatter);
        return date.plusDays(rentalDays).format(formatter);
    }
}

/**
 * Represents a video tape in the inventory.
 */
 class Video {
    private String barcodeId;
    private String title;
    private RentalItem currentRentalItem; // Active rental

    // Getters and Setters
public Video() {
    }
    public String getBarcodeId() { return barcodeId; }
    public void setBarcodeId(String barcodeId) { this.barcodeId = barcodeId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public RentalItem getCurrentRentalItem() { return currentRentalItem; }
    public void setCurrentRentalItem(RentalItem currentRentalItem) { 
        this.currentRentalItem = currentRentalItem; 
    }

    /**
     * Check if the video is available for rental.
     * @return true if available; false if currently rented.
     */
    public boolean isAvailable() {
        return currentRentalItem == null;
    }
}

/**
 * Represents a rental transaction for a customer.
 */
 class Rental {
    private String rentalId;
    private Customer customer;
    private String rentalDate;
    private int rentalDays;
    private List<RentalItem> rentalItems = new ArrayList<>();

    // Getters and Setters
public Rental() {
    }
    public String getRentalId() { return rentalId; }
    public void setRentalId(String rentalId) { this.rentalId = rentalId; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public String getRentalDate() { return rentalDate; }
    public void setRentalDate(String rentalDate) { this.rentalDate = rentalDate; }
    public int getRentalDays() { return rentalDays; }
    public void setRentalDays(int rentalDays) { this.rentalDays = rentalDays; }
    public List<RentalItem> getRentalItems() { return rentalItems; }
    public void setRentalItems(List<RentalItem> rentalItems) { this.rentalItems = rentalItems; }

    /**
     * Add a rental item to the transaction. Maintains bidirectional relationships.
     * @param item The rental item to add.
     */
    public void addRentalItem(RentalItem item) {
        if (item != null) {
            rentalItems.add(item);
            item.setRental(this);
        }
    }

    /**
     * Remove a rental item from the transaction. Maintains bidirectional relationships.
     * @param item The rental item to remove.
     */
    public void removeRentalItem(RentalItem item) {
        if (item != null) {
            rentalItems.remove(item);
            if (item.getRental() == this) {
                item.setRental(null);
            }
        }
    }
}

/**
 * Represents an individual video tape within a rental transaction.
 */
 class RentalItem {
    private Rental rental;
    private Video video;
    private String dueDate;
    private String returnDate;

    // Getters and Setters
public RentalItem() {
    }
    public Rental getRental() { return rental; }
    public void setRental(Rental rental) { 
        if (this.rental != rental) {
            Rental oldRental = this.rental;
            this.rental = rental;
            if (oldRental != null) {
                oldRental.removeRentalItem(this);
            }
            if (rental != null) {
                rental.addRentalItem(this);
            }
        }
    }
    public Video getVideo() { return video; }
    public void setVideo(Video video) { 
        if (this.video != video) {
            Video oldVideo = this.video;
            this.video = video;
            if (oldVideo != null) {
                oldVideo.setCurrentRentalItem(null);
            }
            if (video != null) {
                video.setCurrentRentalItem(this);
            }
        }
    }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { 
        this.returnDate = returnDate;
        if (returnDate != null && video != null) {
            video.setCurrentRentalItem(null); // Free video on return
        }
    }

    /**
     * Calculate the overdue fee for the rental item.
     * Fee logic:
     *   - Returned late: $0.50 × days overdue.
     *   - Not returned: $0.50 × days from due date to current date.
     *   - On-time: $0.
     * @param currentDate Current date in "yyyy-MM-dd" format.
     * @return Overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee(String currentDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate due = LocalDate.parse(dueDate, formatter);
        LocalDate now = LocalDate.parse(currentDate, formatter);
        LocalDate returnDay = (returnDate != null) ? 
            LocalDate.parse(returnDate, formatter) : null;

        long overdueDays = 0;
        if (returnDay != null) {
            // Returned: overdue if returnDay > due
            overdueDays = (returnDay.isAfter(due)) ? 
                due.datesUntil(returnDay).count() : 0;
        } else {
            // Not returned: overdue from due date to current date
            overdueDays = (now.isAfter(due)) ? 
                due.datesUntil(now).count() : 0;
        }
        double fee = overdueDays * 0.5;
        return Math.round(fee * 100) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:16:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
