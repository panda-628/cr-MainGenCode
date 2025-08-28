import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

 class Video {
    private String id;
    private String title;
    private String director;
    private String releaseDate;
    private boolean isAvailable;

public Video() {
        this.isAvailable = true;
    }
    public Video(String id, String title, String director, String releaseDate) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.isAvailable = true;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Video{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", director='" + director + '\'' +
                ", releaseDate='" + releaseDate + '\'' +
                ", isAvailable=" + isAvailable +
                '}';
    }
}

 class Rental {
    private String id;
    private Video video;
    private Customer customer;
    private Date rentalDate;
    private Date returnDate;
    private BigDecimal overdueFee;

public Rental() {
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }
    public Rental(String id, Video video, Customer customer, Date rentalDate) {
        this.id = id;
        this.video = video;
        this.customer = customer;
        this.rentalDate = rentalDate;
        this.returnDate = null;
        this.overdueFee = BigDecimal.ZERO;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Date getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Date rentalDate) {
        this.rentalDate = rentalDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public BigDecimal getOverdueFee() {
        return overdueFee;
    }

    public void setOverdueFee(BigDecimal overdueFee) {
        this.overdueFee = overdueFee;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "id='" + id + '\'' +
                ", video=" + video +
                ", customer=" + customer +
                ", rentalDate=" + rentalDate +
                ", returnDate=" + returnDate +
                ", overdueFee=" + overdueFee +
                '}';
    }
}

 class Customer {
    private String id;
    private String name;
    private Date accountCreationDate;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, String name, Date accountCreationDate) {
        this.id = id;
        this.name = name;
        this.accountCreationDate = accountCreationDate;
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getAccountCreationDate() {
        return accountCreationDate;
    }

    public void setAccountCreationDate(Date accountCreationDate) {
        this.accountCreationDate = accountCreationDate;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public boolean canRentMoreVideos() {
        return rentals.size() < 20;
    }

    public boolean hasPastDueRental() {
        return rentals.stream().anyMatch(rental -> rental.getReturnDate() == null);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", accountCreationDate=" + accountCreationDate +
                ", rentals=" + rentals +
                '}';
    }
}

 class Store {
    private List<Customer> customers;
    private List<Video> videos;
    private List<Rental> rentals;

    public Store() {
        this.customers = new ArrayList<>();
        this.videos = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    // Getters and Setters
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
     * Calculate the past-due amount for a video rental.
     * @param rental The rental to calculate the overdue fee for.
     * @return The overdue fee rounded to two decimal places.
     */
    public BigDecimal calculateOverdueFee(Rental rental) {
        BigDecimal overdueFee = BigDecimal.ZERO;
        if (rental.getReturnDate() != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            try {
                Date currentDate = new Date();
                Date dueDate = rental.getRentalDate();
                if (currentDate.after(dueDate)) {
                    long overdueDays = (currentDate.getTime() - dueDate.getTime()) / (24 * 60 * 60 * 1000);
                    overdueFee = new BigDecimal(overdueDays).multiply(new BigDecimal(0.5)).setScale(2, RoundingMode.HALF_UP);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return overdueFee;
    }

    /**
     * Check tape availability for a given date.
     * @param videoId The ID of the video to check availability for.
     * @return true if the tape is available; otherwise, false.
     */
    public boolean isTapeAvailable(String videoId) {
        Video video = findById(videos, videoId);
        return video != null && video.isAvailable();
    }

    /**
     * Add a video tape rental.
     * @param videoId The ID of the video to rent.
     * @param customerId The ID of the customer renting the video.
     * @return true if the rental is processed; otherwise, false.
     */
    public boolean addVideoRental(String videoId, String customerId) {
        Video video = findById(videos, videoId);
        Customer customer = findById(customers, customerId);
        if (video == null || customer == null || !customer.canRentMoreVideos() || customer.hasPastDueRental()) {
            return false;
        }
        if (!isTapeAvailable(videoId)) {
            return false;
        }
        video.setAvailable(false);
        Rental rental = new Rental(UUID.randomUUID().toString(), video, customer, new Date());
        rentals.add(rental);
        customer.getRentals().add(rental);
        return true;
    }

    /**
     * Calculate the total price for a customer's rental transaction.
     * @param customerId The ID of the customer to calculate the total price for.
     * @return The total price rounded to two decimal places.
     */
    public BigDecimal calculateTotalPrice(String customerId) {
        Customer customer = findById(customers, customerId);
        if (customer == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Rental rental : customer.getRentals()) {
            long rentalDays = (rental.getReturnDate().getTime() - rental.getRentalDate().getTime()) / (24 * 60 * 60 * 1000);
            BigDecimal baseRentalFee = new BigDecimal(rentalDays).multiply(new BigDecimal(1));
            BigDecimal overdueFee = calculateOverdueFee(rental);
            totalPrice = totalPrice.add(baseRentalFee).add(overdueFee);
        }
        return totalPrice.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * List unreturned tapes for a customer.
     * @param customerId The ID of the customer to list unreturned tapes for.
     * @return A list of unreturned tape IDs.
     */
    public List<String> listUnreturnedTapes(String customerId) {
        Customer customer = findById(customers, customerId);
        if (customer == null) {
            return new ArrayList<>();
        }
        List<String> unreturnedTapes = new ArrayList<>();
        for (Rental rental : customer.getRentals()) {
            if (rental.getReturnDate() == null) {
                unreturnedTapes.add(rental.getVideo().getId());
            }
        }
        return unreturnedTapes;
    }

    /**
     * Helper method to find an object by ID in a list.
     * @param list The list to search.
     * @param id The ID to search for.
     * @param <T> The type of the objects in the list.
     * @return The object with the specified ID, or null if not found.
     */
    private <T> T findById(List<T> list, String id) {
        for (T item : list) {
            if (item.toString().contains(id)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Store{" +
                "customers=" + customers +
                ", videos=" + videos +
                ", rentals=" + rentals +
                '}';
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:02:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
