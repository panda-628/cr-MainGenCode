import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a customer in the video rental system.
 */
 class Customer {
    private String accountNumber;
    private String idCard;
    private List<Rental> rentals = new ArrayList<>();

public Customer() {
    }
    public Customer(String accountNumber, String idCard) {
        this.accountNumber = accountNumber;
        this.idCard = idCard;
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

    /**
     * Adds a rental to the customer's rentals and sets the customer for the rental.
     * @param rental The rental to be added.
     */
    public void addRental(Rental rental) {
        if (!rentals.contains(rental)) {
            rentals.add(rental);
            rental.setCustomer(this);
        }
    }

    /**
     * Removes a rental from the customer's rentals and clears the customer from the rental.
     * @param rental The rental to be removed.
     */
    public void removeRental(Rental rental) {
        if (rentals.remove(rental)) {
            rental.setCustomer(null);
        }
    }

    /**
     * Retrieves active rentals (unreturned tapes) for this customer.
     * @return List of active rentals.
     */
    public List<Rental> getActiveRentals() {
        return rentals.stream()
                .filter(rental -> rental.getReturnDate() == null)
                .collect(Collectors.toList());
    }

    /**
     * Calculates the total overdue fees for all active rentals up to a given date.
     * @param currentDate The date to calculate fees as of (format yyyy-MM-dd).
     * @return Total overdue fees rounded to two decimal places.
     */
    public double calculateTotalOverdueFees(String currentDate) {
        return getActiveRentals().stream()
                .mapToDouble(rental -> rental.calculateOverdueFee(currentDate))
                .sum();
    }

    /**
     * Retrieves unreturned tapes for this customer.
     * @return List of unreturned video bar codes.
     */
    public List<String> listUnreturnedTapes() {
        return getActiveRentals().stream()
                .map(Rental::getVideo)
                .map(Video::getBarCodeId)
                .collect(Collectors.toList());
    }
}

/**
 * Represents a video tape in the inventory.
 */
 class Video {
    private String barCodeId;
    private String title;

public Video() {
    }
    public Video(String barCodeId, String title) {
        this.barCodeId = barCodeId;
        this.title = title;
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
}

/**
 * Represents a rental transaction for a video tape.
 */
 class Rental {
    private Customer customer;
    private Video video;
    private String rentalDate;
    private int rentalDays;
    private String dueDate;
    private String returnDate;

public Rental() {
        this.dueDate = calculateDueDate();
    }
    public Rental(Customer customer, Video video, String rentalDate, int rentalDays) {
        this.customer = customer;
        this.video = video;
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.dueDate = calculateDueDate();
    }

    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer for this rental and manages bidirectional relationship.
     * @param customer The customer to associate.
     */
    public void setCustomer(Customer customer) {
        if (this.customer == customer) {
            return;
        }
        Customer prevCustomer = this.customer;
        this.customer = customer;
        if (prevCustomer != null) {
            prevCustomer.removeRental(this);
        }
        if (customer != null) {
            customer.addRental(this);
        }
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public String getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(String rentalDate) {
        this.rentalDate = rentalDate;
        this.dueDate = calculateDueDate();
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
        this.dueDate = calculateDueDate();
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculates the due date based on rental date and days.
     * @return Due date in yyyy-MM-dd format.
     */
    private String calculateDueDate() {
        LocalDate date = LocalDate.parse(rentalDate);
        return date.plusDays(rentalDays).toString();
    }

    /**
     * Calculates the overdue fee for this rental.
     * @param currentDate The date to calculate fees as of (format yyyy-MM-dd).
     * @return Overdue fee rounded to two decimal places.
     */
    public double calculateOverdueFee(String currentDate) {
        LocalDate due = LocalDate.parse(dueDate);
        LocalDate returnOrCurrent = (returnDate != null) 
            ? LocalDate.parse(returnDate) 
            : LocalDate.parse(currentDate);

        if (returnOrCurrent.isAfter(due)) {
            long overdueDays = ChronoUnit.DAYS.between(due, returnOrCurrent);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
        }
        return 0.0;
    }
}

/**
 * Manages the video rental system operations.
 */
 class VideoRentalSystem {
    private List<Customer> customers = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();
    private List<Rental> rentals = new ArrayList<>();

public VideoRentalSystem() {
    }
    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void addVideo(Video video) {
        videos.add(video);
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public Customer findCustomerByAccount(String accountNumber) {
        return customers.stream()
                .filter(c -> c.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElse(null);
    }

    public Video findVideoByBarCode(String barCodeId) {
        return videos.stream()
                .filter(v -> v.getBarCodeId().equals(barCodeId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Checks tape availability for a given date.
     * @param barCode The tape's bar code.
     * @param currentDate The date to check (format yyyy-MM-dd).
     * @return True if tape is available, false otherwise.
     */
    public boolean isTapeAvailable(String barCode, String currentDate) {
        return rentals.stream()
                .filter(r -> r.getVideo().getBarCodeId().equals(barCode))
                .noneMatch(r -> r.getReturnDate() == null);
    }

    /**
     * Adds a video rental after verifying constraints.
     * @param accountNumber Customer's account number.
     * @param barCode Video's bar code.
     * @param rentalDays Rental period in days.
     * @param rentalDate Rental date (format yyyy-MM-dd).
     * @return True if rental succeeds, false otherwise.
     */
    public boolean addVideoRental(String accountNumber, String barCode, int rentalDays, String rentalDate) {
        Customer customer = findCustomerByAccount(accountNumber);
        Video video = findVideoByBarCode(barCode);
        if (customer == null || video == null) return false;

        if (customer.getActiveRentals().size() >= 20) return false;
        if (customer.calculateTotalOverdueFees(rentalDate) > 0) return false;
        if (!isTapeAvailable(barCode, rentalDate)) return false;

        Rental rental = new Rental(customer, video, rentalDate, rentalDays);
        customer.addRental(rental);
        rentals.add(rental);
        return true;
    }

    /**
     * Processes tape return by setting return date.
     * @param barCode Video's bar code.
     * @param returnDate Return date (format yyyy-MM-dd).
     * @return True if return processed, false if not found.
     */
    public boolean returnTape(String barCode, String returnDate) {
        return rentals.stream()
                .filter(r -> r.getVideo().getBarCodeId().equals(barCode))
                .filter(r -> r.getReturnDate() == null)
                .findFirst()
                .map(r -> {
                    r.setReturnDate(returnDate);
                    return true;
                })
                .orElse(false);
    }

    /**
     * Calculates total price for a customer's rental transaction.
     * @param accountNumber Customer's account number.
     * @param rentalDaysList List of rental periods for new tapes.
     * @param currentDate Current date (format yyyy-MM-dd).
     * @return Total price rounded to two decimal places.
     */
    public double calculateTotalPrice(String accountNumber, List<Integer> rentalDaysList, String currentDate) {
        Customer customer = findCustomerByAccount(accountNumber);
        if (customer == null) return 0.0;

        double baseFee = rentalDaysList.stream().mapToDouble(days -> days * 1.0).sum();
        double overdueFees = customer.calculateTotalOverdueFees(currentDate);
        return Math.round((baseFee + overdueFees) * 100.0) / 100.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:08:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
