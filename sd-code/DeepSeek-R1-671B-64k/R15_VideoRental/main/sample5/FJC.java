import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Represents a customer who can rent videos from the store.
 * Each customer has an account number, an ID card barcode, and a list of rentals.
 */
 class Customer {
    private String accountNumber;
    private String idCard;
    private List<Rental> rentals = new ArrayList<>();

    // Getters and Setters
public Customer() {
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to this customer's list and sets the customer for the rental.
     * Maintains bidirectional relationship.
     * @param rental The rental to add
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from this customer's list and clears the customer from the rental.
     * Maintains bidirectional relationship.
     * @param rental The rental to remove
     */
    public void removeRental(Rental rental) {
        if (rentals.remove(rental)) {
            rental.setCustomer(null);
        }
    }

    /**
     * Rents a video for this customer after verifying constraints.
     * @param video The video to rent
     * @param rentalDays The number of days to rent the video
     * @param currentDate The current date in "yyyy-MM-dd" format
     * @return true if rental is successful, false otherwise
     */
    public boolean rentVideo(Video video, int rentalDays, String currentDate) {
        // Check active rental count
        long activeRentalCount = rentals.stream()
                .filter(r -> r.getReturnDate() == null)
                .count();
        if (activeRentalCount >= 20) {
            return false;
        }

        // Check for past-due amounts
        boolean hasPastDue = rentals.stream()
                .filter(r -> r.getReturnDate() == null)
                .anyMatch(r -> r.isOverdue(currentDate));
        if (hasPastDue) {
            return false;
        }

        // Check video availability
        if (!video.isAvailableOn(currentDate)) {
            return false;
        }

        // Create and add new rental
        Rental newRental = new Rental();
        newRental.setRentalDays(rentalDays);
        newRental.setRentalDate(currentDate);
        LocalDate dueDate = LocalDate.parse(currentDate).plusDays(rentalDays);
        newRental.setDueDate(dueDate.toString());
        newRental.setCustomer(this);
        newRental.setVideo(video);

        return true;
    }

    /**
     * Calculates total price for new rentals including base fee and overdue fees.
     * @param newRentalsInfo List of new rentals to calculate price for
     * @param currentDate Current date in "yyyy-MM-dd" format
     * @return Total price rounded to two decimal places
     */
    public double calculateTotalPriceForNewRentals(List<NewRentalInfo> newRentalsInfo, String currentDate) {
        // Calculate base fee
        double baseFee = newRentalsInfo.stream()
                .mapToDouble(info -> info.getRentalDays() * 1.0)
                .sum();

        // Calculate overdue fees for existing active rentals
        double overdueFees = rentals.stream()
                .filter(r -> r.getReturnDate() == null)
                .filter(r -> r.isOverdue(currentDate))
                .mapToDouble(r -> r.calculateOverdueFee(currentDate))
                .sum();

        double total = baseFee + overdueFees;
        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Returns a list of unreturned tape IDs for this customer.
     * @return List of barcode IDs for unreturned tapes
     */
    public List<String> listUnreturnedTapes() {
        return rentals.stream()
                .filter(r -> r.getReturnDate() == null)
                .map(r -> r.getVideo().getBarCodeId())
                .collect(Collectors.toList());
    }

    /**
     * Returns a tape by updating its return date.
     * @param barCodeId The barcode ID of the tape to return
     * @param returnDate Return date in "yyyy-MM-dd" format
     * @return The updated rental, or null if not found
     */
    public Rental returnTape(String barCodeId, String returnDate) {
        return rentals.stream()
                .filter(r -> r.getReturnDate() == null)
                .filter(r -> barCodeId.equals(r.getVideo().getBarCodeId()))
                .findFirst()
                .map(r -> {
                    r.setReturnDate(returnDate);
                    return r;
                })
                .orElse(null);
    }
}

/**
 * Represents a video tape available for rental.
 */
 class Video {
    private String barCodeId;
    private String title;
    private List<Rental> rentals = new ArrayList<>();

    // Getters and Setters
public Video() {
    }
    public String getBarCodeId() {
        return barCodeId;
    }

    public void setBarCodeId(String barCodeId) {
        this.barCodeId = barCodeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to this video's list and sets the video for the rental.
     * Maintains bidirectional relationship.
     * @param rental The rental to add
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            rental.setVideo(this);
        }
    }

    /**
     * Removes a rental from this video's list and clears the video from the rental.
     * Maintains bidirectional relationship.
     * @param rental The rental to remove
     */
    public void removeRental(Rental rental) {
        if (rentals.remove(rental)) {
            rental.setVideo(null);
        }
    }

    /**
     * Checks if this video is available for rent on a specific date.
     * @param date The date to check availability (yyyy-MM-dd format)
     * @return true if available, false otherwise
     */
    public boolean isAvailableOn(String date) {
        LocalDate checkDate = LocalDate.parse(date);
        return rentals.stream().noneMatch(rental -> {
            LocalDate rentalDate = LocalDate.parse(rental.getRentalDate());
            LocalDate returnDate = rental.getReturnDate() != null ? 
                LocalDate.parse(rental.getReturnDate()) : null;
                
            return !checkDate.isBefore(rentalDate) && 
                   (returnDate == null || !checkDate.isAfter(returnDate));
        });
    }
}

/**
 * Represents a rental transaction between a customer and a video.
 */
 class Rental {
    private Customer customer;
    private Video video;
    private String rentalDate;
    private String dueDate;
    private String returnDate;
    private int rentalDays;

    // Getters and Setters
public Rental() {
    }
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer for this rental and updates bidirectional relationship.
     * @param customer The customer to set
     */
    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer oldCustomer = this.customer;
        this.customer = customer;
        if (oldCustomer != null) {
            oldCustomer.removeRental(this);
        }
        if (customer != null) {
            customer.addRental(this);
        }
    }

    public Video getVideo() {
        return video;
    }

    /**
     * Sets the video for this rental and updates bidirectional relationship.
     * @param video The video to set
     */
    public void setVideo(Video video) {
        if (this.video == video) {
            return;
        }
        Video oldVideo = this.video;
        this.video = video;
        if (oldVideo != null) {
            oldVideo.removeRental(this);
        }
        if (video != null) {
            video.addRental(this);
        }
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    /**
     * Checks if this rental is overdue as of a given date.
     * @param currentDate Current date in "yyyy-MM-dd" format
     * @return true if overdue, false otherwise
     */
    public boolean isOverdue(String currentDate) {
        LocalDate due = LocalDate.parse(dueDate);
        LocalDate current = LocalDate.parse(currentDate);
        return current.isAfter(due);
    }

    /**
     * Calculates the overdue fee for this rental.
     * @param currentDate Current date in "yyyy-MM-dd" format (used if not returned)
     * @return Overdue fee rounded to two decimal places
     */
    public double calculateOverdueFee(String currentDate) {
        LocalDate due = LocalDate.parse(dueDate);
        LocalDate compareDate = returnDate != null ? 
            LocalDate.parse(returnDate) : LocalDate.parse(currentDate);
            
        if (compareDate.isAfter(due)) {
            long daysOverdue = ChronoUnit.DAYS.between(due, compareDate);
            double fee = daysOverdue * 0.5;
            return Math.round(fee * 100.0) / 100.0;
        }
        return 0.0;
    }
}

/**
 * Helper class containing information for new rentals.
 */
 class NewRentalInfo {
    private Video video;
    private int rentalDays;

    // Getters and Setters
public NewRentalInfo() {
    }
    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:30:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
