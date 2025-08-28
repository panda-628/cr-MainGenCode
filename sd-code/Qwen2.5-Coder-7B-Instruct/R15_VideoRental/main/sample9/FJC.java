import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a video tape.
 */
 class Video {
    private String id;
    private String title;
    private Rental rental;

    /**
     * Creates a new Video instance.
     * @param id The video's unique ID.
     * @param title The video's title.
     */
public Video() {
    }
    public Video(String id, String title) {
        this.id = id;
        this.title = title;
    }

    /**
     * Gets the video's ID.
     * @return The video's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the video's ID.
     * @param id The video's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the video's title.
     * @return The video's title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the video's title.
     * @param title The video's title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the rental associated with the video.
     * @return The rental associated with the video.
     */
    public Rental getRental() {
        return rental;
    }

    /**
     * Sets the rental associated with the video.
     * @param rental The rental associated with the video.
     */
    public void setRental(Rental rental) {
        this.rental = rental;
    }

    /**
     * Checks if the video is available for rental.
     * @param returnDate The return date.
     * @return true if the video is available, false otherwise.
     */
    public boolean isAvailable(LocalDate returnDate) {
        return rental == null || rental.getReturnDate() != null && rental.getReturnDate().isBefore(returnDate);
    }
}

/**
 * Represents a rental transaction.
 */
 class Rental {
    private Video video;
    private Customer customer;
    private LocalDate dueDate;
    private LocalDate returnDate;

    /**
     * Creates a new Rental instance.
     * @param video The video being rented.
     * @param customer The customer renting the video.
     * @param dueDate The due date for the rental.
     */
public Rental() {
    }
    public Rental(Video video, Customer customer, LocalDate dueDate) {
        this.video = video;
        this.customer = customer;
        this.dueDate = dueDate;
    }

    /**
     * Gets the video being rented.
     * @return The video being rented.
     */
    public Video getVideo() {
        return video;
    }

    /**
     * Sets the video being rented.
     * @param video The video being rented.
     */
    public void setVideo(Video video) {
        this.video = video;
    }

    /**
     * Gets the customer renting the video.
     * @return The customer renting the video.
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer renting the video.
     * @param customer The customer renting the video.
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Gets the due date for the rental.
     * @return The due date for the rental.
     */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date for the rental.
     * @param dueDate The due date for the rental.
     */
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Gets the return date for the rental.
     * @return The return date for the rental.
     */
    public LocalDate getReturnDate() {
        return returnDate;
    }

    /**
     * Sets the return date for the rental.
     * @param returnDate The return date for the rental.
     */
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    /**
     * Calculates the overdue fee for the rental.
     * @return The overdue fee.
     */
    public double calculateOverdueFee() {
        if (returnDate == null) {
            return 0;
        }
        if (returnDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            return Math.round(overdueDays * 0.5 * 100.0) / 100.0;
        }
        return 0;
    }

    /**
     * Calculates the total price for the rental.
     * @return The total price.
     */
    public double getTotalPrice() {
        double baseFee = ChronoUnit.DAYS.between(dueDate, returnDate) * 1.0;
        return Math.round((baseFee + calculateOverdueFee()) * 100.0) / 100.0;
    }
}

/**
 * Represents a customer.
 */
 class Customer {
    private String id;
    private List<Rental> rentals;

    /**
     * Creates a new Customer instance.
     * @param id The customer's unique ID.
     */
public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id) {
        this.id = id;
        this.rentals = new ArrayList<>();
    }

    /**
     * Gets the customer's ID.
     * @return The customer's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the customer's ID.
     * @param id The customer's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the list of rentals.
     * @return The list of rentals.
     */
    public List<Rental> getRentals() {
        return rentals;
    }

    /**
     * Sets the list of rentals.
     * @param rentals The list of rentals.
     */
    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    /**
     * Adds a rental to the customer's list of rentals.
     * @param rental The rental to add.
     */
    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    /**
     * Removes a rental from the customer's list of rentals.
     * @param rental The rental to remove.
     */
    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    /**
     * Checks if the customer has any active rentals.
     * @return true if the customer has active rentals, false otherwise.
     */
    public boolean hasActiveRentals() {
        return rentals.stream().anyMatch(rental -> rental.getReturnDate() == null);
    }

    /**
     * Calculates the total past-due amount for all active rentals.
     * @return The total past-due amount.
     */
    public double getTotalPastDueAmount() {
        return rentals.stream()
                .filter(rental -> rental.getReturnDate() != null && rental.getReturnDate().isAfter(rental.getDueDate()))
                .mapToDouble(Rental::calculateOverdueFee)
                .sum();
    }

    /**
     * Lists unreturned tapes for the customer.
     * @return A list of unreturned tapes.
     */
    public List<String> listUnreturnedTapes() {
        return rentals.stream()
                .filter(rental -> rental.getReturnDate() == null)
                .map(rental -> rental.getVideo().getTitle())
                .toList();
    }
}

/**
 * Represents the video inventory.
 */
 class Inventory {
    private List<Video> videos;

    /**
     * Creates a new Inventory instance.
     */
    public Inventory() {
        this.videos = new ArrayList<>();
    }

    /**
     * Gets the list of videos.
     * @return The list of videos.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Sets the list of videos.
     * @param videos The list of videos.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Adds a video to the inventory.
     * @param video The video to add.
     */
    public void addVideo(Video video) {
        videos.add(video);
    }

    /**
     * Retrieves a video by its ID.
     * @param videoId The video's ID.
     * @return The video, if found; otherwise, null.
     */
    public Video getVideoById(String videoId) {
        return videos.stream()
                .filter(video -> video.getId().equals(videoId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Checks if a video is available for rental.
     * @param videoId The video's ID.
     * @param returnDate The return date.
     * @return true if the video is available, false otherwise.
     */
    public boolean isVideoAvailable(String videoId, LocalDate returnDate) {
        Video video = getVideoById(videoId);
        return video != null && video.isAvailable(returnDate);
    }

    /**
     * Adds a rental for a video.
     * @param videoId The video's ID.
     * @param customer The customer renting the video.
     * @param dueDate The due date for the rental.
     * @return true if the rental is successfully added, false otherwise.
     */
    public boolean addRental(String videoId, Customer customer, LocalDate dueDate) {
        Video video = getVideoById(videoId);
        if (video == null || video.isAvailable(dueDate) && customer.getRentals().size() < 20 && customer.getTotalPastDueAmount() == 0) {
            Rental rental = new Rental(video, customer, dueDate);
            video.setRental(rental);
            customer.addRental(rental);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:57:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
