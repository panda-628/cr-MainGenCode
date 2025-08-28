import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an artist in the online art gallery system.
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

    // Getters and setters...
    
    public void setMembership(Membership membership) {
        this.membership = membership;
    }

    public String getName() {
        return name;
    }
    
    public void addArtwork(Artwork artwork) {
        artworks.add(artwork);
    }

    public List<Artwork> getArtworks() {
        return artworks;
    }

    /**
     * Calculates the total price of the artist's artworks.
     * @return The total price of all artworks.
     */
    public double calculateTotalArtworkPrice() {
        double total = 0.0;
        for (Artwork artwork : artworks) {
            total += artwork.getPrice();
        }
        return total;
    }

    /**
     * Counts the artist's artworks by category.
     * @return A map with the category as key and the count as value.
     */
    public Map<String, Integer> countArtworksByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        for (Artwork artwork : artworks) {
            categoryCount.put(artwork.getCategory(), categoryCount.getOrDefault(artwork.getCategory(), 0) + 1);
        }
        return categoryCount;
    }

    /**
     * Retrieves reward points for the artist based on membership validity during a given period.
     * @param startDate The start date of the period in "yyyy-MM-dd" format.
     * @param endDate The end date of the period in "yyyy-MM-dd" format.
     * @return The reward points if membership is valid during the period, otherwise 0.
     */
    public int getRewardPoints(String startDate, String endDate) {
        if (membership != null && membership.isValidDuringPeriod(startDate, endDate)) {
            return membership.getRewardPoints();
        }
        return 0;
    }

    // Other getters and setters...
}

/**
 * Represents a membership associated with an artist.
 */
class Membership {
    private String id;
    private String startDate; // Format "yyyy-MM-dd"
    private String endDate;   // Format "yyyy-MM-dd"
    private int rewardPoints;

public Membership() {
    }
    public Membership(String id, String startDate, String endDate, int rewardPoints) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rewardPoints = rewardPoints;
    }

    // Getters and setters...

    /**
     * Checks if the membership is valid during the specified period.
     * @param checkStart The start date to check in "yyyy-MM-dd" format.
     * @param checkEnd The end date to check in "yyyy-MM-dd" format.
     * @return true if the membership is valid during the period; false otherwise.
     */
    public boolean isValidDuringPeriod(String checkStart, String checkEnd) {
        return (startDate.compareTo(checkEnd) <= 0) && (endDate.compareTo(checkStart) >= 0);
    }

    public int getRewardPoints() {
        return rewardPoints;
    }
    
    // Other getters and setters...
}

/**
 * Represents an artwork created by an artist.
 */
class Artwork {
    private String title;
    private String description;
    private String category; // e.g., painting, sculpture, architecture
    private double price;

public Artwork() {
    }
    public Artwork(String title, String description, String category, double price) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.price = price;
    }

    // Getters and setters...

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }
    
    // Other getters and setters...
}
/*=== COMPILE LOG ===
2025-06-30 08:24:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
