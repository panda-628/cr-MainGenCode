import java.time.LocalDate;
import java.util.*;

/**
 * Represents an artwork in the gallery.
 */
class Artwork {
    private String title;
    private String description;
    private String category; // painting, sculpture, architecture
    private double price;

    // Constructor
public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

/**
 * Represents a membership type for artists.
 */
class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

    // Constructor
public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(int rewardPoints) {
        this.rewardPoints = rewardPoints;
    }

    /**
     * Gets reward points within a specific period if the membership is valid.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return Reward points if the membership is valid during the period, otherwise 0.
     */
    public int getRewardPointsWithinPeriod(LocalDate startDate, LocalDate endDate) {
        if (!this.startDate.isAfter(startDate) && !this.endDate.isBefore(endDate)) {
            return rewardPoints;
        }
        return 0;
    }
}

/**
 * Represents an artist in the gallery.
 */
class Artist {
    private String name;
    private String phone;
    private String id;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks;

    // Constructor
public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phone, String id, String email, String address, String gender) {
        this.name = name;
        this.phone = phone;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
    }

    /**
     * Calculates the total price of all artworks owned by the artist.
     * @return Total price of all artworks.
     */
    public double calculateTotalPriceOfArtworks() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Counts the number of artworks in each category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        return categoryCount;
    }
}

/**
 * Main class to demonstrate functionality.
 */
 class OnlineArtGallerySystem {
public OnlineArtGallerySystem() {
    }
    public static void main(String[] args) {
        // Example usage
        Artist artist = new Artist("John Doe", "1234567890", "A123", "john@example.com", "123 Street", "Male");

        // Add artworks
        artist.addArtwork(new Artwork("Mona Lisa", "Famous painting", "painting", 1000));
        artist.addArtwork(new Artwork("David", "Famous sculpture", "sculpture", 1500));
        artist.addArtwork(new Artwork("Eiffel Tower", "Architecture", "architecture", 2000));

        // Calculate total price of artworks
        System.out.println("Total Price of Artworks: " + artist.calculateTotalPriceOfArtworks());

        // Count artworks by category
        System.out.println("Artworks by Category: " + artist.countArtworksByCategory());

        // Set membership
        Membership membership = new Membership("M123", LocalDate.of(2023, 1, 1), LocalDate.of(2023, 12, 31), 500);
        artist.setMembership(membership);

        // Get reward points within a period
        LocalDate periodStart = LocalDate.of(2023, 6, 1);
        LocalDate periodEnd = LocalDate.of(2023, 12, 1);
        System.out.println("Reward Points within Period: " + membership.getRewardPointsWithinPeriod(periodStart, periodEnd));
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:25:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
