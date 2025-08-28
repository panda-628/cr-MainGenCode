import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist.
 */
 class Artist {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
    private String address;
    private String gender;
    private Membership membership;
    private List<Artwork> artworks;

    // Getters and Setters
public Artist() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }
    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { this.artworks = artworks; }
}

/**
 * Represents a membership.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

    // Getters and Setters
public Membership() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public int getRewardPoints() { return rewardPoints; }
    public void setRewardPoints(int rewardPoints) { this.rewardPoints = rewardPoints; }
}

/**
 * Represents an artwork.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;

    // Getters and Setters
public Artwork() {
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

/**
 * Represents the online art gallery system.
 */
 class OnlineArtGallerySystem {
    private Map<String, Artist> artists;

    public OnlineArtGallerySystem() {
        this.artists = new HashMap<>();
    }

    /**
     * Calculate the total price of an artist’s artworks.
     * @param artist The artist whose artworks' prices are to be calculated.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalArtworkPrice(Artist artist) {
        return artist.getArtworks().stream()
                      .mapToDouble(Artwork::getPrice)
                      .sum();
    }

    /**
     * Get reward points within a specific period.
     * @param artist The artist whose membership reward points are to be fetched.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points within the specified period.
     */
    public int getRewardPointsWithinPeriod(Artist artist, LocalDate startDate, LocalDate endDate) {
        if (!artist.getMembership().getStartDate().isBefore(startDate) ||
            !artist.getMembership().getEndDate().isAfter(endDate)) {
            return 0;
        }
        return artist.getMembership().getRewardPoints();
    }

    /**
     * Count an artist’s artworks by category.
     * @param artist The artist whose artworks are to be counted by category.
     * @return A map with categories as keys and counts as values.
     */
    public Map<String, Integer> countArtworksByCategory(Artist artist) {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artist.getArtworks()) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:46:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
