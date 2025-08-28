import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Represents an artwork in the online art gallery.
 */
class Artwork {
    private String title;
    private String description;
    private Category category;
    private double price;

    // Constructor
public Artwork() {
    }
    public Artwork(String title, String description, Category category, double price) {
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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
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
 * Represents a membership in the online art gallery.
 */
class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

    // Constructor
public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = LocalDate.parse(startDate, DateTimeFormatter.ISO_DATE);
        this.endDate = LocalDate.parse(endDate, DateTimeFormatter.ISO_DATE);
        this.rewardPoints = rewardPoints;
    }

    /**
     * Gets reward points if the membership is valid within the specified period.
     * @param startDate The start date of the period (inclusive).
     * @param endDate The end date of the period (inclusive).
     * @return The reward points if the membership is valid.
     * @throws IllegalArgumentException If the membership is not valid during the period.
     */
    public int getRewardPointsWithinPeriod(String startDate, String endDate) {
        LocalDate periodStart = LocalDate.parse(startDate, DateTimeFormatter.ISO_DATE);
        LocalDate periodEnd = LocalDate.parse(endDate, DateTimeFormatter.ISO_DATE);

        if (!this.startDate.isAfter(periodStart) && !this.endDate.isBefore(periodEnd)) {
            return rewardPoints;
        } else {
            throw new IllegalArgumentException("Membership is not valid during the specified period.");
        }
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
}

/**
 * Represents an artist in the online art gallery.
 */
class Artist {
    private String name;
    private String phoneNumber;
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
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.artworks = new ArrayList<>();
    }

    /**
     * Calculates the total price of all artworks by the artist.
     * @return The total price of all artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Counts the number of artworks by category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<Category, Integer> countArtworksByCategory() {
        Map<Category, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }

    /**
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }

    /**
     * Removes an artwork from the artist's collection.
     * @param artwork The artwork to remove.
     */
    public void removeArtwork(Artwork artwork) {
        artworks.remove(artwork);
    }

    // Getters and Setters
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

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    public void setArtworks(List<Artwork> artworks) {
        this.artworks = artworks;
    }
}

/**
 * Enums for membership types and artwork categories.
 */
enum MembershipType {
    INDIVIDUAL, AGENCY, AGENCY_AFFILIATE
}

enum Category {
    PAINTING, SCULPTURE, ARCHITECTURE
}
/*=== COMPILE LOG ===
2025-06-29 08:28:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
