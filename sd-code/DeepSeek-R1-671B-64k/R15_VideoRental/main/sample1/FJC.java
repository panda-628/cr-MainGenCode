import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the video rental system.
 */
 class Customer {
    private String accountNumber;
    private String name;
    private String idCard;
    private List<Rental> rentals = new ArrayList<>();

    public Customer() {}

    // Getters and setters
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    /**
     * Adds a rental to the customer's rentals and sets the back-reference.
     * @param rental the rental to add
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from the customer's rentals and clears the back-reference.
     * @param rental the rental to remove
     */
    public void removeRental(Rental rental) {
        if (rental != null && rentals.contains(rental)) {
            rentals.remove(rental);
            rental.setCustomer(null);
        }
    }

    /**
     * Calculates the total overdue fees for all active rentals (unreturned tapes).
     * @param currentDate the current date in "yyyy-MM-dd" format
     * @return total overdue fees rounded to two decimal places
     */
    public double calculateTotalOverdueFees(String currentDate) {
        BigDecimal total = BigDecimal.ZERO;
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                total = total.add(BigDecimal.valueOf(rental.calculateOverdueFee(currentDate)));
            }
        }
        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * Adds a new rental after verifying business rules.
     * @param rental the rental to add
     * @param currentDate the current date in "yyyy-MM-dd" format for validation
     * @return true if rental was successfully added, false otherwise
     */
    public boolean addNewRental(Rental rental, String currentDate) {
        // Check outstanding rentals limit
        long activeRentals = rentals.stream().filter(r -> r.getReturnDate() == null).count();
        if (activeRentals >= 20) {
            return false;
        }

        // Check overdue fees
        if (calculateTotalOverdueFees(currentDate) > 0) {
            return false;
        }

        // Check tape availability
        for (VideoTape tape : rental.getVideos()) {
            if (!tape.isAvailable(rental.getRentalDate())) {
                return false;
            }
        }

        // All checks passed
        addRental(rental);
        return true;
    }

    /**
     * Calculates the total price for a new rental transaction including overdue fees.
     * @param rental the new rental transaction
     * @param currentDate the current date in "yyyy-MM-dd" format
     * @return total price rounded to two decimal places
     */
    public double calculateTotalPrice(Rental rental, String currentDate) {
        // Calculate base rental fee
        int rentalDays = rental.getRentalDays();
        double baseFee = rental.getVideos().size() * rentalDays * 1.0;

        // Add existing overdue fees
        double overdueFees = calculateTotalOverdueFees(currentDate);

        return BigDecimal.valueOf(baseFee + overdueFees)
                        .setScale(2, RoundingMode.HALF_UP)
                        .doubleValue();
    }

    /**
     * Retrieves all unreturned tapes for this customer.
     * @return list of unreturned video tapes
     */
    public List<VideoTape> listUnreturnedTapes() {
        List<VideoTape> unreturned = new ArrayList<>();
        for (Rental rental : rentals) {
            if (rental.getReturnDate() == null) {
                unreturned.addAll(rental.getVideos());
            }
        }
        return unreturned;
    }
}

/**
 * Represents a video tape in the rental system.
 */
 class VideoTape {
    private String barCode;
    private String title;
    private List<Rental> rentals = new ArrayList<>();

    public VideoTape() {}

    // Getters and setters
    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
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

    /**
     * Adds a rental to this tape's rental history and sets back-reference.
     * @param rental the rental to add
     */
    public void addRental(Rental rental) {
        if (rental != null && !rentals.contains(rental)) {
            rentals.add(rental);
            if (!rental.getVideos().contains(this)) {
                rental.addVideoTape(this);
            }
        }
    }

    /**
     * Removes a rental from this tape's rental history and clears back-reference.
     * @param rental the rental to remove
     */
    public void removeRental(Rental rental) {
        if (rental != null && rentals.contains(rental)) {
            rentals.remove(rental);
            rental.removeVideoTape(this);
        }
    }

    /**
     * Checks if this tape is available for rental on a specific date.
     * @param checkDate the date to check in "yyyy-MM-dd" format
     * @return true if available, false otherwise
     */
    public boolean isAvailable(String checkDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.parse(checkDate, formatter);

        for (Rental rental : rentals) {
            LocalDate rentalDate = LocalDate.parse(rental.getRentalDate(), formatter);
            LocalDate dueDate = LocalDate.parse(rental.getDueDate(), formatter);
            String returnDateStr = rental.getReturnDate();

            // Check if rental period overlaps with check date
            boolean isRentalActive = returnDateStr == null;
            LocalDate returnDate = isRentalActive ? dueDate : LocalDate.parse(returnDateStr, formatter);

            if (!date.isBefore(rentalDate) && !date.isAfter(returnDate)) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Represents a rental transaction in the system.
 */
 class Rental {
    private String id;
    private Customer customer;
    private List<VideoTape> videos = new ArrayList<>();
    private String rentalDate;
    private String dueDate;
    private String returnDate;

    public Rental() {}

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer and maintains bidirectional relationship.
     * @param customer the associated customer
     */
    public void setCustomer(Customer customer) {
        if (this.customer != null) {
            this.customer.removeRental(this);
        }
        this.customer = customer;
        if (customer != null && !customer.getRentals().contains(this)) {
            customer.addRental(this);
        }
    }

    public List<VideoTape> getVideos() {
        return videos;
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

    /**
     * Adds a video tape to this rental and maintains bidirectional relationship.
     * @param video the video tape to add
     */
    public void addVideoTape(VideoTape video) {
        if (video != null && !videos.contains(video)) {
            videos.add(video);
            if (!video.getRentals().contains(this)) {
                video.addRental(this);
            }
        }
    }

    /**
     * Removes a video tape from this rental and maintains bidirectional relationship.
     * @param video the video tape to remove
     */
    public void removeVideoTape(VideoTape video) {
        if (video != null && videos.contains(video)) {
            videos.remove(video);
            if (video.getRentals().contains(this)) {
                video.removeRental(this);
            }
        }
    }

    /**
     * Calculates the number of rental days.
     * @return number of days between rental date and due date
     */
    public int getRentalDays() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(rentalDate, formatter);
        LocalDate end = LocalDate.parse(dueDate, formatter);
        return (int) ChronoUnit.DAYS.between(start, end);
    }

    /**
     * Calculates the overdue fee for this rental.
     * @param currentDate the current date in "yyyy-MM-dd" format
     * @return overdue fee rounded to two decimal places
     */
    public double calculateOverdueFee(String currentDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate due = LocalDate.parse(dueDate, formatter);
        
        // Determine comparison date
        LocalDate returnOrCurrent = (returnDate != null) 
            ? LocalDate.parse(returnDate, formatter) 
            : LocalDate.parse(currentDate, formatter);

        if (returnOrCurrent.isAfter(due)) {
            long daysOverdue = ChronoUnit.DAYS.between(due, returnOrCurrent);
            return BigDecimal.valueOf(daysOverdue * 0.5)
                            .setScale(2, RoundingMode.HALF_UP)
                            .doubleValue();
        }
        return 0.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:23:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
