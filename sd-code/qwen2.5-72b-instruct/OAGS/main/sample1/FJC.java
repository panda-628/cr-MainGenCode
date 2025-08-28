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

    /**
     * Constructor for Artwork.
     * @param title The title of the artwork.
     * @param description The description of the artwork.
     * @param category The category of the artwork (painting, sculpture, architecture).
     * @param price The price of the artwork.
     */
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
 * Represents a membership in the gallery.
 */
class Membership {
    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int rewardPoints;

    /**
     * Constructor for Membership.
     * @param id The unique ID of the membership.
     * @param startDate The start date of the membership.
     * @param endDate The end date of the membership.
     * @param rewardPoints The reward points associated with the membership.
     */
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
}

/**
 * Represents an artist in the gallery.
 */
class Artist {
    private String name;
    private String phoneNumber;
    private String id;
    private String email;
    private String address;
    private String gender;
    private List<Artwork> artworks;
    private Membership membership;

    /**
     * Constructor for Artist.
     * @param name The name of the artist.
     * @param phoneNumber The phone number of the artist.
     * @param id The unique ID of the artist.
     * @param email The email of the artist.
     * @param address The address of the artist.
     * @param gender The gender of the artist.
     */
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
     * Adds an artwork to the artist's collection.
     * @param artwork The artwork to add.
     */
    public void addArtwork(Artwork artwork) {
        this.artworks.add(artwork);
    }

    /**
     * Removes an artwork from the artist's collection.
     * @param artwork The artwork to remove.
     */
    public void removeArtwork(Artwork artwork) {
        this.artworks.remove(artwork);
    }

    /**
     * Calculates the total price of all the artist's artworks.
     * @return The total price of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Gets the reward points within a specific period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points if the membership is valid during the period; otherwise, 0.
     * @throws IllegalArgumentException If the membership is null.
     */
    public int getRewardPointsWithinPeriod(LocalDate startDate, LocalDate endDate) {
        if (membership == null) {
            throw new IllegalArgumentException("Membership is not set for the artist.");
        }
        if (!membership.getStartDate().isAfter(endDate) && !membership.getEndDate().isBefore(startDate)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    /**
     * Counts the number of artworks in each category.
     * @return A map with categories as keys and counts as values.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCounts = new HashMap<>();
        categoryCounts.put("painting", 0);
        categoryCounts.put("sculpture", 0);
        categoryCounts.put("architecture", 0);

        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            if (categoryCounts.containsKey(category)) {
                categoryCounts.put(category, categoryCounts.get(category) + 1);
            }
        }

        return categoryCounts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:24:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
