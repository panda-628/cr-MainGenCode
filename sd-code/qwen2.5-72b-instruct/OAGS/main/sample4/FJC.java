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
 * Represents a membership for an artist.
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
     * Retrieves reward points if the membership is valid within the given period.
     * @param startDate The start date of the period.
     * @param endDate The end date of the period.
     * @return The reward points if the membership is valid during the period.
     * @throws IllegalArgumentException If the membership is not valid during the period.
     */
    public int getRewardPointsWithinPeriod(LocalDate startDate, LocalDate endDate) {
        if ((this.startDate.isBefore(endDate) || this.startDate.isEqual(endDate)) &&
            (this.endDate.isAfter(startDate) || this.endDate.isEqual(startDate))) {
            return rewardPoints;
        } else {
            throw new IllegalArgumentException("Membership is not valid during the specified period.");
        }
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
    private Membership membership;
    private List<Artwork> artworks;

    // Constructor
public Artist() {
        this.artworks = new ArrayList<>();
    }
    public Artist(String name, String phoneNumber, String id, String email, String address, String gender, Membership membership) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.id = id;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.membership = membership;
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

    public void removeArtwork(Artwork artwork) {
        this.artworks.remove(artwork);
    }

    /**
     * Calculates the total price of all artworks created by the artist.
     * @return The total price of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        double totalPrice = 0;
        for (Artwork artwork : artworks) {
            totalPrice += artwork.getPrice();
        }
        return totalPrice;
    }

    /**
     * Counts the number of artworks by category.
     * @return A map where keys are categories and values are counts.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCounts = new HashMap<>();
        for (Artwork artwork : artworks) {
            String category = artwork.getCategory();
            categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
        }
        return categoryCounts;
    }
}

// Example usage
 class OnlineArtGallerySystem {
public OnlineArtGallerySystem() {
    }
    public static void main(String[] args) {
        // Create a membership
        Membership membership = new Membership("M1", LocalDate.of(2023, 1, 1), LocalDate.of(2023, 12, 31), 500);

        // Create an artist
        Artist artist = new Artist("John Doe", "1234567890", "A1", "john@example.com", "123 Street", "Male", membership);

        // Add artworks
        artist.addArtwork(new Artwork("Sunset", "A beautiful sunset painting", "painting", 500));
        artist.addArtwork(new Artwork("Statue", "A marble statue", "sculpture", 1000));
        artist.addArtwork(new Artwork("Bridge", "A modern bridge design", "architecture", 1500));

        // Calculate total price of artworks
        double totalPrice = artist.calculateTotalArtworkPrice();
        System.out.println("Total Price of Artworks: $" + totalPrice);

        // Count artworks by category
        Map<String, Integer> categoryCounts = artist.countArtworksByCategory();
        System.out.println("Artworks by Category: " + categoryCounts);

        // Get reward points within a period
        try {
            int rewardPoints = membership.getRewardPointsWithinPeriod(LocalDate.of(2023, 6, 1), LocalDate.of(2023, 6, 30));
            System.out.println("Reward Points: " + rewardPoints);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:29:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
