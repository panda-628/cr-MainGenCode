import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

 class Customer {
    private String id;
    private IdCard idCard;
    private List<Rental> rentals;

public Customer() {
        this.rentals = new ArrayList<>();
    }
    public Customer(String id, IdCard idCard) {
        this.id = id;
        this.idCard = idCard;
        this.rentals = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public IdCard getIdCard() {
        return idCard;
    }

    public void setIdCard(IdCard idCard) {
        this.idCard = idCard;
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void setRentals(List<Rental> rentals) {
        this.rentals = rentals;
    }

    public void addRental(Rental rental) {
        rentals.add(rental);
    }

    public void removeRental(Rental rental) {
        rentals.remove(rental);
    }

    public boolean hasPastDueAmount() {
        return rentals.stream().anyMatch(Rental::isOverdue);
    }

    public int getTotalRentals() {
        return rentals.size();
    }

    public boolean isAvailableToRent() {
        return getTotalRentals() < 20 && !hasPastDueAmount();
    }

    public double calculateTotalPrice() {
        return rentals.stream()
                .mapToDouble(rental -> rental.getRentalDate().until(LocalDate.now()).getDays())
                .map(days -> days * 1.0)
                .sum();
    }
}

class Video {
    private String id;
    private String title;
    private String barCode;
    private boolean available;
    private Rental rental;

public Video() {
        this.available = true;
        this.rental = null;
    }
    public Video(String id, String title, String barCode) {
        this.id = id;
        this.title = title;
        this.barCode = barCode;
        this.available = true;
        this.rental = null;
    }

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

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isRented() {
        return rental != null;
    }

    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
}

class Rental {
    private Customer customer;
    private Video video;
    private LocalDate rentalDate;
    private LocalDate returnDate;

public Rental() {
        this.returnDate = null;
    }
    public Rental(Customer customer, Video video, LocalDate rentalDate) {
        this.customer = customer;
        this.video = video;
        this.rentalDate = rentalDate;
        this.returnDate = null;
        customer.addRental(this);
        video.setRental(this);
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

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(LocalDate rentalDate) {
        this.rentalDate = rentalDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getOverdueFee() {
        if (isOverdue()) {
            LocalDate currentDate = LocalDate.now();
            long overdueDays = currentDate.toEpochDay() - getReturnDate().toEpochDay();
            return overdueDays * 0.5;
        }
        return 0;
    }

    public boolean isOverdue() {
        return getReturnDate() != null && getReturnDate().isBefore(LocalDate.now());
    }
}

class IdCard {
    private String barCode;

public IdCard() {
    }
    public IdCard(String barCode) {
        this.barCode = barCode;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }
}

class Inventory {
    private List<Video> videos;

    public Inventory() {
        this.videos = new ArrayList<>();
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    public List<Video> getAvailableVideos(LocalDate date) {
        return videos.stream()
                .filter(video -> video.isAvailable() && !video.isRented())
                .collect(Collectors.toList());
    }

    public boolean rentVideo(Rental rental) {
        Video video = rental.getVideo();
        if (video.isAvailable() && rental.getCustomer().isAvailableToRent()) {
            video.setAvailable(false);
            video.setRental(rental);
            return true;
        }
        return false;
    }

    public void returnVideo(Rental rental) {
        Video video = rental.getVideo();
        video.setAvailable(true);
        video.setRental(null);
        rental.setReturnDate(LocalDate.now());
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:58:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
