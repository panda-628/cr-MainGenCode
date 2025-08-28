import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist.
 */
 class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks = new ArrayList<>();
    private Membership membership;

    // Constructors, getters, and setters
public Artist() {
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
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

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    /**
     * Calculates the total price of the artist's artworks.
     * @return The total price of the artist's artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Counts the number of artworks by category.
     * @return A map with categories as keys and counts as values.
     */
    public Map<String, Long> countArtworksByCategory() {
        Map<String, Long> countMap = new HashMap<>();
        for (Artwork artwork : artworks) {
            countMap.merge(artwork.getCategory(), 1L, Long::sum);
        }
        return countMap;
    }
}

/**
 * Represents a membership.
 */
 class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;
    private Artist artist;

    // Constructors, getters, and setters
public Membership() {
    }
    public Membership(String id, LocalDate startDate, LocalDate endDate, int rewardPoints, Artist artist) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
        this.artist = artist;
    }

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

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    /**
     * Returns the reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points within the specified period.
     * @throws IllegalArgumentException If the membership is not valid during the period.
     */
    public int getRewardPointsWithinPeriod(LocalDate startDate, LocalDate endDate) {
        if (this.startDate.isAfter(endDate) || this.endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Membership is not valid during the specified period.");
        }
        return rewardPoints;
    }
}

/**
 * Represents an artwork.
 */
 class Artwork {
    private String title;
    private String description;
    private String category;
    private double price;
    private Artist artist;

    // Constructors, getters, and setters
public Artwork() {
    }
    public Artwork(String title, String description, String category, double price, Artist artist) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
        this.artist = artist;
    }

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

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:45:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
