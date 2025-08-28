import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    private List<Artwork> artworks = new ArrayList<>();
    private Membership membership;

    // Getters and Setters
public Artist() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public List<Artwork> getArtworks() { return artworks; }
    public void setArtworks(List<Artwork> artworks) { 
        this.artworks = artworks; 
    }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) { this.membership = membership; }

    /**
     * Calculate the total price of the artist's artworks.
     * @return The total price of all artworks.
     */
    public double calculateTotalPrice() {
        return artworks.stream().mapToDouble(Artwork::getPrice).sum();
    }

    /**
     * Get reward points within a specific period.
     * @param startDate The start date of the period in "yyyy-MM-dd" format.
     * @param endDate The end date of the period in "yyyy-MM-dd" format.
     * @return The reward points if the membership is valid during the period, otherwise 0.
     * @throws DateTimeParseException If the date format is incorrect.
     */
    public int getRewardPointsWithinPeriod(String startDate, String endDate) throws DateTimeParseException {
        LocalDate start = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate end = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        if (membership != null && !membership.getStartDate().isAfter(end) && !membership.getEndDate().isBefore(start)) {
            return membership.getRewardPoints();
        }
        return 0; // Membership not valid in this period
    }

    /**
     * Count the artist's artworks by category.
     * @return A map with category names as keys and counts as values.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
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
 * Represents a piece of artwork created by an artist.
 */
class Artwork {
    private String title;
    private String description;
    private String category; // e.g., painting, sculpture, architecture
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
/*=== COMPILE LOG ===
2025-06-30 08:30:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
