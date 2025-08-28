import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer with their rental information.
 */
class Customer {
    private String id;
    private String accountNumber;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String accountNumber) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }
}

/**
 * Represents a video with its details.
 */
class Video {
    private String id;
    private String barcode;
    private String title;

public Video() {
    }
    public Video(String id, String barcode, String title) {
        this.id = id;
        this.barcode = barcode;
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Video video = (Video) obj;
        return this.barcode.equals(video.barcode);
    }
}

/**
 * Represents a rental transaction.
 */
class Rental {
    private Customer customer;
    private Video video;
    private String rentalDate;
    private String dueDate;
    private String returnDate;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Customer customer, Video video, String rentalDate, String dueDate) {
        this.customer = customer;
        this.video = video;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.returnDate = null;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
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
     * Calculate the past-due amount for this rental.
     * @return The past-due fee, rounded to two decimal places.
     */
    public double calculatePastDueAmount() {
        LocalDate returnDate = this.returnDate == null ? null : LocalDate.parse(this.returnDate);
        LocalDate dueDate = LocalDate.parse(this.dueDate);
        LocalDate currentDate = LocalDate.now();

        if (returnDate != null) {
            if (returnDate.isBefore(dueDate) || returnDate.isEqual(dueDate)) {
                return 0.0;
            } else {
                long days = ChronoUnit.DAYS.between(dueDate, returnDate);
                return Math.round(days * 0.5 * 100.0) / 100.0;
            }
        } else {
            long days = ChronoUnit.DAYS.between(dueDate, currentDate);
            if (days <= 0) {
                return 0.0;
            } else {
                return Math.round(days * 0.5 * 100.0) / 100.0;
            }
        }
    }
}

/**
 * Represents the video rental store managing customers, videos, and rentals.
 */
class Store {
    private List<Customer> customers;
    private List<Video> videos;
    private List<Rental> rentals;

    public Store() {
        this.customers = new ArrayList<>();
        this.videos = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Check if a video is available for rental.
     * @param video The video to check.
     * @return True if available, false otherwise.
     */
    public boolean checkTapeAvailability(Video video) {
        for (Rental rental : this.rentals) {
            if (rental.getVideo().getBarcode().equals(video.getBarcode()) && rental.getReturnDate() == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Add a new video tape rental if all conditions are met.
     * @param customer The customer renting the video.
     * @param video The video to rent.
     * @param rentalDate The date of rental.
     * @param dueDate The due date for return.
     * @return True if rental is successful, false otherwise.
     */
    public boolean addVideoTapeRental(Customer customer, Video video, String rentalDate, String dueDate) {
        if (customer.getRentals().size() >= 20) {
            return false;
        }

        for (Rental rental : customer.getRentals()) {
            if (rental.calculatePastDueAmount() > 0) {
                return false;
            }
        }

        if (!checkTapeAvailability(video)) {
            return false;
        }

        Rental newRental = new Rental(customer, video, rentalDate, dueDate);
        customer.getRentals().add(newRental);
        this.rentals.add(newRental);

        return true;
    }

    /**
     * Calculate the total price for a customer's rental transaction.
     * @param customer The customer whose rentals are to be calculated.
     * @return The total price rounded to two decimal places.
     */
    public double calculateTotalPrice(Customer customer) {
        double total = 0.0;

        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                LocalDate rentalDate = LocalDate.parse(rental.getRentalDate());
                LocalDate dueDate = LocalDate.parse(rental.getDueDate());
                long days = ChronoUnit.DAYS.between(rentalDate, dueDate) + 1;
                double baseFee = days * 1.0;
                double overdueFee = rental.calculatePastDueAmount();
                total += baseFee + overdueFee;
            }
        }

        return Math.round(total * 100.0) / 100.0;
    }

    /**
     * Retrieve a list of unreturned tapes for a customer.
     * @param customer The customer to check.
     * @return A list of barcodes for unreturned tapes.
     */
    public List<String> listUnreturnedTapes(Customer customer) {
        List<String> unreturned = new ArrayList<>();
        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                unreturned.add(rental.getVideo().getBarcode());
            }
        }
        return unreturned;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:46:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
